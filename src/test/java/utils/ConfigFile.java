package utils;

public enum ConfigFile {
    CONFIG("config.properties");        // add more later, e.g. API("api.properties")

    private final String fileName;

    ConfigFile(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }
}


