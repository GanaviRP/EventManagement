package com.example.eventmanagement.Repository;

import com.example.eventmanagement.Models.EventModel;
import java.util.ArrayList;
import java.util.List;

public class EventRepository {
    private static  EventRepository eventRepository;
    ArrayList<EventModel> eventModelList = new ArrayList<>();

    public EventRepository() {

    }
}
