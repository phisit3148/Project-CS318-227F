package com.example.nickfew;

public class Task {
    private String name;
    private String assignee;
    private boolean done;

    public Task(String name, String assignee) {
        this.name = name;
        this.assignee = assignee;
        this.done = false;
    }

    public String getName() { return name; }
    public String getAssignee() { return assignee; }
    public boolean isDone() { return done; }

    public void setName(String name) { this.name = name; }
    public void setAssignee(String assignee) { this.assignee = assignee; }
    public void setDone(boolean done) { this.done = done; }

    @Override
    public String toString() {
        return (done ? "[✓] " : "[ ] ") + name + " - " + assignee;
    }
}
