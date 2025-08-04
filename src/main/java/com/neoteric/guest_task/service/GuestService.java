package com.neoteric.guest_task.service;

import com.neoteric.guest_task.model.Guest;

import java.util.List;

public interface GuestService {

    void saveAll(List<Guest> guests);
        List<Guest> getAllGuests();
        void deleteGuest(Long id);
    }


