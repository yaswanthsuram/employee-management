package org.itap.employeemanagement.kafka.event;

public class EmployeeEvent {

    private String eventType;
    private Long employeeId;
    private String firstName;
    private String lastName;
    private String email;

    public EmployeeEvent() {
    }

    public EmployeeEvent(String eventType, Long employeeId, String firstName, String lastName, String email) {
        this.eventType = eventType;
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}