// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.instantgratification.leveldoessomething.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;

import java.util.function.Supplier;

@Environment(EnvType.CLIENT)
public class ModMenuIntegration implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return resolveConfigScreenFactory(isClothConfigLoaded(), () -> ClothConfigScreenHelper::createConfigScreen);
    }

    static boolean isClothConfigLoaded() {
        try {
            FabricLoader loader = FabricLoader.getInstance();
            if (loader == null) {
                return false;
            }
            return loader.isModLoaded("cloth-config") || loader.isModLoaded("cloth-config2");
        } catch (LinkageError | RuntimeException ignored) {
            return false;
        }
    }

    static ConfigScreenFactory<?> resolveConfigScreenFactory(
            boolean clothConfigLoaded,
            Supplier<ConfigScreenFactory<?>> screenFactorySupplier
    ) {
        if (!clothConfigLoaded || screenFactorySupplier == null) {
            return parent -> null;
        }
        return parent -> {
            try {
                ConfigScreenFactory<?> factory = screenFactorySupplier.get();
                return factory == null ? null : factory.create(parent);
            } catch (LinkageError | RuntimeException ignored) {
                return null;
            }
        };
    }
}
