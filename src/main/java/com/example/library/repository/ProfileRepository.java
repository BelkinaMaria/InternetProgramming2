package com.example.library.repository;

import com.example.library.model.Profile;
import org.springframework.stereotype.Repository;

@Repository
public class ProfileRepository extends MapRepository<Profile> {
    public ProfileRepository() {
        save(new Profile("Иван Иванов", "ivan@example.com"));
    }
}