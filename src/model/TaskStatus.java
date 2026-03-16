package model;

public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE;

    // Display nicely
    public String display() {
        switch (this) {
            case TODO:        return "📋 To Do";
            case IN_PROGRESS: return "🔄 In Progress";
            case DONE:        return "✅ Done";
            default:          return this.name();
        }
    }
}