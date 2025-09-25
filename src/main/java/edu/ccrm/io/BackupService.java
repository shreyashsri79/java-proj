package edu.ccrm.io;

import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Stream;

public class BackupService {
    private final Path dataDir = AppConfig.getInstance().getDataDirectory();
    private final Path backupRootDir = AppConfig.getInstance().getBackupDirectory();

    public void performBackup() throws IOException {
        if (Files.notExists(dataDir) || !Files.isDirectory(dataDir)) {
            System.out.println("Data directory does not exist. Nothing to back up.");
            return;
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path backupTargetDir = backupRootDir.resolve("backup_" + timestamp);
        Files.createDirectories(backupTargetDir);

        try (Stream<Path> stream = Files.walk(dataDir)) {
            stream.filter(Files::isRegularFile).forEach(source -> {
                try {
                    Path destination = backupTargetDir.resolve(dataDir.relativize(source));
                    Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    System.err.println("Failed to back up file: " + source + " - " + e.getMessage());
                }
            });
        }
        System.out.println("Backup completed successfully to: " + backupTargetDir);
    }
}