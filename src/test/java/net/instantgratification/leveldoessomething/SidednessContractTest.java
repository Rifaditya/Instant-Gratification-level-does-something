// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.instantgratification.leveldoessomething;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pillar 5 Sidedness & Mixin Contract Verification Suite.
 * Scans compiled common bytecode in build/classes/java/main to guarantee
 * zero client-only references leak into dedicated-server common classes.
 */
public class SidednessContractTest {

    private static final String FORBIDDEN_CLIENT_BYTECODE =
            String.join("/", "net", "minecraft", "client") + "/";
    private static final String FORBIDDEN_BLAZE3D_BYTECODE =
            String.join("/", "com", "mojang", "blaze3d") + "/";

    @Test
    @DisplayName("Pillar 5: Common Bytecode Contains Zero Client References")
    void testCommonBytecodeHasZeroClientReferences() throws IOException {
        Path classesDir = Paths.get("build", "classes", "java", "main");
        assertTrue(Files.isDirectory(classesDir), "Compiled main classes directory must exist: " + classesDir.toAbsolutePath());

        List<Path> classFiles;
        try (Stream<Path> stream = Files.walk(classesDir)) {
            classFiles = stream
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().endsWith(".class"))
                    .toList();
        }
        assertFalse(classFiles.isEmpty(), "build/classes/java/main must contain compiled .class files");

        List<String> violations = new ArrayList<>();
        int commonScanned = 0;

        for (Path classFile : classFiles) {
            String relPath = classesDir.relativize(classFile).toString().replace('\\', '/');
            if (isClientScopedClass(relPath)) {
                continue;
            }
            commonScanned++;
            String rawBytes = new String(Files.readAllBytes(classFile), StandardCharsets.ISO_8859_1);
            if (rawBytes.contains(FORBIDDEN_CLIENT_BYTECODE)) {
                violations.add(relPath + " references " + FORBIDDEN_CLIENT_BYTECODE);
            }
            if (rawBytes.contains(FORBIDDEN_BLAZE3D_BYTECODE)) {
                violations.add(relPath + " references " + FORBIDDEN_BLAZE3D_BYTECODE);
            }
        }

        assertTrue(commonScanned >= 5, "Expected at least 5 common classes scanned, found: " + commonScanned);
        assertTrue(violations.isEmpty(), "Client bytecode leakage detected in common classes:\n" + String.join("\n", violations));
    }

    @Test
    @DisplayName("Pillar 5: Client Mixin Isolated to Client Array in mixins.json")
    void testClientMixinIsolationInManifest() throws IOException {
        Path mixinsJson = Paths.get("src", "main", "resources", "level-does-something.mixins.json");
        assertTrue(Files.exists(mixinsJson), "level-does-something.mixins.json must exist");
        String content = Files.readString(mixinsJson, StandardCharsets.UTF_8);

        int mixinsIdx = content.indexOf("\"mixins\"");
        int clientIdx = content.indexOf("\"client\"");
        assertTrue(mixinsIdx >= 0 && clientIdx > mixinsIdx, "mixins.json must declare both mixins and client sections");

        String commonSection = content.substring(mixinsIdx, clientIdx);
        assertFalse(commonSection.contains("ClientPacketListenerMixin"),
                "ClientPacketListenerMixin must not be registered in common mixins array");
    }

    @Test
    @DisplayName("Pillar 5: Declared Mixin Refmap Exists and Is Valid JSON")
    void testRefmapIntegrity() throws IOException {
        Path mixinsJsonPath = Paths.get("src", "main", "resources", "level-does-something.mixins.json");
        assertTrue(Files.exists(mixinsJsonPath), "level-does-something.mixins.json must exist");

        JsonObject mixinsObj = JsonParser.parseString(Files.readString(mixinsJsonPath, StandardCharsets.UTF_8))
                .getAsJsonObject();
        assertTrue(mixinsObj.has("refmap"), "mixins.json must declare a refmap field");

        String refmapName = mixinsObj.get("refmap").getAsString();
        assertFalse(refmapName.isBlank(), "Declared refmap filename must not be blank");

        Path refmapFile = Paths.get("src", "main", "resources", refmapName);
        assertTrue(Files.exists(refmapFile), "Declared refmap missing from src/main/resources: " + refmapName);

        JsonObject refmapObj = JsonParser.parseString(Files.readString(refmapFile, StandardCharsets.UTF_8))
                .getAsJsonObject();
        assertTrue(refmapObj.has("mappings") && refmapObj.get("mappings").isJsonObject(),
                "Static refmap must contain a 'mappings' JSON object");
        assertTrue(refmapObj.has("data") && refmapObj.get("data").isJsonObject(),
                "Static refmap must contain a 'data' JSON object");
    }

    @Test
    @DisplayName("Pillar 5: Client Classes Outside client/ Carry @Environment(EnvType.CLIENT) Bytecode")
    void testClientClassesOutsideClientPackageCarryEnvironmentAnnotation() throws IOException {
        Path baseClassesDir = Paths.get("build", "classes", "java", "main",
                "net", "instantgratification", "leveldoessomething");
        assertTrue(Files.isDirectory(baseClassesDir), "Compiled package directory must exist: " + baseClassesDir);

        List<String> clientClassRelPaths = List.of(
                "mixin/ClientPacketListenerMixin.class",
                "config/ClothConfigScreenHelper.class",
                "config/ModMenuIntegration.class"
        );

        for (String relPath : clientClassRelPaths) {
            Path classFile = baseClassesDir.resolve(relPath);
            assertTrue(Files.exists(classFile), "Expected compiled client class missing: " + classFile);
            String rawBytes = new String(Files.readAllBytes(classFile), StandardCharsets.ISO_8859_1);
            assertTrue(rawBytes.contains("RuntimeInvisibleAnnotations"),
                    relPath + " must retain CLASS-level RuntimeInvisibleAnnotations in bytecode");
            assertTrue(rawBytes.contains("Lnet/fabricmc/api/Environment;"),
                    relPath + " must carry @Environment annotation in bytecode");
            assertTrue(rawBytes.contains("Lnet/fabricmc/api/EnvType;") && rawBytes.contains("CLIENT"),
                    relPath + " must specify EnvType.CLIENT in bytecode");
        }
    }

    private static boolean isClientScopedClass(String relPath) {
        if (relPath.contains("/client/") || relPath.startsWith("client/")) {
            return true;
        }
        String fileName = relPath.substring(relPath.lastIndexOf('/') + 1);
        String baseName = fileName.contains("$")
                ? fileName.substring(0, fileName.indexOf('$'))
                : fileName.substring(0, fileName.length() - ".class".length());

        return baseName.equals("LevelDoesSomethingFabricClient")
                || baseName.equals("ClientPacketListenerMixin")
                || baseName.equals("ModMenuIntegration")
                || baseName.equals("ClothConfigScreenHelper")
                || baseName.equals("YaclScreenHelper");
    }
}
