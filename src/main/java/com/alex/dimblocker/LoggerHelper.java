package com.alex.dimblocker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

public class LoggerHelper {

  private static final Logger LOGGER = LogUtils.getLogger();
  private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
  private static final Path LOG_FILE = Path.of("logs", "alex-barrendero.log");

  public static void logCleanup(Map<String, Integer> summary, int totalCount) {
    String timestamp = LocalDateTime.now().format(FORMATTER);

    String details = summary.entrySet().stream()
        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
        .map(e -> e.getValue() + "x " + e.getKey())
        .collect(Collectors.joining(", "));

    String line = String.format("[%s] Eliminados (%d total): %s", timestamp, totalCount, details);

    // Log al logger de NeoForge (consola del servidor)
    LOGGER.info(line);

    // Escribir al archivo de log propio
    try {
      Files.createDirectories(LOG_FILE.getParent());
      Files.writeString(
          LOG_FILE,
          line + System.lineSeparator(),
          StandardOpenOption.CREATE,
          StandardOpenOption.APPEND);
    } catch (IOException e) {
      LOGGER.error("Error al escribir en el archivo de log de barrendero", e);
    }
  }
}
