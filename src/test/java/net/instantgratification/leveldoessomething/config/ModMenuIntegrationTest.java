// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.instantgratification.leveldoessomething.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import net.minecraft.client.gui.screens.Screen;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModMenuIntegrationTest {

    @Test
    void testHeadlessWithoutFabricLoaderReturnsNullFactory() {
        ConfigScreenFactory<?> factory = assertDoesNotThrow(() -> new ModMenuIntegration().getModConfigScreenFactory());
        assertNotNull(factory);
        assertNull(assertDoesNotThrow(() -> factory.create(null)));
    }

    @Test
    void testIsolatedClassLoaderBlockingClothConfigReturnsNull() throws Exception {
        Path classFile = Path.of(
                "build", "classes", "java", "main",
                "net", "instantgratification", "leveldoessomething", "config", "ModMenuIntegration.class"
        );
        assertTrue(Files.exists(classFile), "Compiled ModMenuIntegration.class must exist");
        byte[] classBytes = Files.readAllBytes(classFile);

        String targetName = "net.instantgratification.leveldoessomething.config.ModMenuIntegration";
        String blockedHelper = "net.instantgratification.leveldoessomething.config.ClothConfigScreenHelper";
        ClassLoader isolatedLoader = new ClassLoader(ModMenuIntegrationTest.class.getClassLoader()) {
            @Override
            protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
                if (name.startsWith("me.shedaniel.") || name.equals(blockedHelper)) {
                    throw new ClassNotFoundException("Blocked optional dependency: " + name);
                }
                if (name.equals(targetName)) {
                    Class<?> loaded = findLoadedClass(name);
                    if (loaded == null) {
                        loaded = defineClass(name, classBytes, 0, classBytes.length);
                    }
                    if (resolve) {
                        resolveClass(loaded);
                    }
                    return loaded;
                }
                return super.loadClass(name, resolve);
            }
        };

        Class<?> isolatedClass = isolatedLoader.loadClass(targetName);
        Object instance = isolatedClass.getDeclaredConstructor().newInstance();
        Method getFactoryMethod = isolatedClass.getMethod("getModConfigScreenFactory");
        Object factory = getFactoryMethod.invoke(instance);
        assertNotNull(factory);

        Method createMethod = ConfigScreenFactory.class.getMethod("create", Screen.class);
        Object screen = createMethod.invoke(factory, new Object[] { null });
        assertNull(screen);
    }

    @Test
    void testResolveConfigScreenFactoryDualPolarityAndLinkageErrorShield() {
        AtomicBoolean disabledInvoked = new AtomicBoolean(false);
        ConfigScreenFactory<?> disabledFactory = ModMenuIntegration.resolveConfigScreenFactory(false, () -> {
            disabledInvoked.set(true);
            return parent -> null;
        });
        assertNull(disabledFactory.create(null));
        assertFalse(disabledInvoked.get(), "Supplier must not be invoked when Cloth Config is absent");

        AtomicBoolean enabledInvoked = new AtomicBoolean(false);
        ConfigScreenFactory<?> enabledFactory = ModMenuIntegration.resolveConfigScreenFactory(true, () -> {
            enabledInvoked.set(true);
            return parent -> {
                throw new NoClassDefFoundError("me/shedaniel/clothconfig2/api/ConfigBuilder");
            };
        });
        assertNull(assertDoesNotThrow(() -> enabledFactory.create(null)));
        assertTrue(enabledInvoked.get(), "Supplier must be invoked when Cloth Config is marked loaded");
    }

    @Test
    void testCompiledBytecodeHasZeroClothConfigReferences() throws IOException {
        Path classFile = Path.of(
                "build", "classes", "java", "main",
                "net", "instantgratification", "leveldoessomething", "config", "ModMenuIntegration.class"
        );
        assertTrue(Files.exists(classFile), "Compiled ModMenuIntegration.class must exist");
        byte[] bytes = Files.readAllBytes(classFile);
        assertTrue(bytes.length > 0, "Compiled class bytes must be non-empty");
        String constantPoolView = new String(bytes, StandardCharsets.ISO_8859_1);
        assertFalse(
                constantPoolView.contains("me/shedaniel/clothconfig2"),
                "ModMenuIntegration bytecode must not reference me/shedaniel/clothconfig2"
        );
    }
}
