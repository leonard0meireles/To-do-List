package model.enums;

public enum TaskStatus {
    PENDING("Pending"),
    COMPLETED("Completed");

    private final String value;

    TaskStatus(String value){
        this.value = value;
    }

    public String getValue(){
        return this.value;
    }
}
