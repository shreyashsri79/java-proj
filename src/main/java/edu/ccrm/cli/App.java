package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;

public class App {
    public static void main(String[] args) {
        // Initialize configuration
        AppConfig config = AppConfig.getInstance();
        System.out.println("Data directory: " + config.getDataDirectory());
        System.out.println("Backup directory: " + config.getBackupDirectory());

        // Start the CLI menu
        CliMenu cliMenu = new CliMenu();
        cliMenu.run();
    }
}
