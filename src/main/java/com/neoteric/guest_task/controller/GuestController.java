package com.neoteric.guest_task.controller;
import com.neoteric.guest_task.model.Guest;
import com.neoteric.guest_task.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
@RequestMapping("/api")
public class GuestController {

    @Autowired
    private GuestService guestService;

    @PostMapping("/add")
    public ResponseEntity<String> addGuests(@RequestBody List<Guest> guests) {
        guestService.saveAll(guests); // You can loop and save each one inside the service
        return ResponseEntity.ok("All Guests Saved");
    }


    @GetMapping ("/all")
    public ResponseEntity<List<Guest>> getAllGuests() {
        List<Guest> guests = guestService.getAllGuests();
        return new ResponseEntity<>(guests, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGuest(@PathVariable Long id) {
        guestService.deleteGuest(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
