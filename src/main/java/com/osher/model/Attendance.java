package com.osher.model;

import java.sql.Timestamp;

public class Attendance {
    private int attendanceId;
    private int registrationId;
    private String status; // 'PRESENT', 'ABSENT'
    private boolean isWinner;
    private Timestamp markedAt;

    public Attendance() {}

    public int getAttendanceId() { return attendanceId; }
    public void setAttendanceId(int attendanceId) { this.attendanceId = attendanceId; }

    public int getRegistrationId() { return registrationId; }
    public void setRegistrationId(int registrationId) { this.registrationId = registrationId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isWinner() { return isWinner; }
    public void setWinner(boolean isWinner) { this.isWinner = isWinner; }

    public Timestamp getMarkedAt() { return markedAt; }
    public void setMarkedAt(Timestamp markedAt) { this.markedAt = markedAt; }
}
