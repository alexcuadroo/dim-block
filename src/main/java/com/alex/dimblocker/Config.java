package com.alex.dimblocker;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import java.nio.file.Path;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {

  private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

  public static final ModConfigSpec.BooleanValue ALLOW_NETHER = BUILDER
      .comment("If true, travel to the Nether is allowed")
      .define("allowNether", true);

  public static final ModConfigSpec.BooleanValue ALLOW_END = BUILDER
      .comment("If true, travel to the End is allowed")
      .define("allowEnd", true);

  static final ModConfigSpec SPEC = BUILDER.build();

  public static boolean reload() {
    Path configPath = FMLPaths.CONFIGDIR.get().resolve(ModMain.MODID + "-common.toml");
    try (CommentedFileConfig fileConfig = CommentedFileConfig.builder(configPath)
        .sync()
        .autosave()
        .writingMode(WritingMode.REPLACE)
        .build()) {
      fileConfig.load();
      Object allowNether = fileConfig.get("allowNether");
      if (allowNether instanceof Boolean value) {
        ALLOW_NETHER.set(value);
      }
      Object allowEnd = fileConfig.get("allowEnd");
      if (allowEnd instanceof Boolean value) {
        ALLOW_END.set(value);
      }
      return true;
    } catch (Exception e) {
      ModMain.LOGGER.error("Error recargando config DimBlocker", e);
      return false;
    }
  }
}
