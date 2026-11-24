package com.example.library.mapper;

import com.example.library.dto.request.ProfileRq;
import com.example.library.dto.response.ProfileRs;
import com.example.library.model.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProfileMapper implements CommonMapper<Profile, ProfileRq, ProfileRs> {
    private final BookMapper bookMapper;

    public ProfileMapper(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

    @Override
    public Profile toEntity(ProfileRq rq) {
        Profile profile = new Profile();
        profile.setName(rq.getName());
        profile.setEmail(rq.getEmail());
        return profile;
    }

    @Override
    public ProfileRs toRs(Profile entity) {
        ProfileRs rs = new ProfileRs();
        rs.setId(entity.getId());
        rs.setName(entity.getName());
        rs.setEmail(entity.getEmail());
        if (entity.getBorrowedBooks() != null) {
            rs.setBorrowedBooks(bookMapper.toRsList(entity.getBorrowedBooks()));
        }
        return rs;
    }

    @Override
    public List<ProfileRs> toRsList(List<Profile> entities) {
        return entities.stream().map(this::toRs).collect(Collectors.toList());
    }
}