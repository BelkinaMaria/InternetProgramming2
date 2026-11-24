package com.example.library.service;

import com.example.library.dto.request.ProfileRq;
import com.example.library.dto.response.ProfileRs;
import com.example.library.mapper.ProfileMapper;
import com.example.library.model.Book;
import com.example.library.model.Profile;
import com.example.library.repository.BookRepository;
import com.example.library.repository.ProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final BookRepository bookRepository;
    private final ProfileMapper mapper;

    public ProfileService(ProfileRepository profileRepository, BookRepository bookRepository, ProfileMapper mapper) {
        this.profileRepository = profileRepository;
        this.bookRepository = bookRepository;
        this.mapper = mapper;
    }

    public List<ProfileRs> findAll() {
        return mapper.toRsList(profileRepository.findAll());
    }

    public ProfileRs findById(Long id) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Профиль не найден!!!"));
        return mapper.toRs(profile);
    }

    public ProfileRs create(ProfileRq rq) {
        Profile profile = mapper.toEntity(rq);
        if (rq.getBorrowedBookIds() != null) {
            List<Book> books = rq.getBorrowedBookIds().stream()
                    .map(bookId -> bookRepository.findById(bookId)
                            .orElseThrow(() -> new RuntimeException("Книга не найдена: " + bookId + "!!!")))
                    .collect(Collectors.toList());
            profile.setBorrowedBooks(books);
        }
        return mapper.toRs(profileRepository.save(profile));
    }

    public ProfileRs update(Long id, ProfileRq rq) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Профиль не найден!!!"));
        profile.setName(rq.getName());
        profile.setEmail(rq.getEmail());

        if (rq.getBorrowedBookIds() != null) {
            List<Book> books = rq.getBorrowedBookIds().stream()
                    .map(bookId -> bookRepository.findById(bookId)
                            .orElseThrow(() -> new RuntimeException("Книга не найдена: " + bookId + "!!!")))
                    .collect(Collectors.toList());
            profile.setBorrowedBooks(books);
        }
        return mapper.toRs(profileRepository.save(profile));
    }

    public void delete(Long id) {
        if (!profileRepository.existsById(id)) {
            throw new RuntimeException("Профиль не найден!!!");
        }
        profileRepository.deleteById(id);
    }
}