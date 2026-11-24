package com.example.library.dto.response;

import com.example.library.model.Profile;

import java.util.List;
import java.util.stream.StreamSupport;

public record ProfileRs(
        Long id,
        String name,
        String email,
        List<BookRs> borrowedBooks) {

    public static ProfileRs from(Profile profile) {
        List<BookRs> books = profile.getBorrowedBooks() == null ? List.of() :
                profile.getBorrowedBooks().stream().map(BookRs::from).toList();
        return new ProfileRs(profile.getId(), profile.getName(), profile.getEmail(), books);
    }

    public static List<ProfileRs> fromList(Iterable<Profile> entities) {
        return StreamSupport.stream(entities.spliterator(), false).map(ProfileRs::from).toList();
    }
}