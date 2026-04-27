package org.example.exvalidation3.Controller;

import org.example.exvalidation3.ApiResponse.ApiResponse;
import org.example.exvalidation3.Model.Event;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/Q3")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add-event")
    public ResponseEntity<?> addEvent(@RequestBody @Validated Event event, Errors error)  {

        if(error.hasErrors()){
            return ResponseEntity.status(400).body(error.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equalsIgnoreCase(event.getId())){
                return ResponseEntity.status(400).body(new ApiResponse("Id should be unique"));
            }
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event has been added"));
    }

    @GetMapping("/display-events")
    public ResponseEntity displayEvents() {
        return ResponseEntity.status(200).body(events);
    }

    @PutMapping("/update-event/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable String id, @RequestBody @Validated Event event,Errors error) {
        if(error.hasErrors()){
            return ResponseEntity.status(400).body(error.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equalsIgnoreCase(id)) {
                events.set(i, event);
                return ResponseEntity.status(200).body(new ApiResponse("Event has been updated"));

            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No event with such ID"));


    }

    @DeleteMapping("/delete-event/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable String id) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equalsIgnoreCase(id)) {
                events.remove(i);

            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No event with such ID"));

    }

    @PutMapping("/change-event-capacity/{id}/{capacity}")
    public ResponseEntity<?> changeEvent(@PathVariable String id, @PathVariable int capacity) {
        if (capacity<24){
            return  ResponseEntity.status(400).body(new ApiResponse("Capacity should be equal or more than 25"));
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equalsIgnoreCase(id)) {
                events.get(i).setCapacity(capacity);
                return ResponseEntity.status(200).body(new ApiResponse("Event capacity has been updated"));



            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No event with such ID"));

    }

    @GetMapping("/get-event-by-id/{id}")
    public ResponseEntity<?> getEventById(@PathVariable String id) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equalsIgnoreCase(id)) {

                return ResponseEntity.status(200).body( events.get(i));

            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No event with such ID"));

    }


}
