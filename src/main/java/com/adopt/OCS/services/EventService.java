package com.adopt.OCS.services;

import java.util.List;

import com.adopt.OCS.entity.Event;
import com.adopt.OCS.helper.EventDto;

public interface EventService {
	List<Event> findAllEvents(Integer mvnoId);
	Event saveEvent(EventDto eventDto, Integer mvnoId);
	Event udpateEvent(EventDto eventDto, Integer mvnoId);
	void deleteEvent(Long eventId, Integer mvnoId);
	List<Event> findByName(String name, Integer mvnoId);
	Event findEventById(Long id, Integer mvnoId);
}
