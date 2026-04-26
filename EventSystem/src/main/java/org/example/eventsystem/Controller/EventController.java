package org.example.eventsystem.Controller;


import org.example.eventsystem.ApiResponse.ApiResponse;
import org.example.eventsystem.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events=new ArrayList<>();

    @GetMapping("/getAllEvents")
    public ArrayList<Event> getAllEvents() {
        return events;
    }

    @PostMapping("/addEvent")
    public ApiResponse addEvent(@RequestBody Event event){
        events.add(event);
        return  new ApiResponse("Event added successfully");
    }

    @DeleteMapping("/deleteEvent/{id}")
    public ApiResponse deleteEvent(@PathVariable String id){
        for(Event e:events){
            if(e.getId().equals(id)){
                events.remove(e);
                return  new ApiResponse("Event deleted successfully");
            }
        }
        return  new ApiResponse("Event not found");
    }


    @PutMapping("/updateEvent/{id}")
    public ApiResponse updateEvent(@PathVariable String id,@RequestBody Event event){
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equals(id)) {
                events.set(i, event);
                return  new ApiResponse("Event updated successfully");
            }

        }
        return  new ApiResponse("Event not found");
    }

    @PutMapping("/updateCapacity/{id}/{capacity}")
    public ApiResponse updateCapacity(@PathVariable String id,@PathVariable int capacity){
        for (Event e:events) {
            if (e.getId().equals(id)) {
                e.setCapacity(capacity);
                return  new ApiResponse("Event capacity updated successfully");
            }
        }
        return  new ApiResponse("Event not found");
    }

    @GetMapping("/getEventById/{id}")
    public ApiResponse getEventById(@PathVariable String id){
        for (Event e:events) {
            if (e.getId().equals(id)) {
                return  new ApiResponse("Event found successfully");
            }
        }
        return  new ApiResponse("Event not found");
    }
}
