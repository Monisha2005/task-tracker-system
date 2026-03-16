package model;

public enum Priority {
    LOW, MEDIUM, HIGH;

    public String display() {
        switch (this) {
            case LOW:    return "🟢 Low";
            case MEDIUM: return "🟡 Medium";
            case HIGH:   return "🔴 High";
            default:     return this.name();
        }
    }
}