package com.osher.service;

import com.osher.dao.EventDAO;
import com.osher.model.Event;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;

public class EventService {
    private EventDAO eventDAO;

    public EventService() {
        this.eventDAO = new EventDAO();
    }

    public List<Event> getAllActiveEvents() throws SQLException {
        return eventDAO.getAllActiveEvents();
    }

    public Event getEventById(int eventId) throws SQLException {
        return eventDAO.getEventById(eventId);
    }
    
    // OVERLAP LOGIC: Start time < Existing End Time AND End time > Existing Start Time
    public boolean checkTimeOverlap(int userId, Event newEvent, Connection conn) throws SQLException {
        List<Event> userEvents = eventDAO.getEventsByUserRegistration(userId, conn);
        
        for (Event existingEvent : userEvents) {
            // Check same date
            if (existingEvent.getEventDate().equals(newEvent.getEventDate())) {
                Time newStart = newEvent.getStartTime();
                Time newEnd = newEvent.getEndTime();
                Time existStart = existingEvent.getStartTime();
                Time existEnd = existingEvent.getEndTime();
                
                // Overlap condition
                if (newStart.compareTo(existEnd) < 0 && newEnd.compareTo(existStart) > 0) {
                    return true; // Overlap found
                }
            }
        }
        return false; // No overlap
    }
}
