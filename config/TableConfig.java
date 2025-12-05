package config;

public enum TableConfig {
    MIN_SIZE(1),
    MAX_SIZE(32);
    
    private final int value;
    
    TableConfig(int value) {
        this.value = value;
    }
    
    public int getValue() {
        return value;
    }
}
