package com.neoteric.guest_task.service;
import com.neoteric.guest_task.model.Guest;
import com.neoteric.guest_task.respository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GuestServiceImpl implements GuestService {

    @Autowired
    private GuestRepository guestRepository;

    public void saveAll(List<Guest> guests) {
//        for (Guest guest : guests) {
//            guestRepository.save(guest);
//        }
        guestRepository.saveAll(guests);
    }

    @Override
    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }

    @Override
    public void deleteGuest(Long id) {
        guestRepository.deleteById(id);
    }
}
