package com.example.library.service;

import com.example.library.api.PageRs;
import com.example.library.dto.request.ProfileRq;
import com.example.library.dto.response.ProfileRs;
import com.example.library.model.Book;
import com.example.library.model.Profile;
import com.example.library.repository.BookRepository;
import com.example.library.repository.ProfileRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final BookRepository bookRepository;

    public ProfileService(ProfileRepository profileRepository, BookRepository bookRepository) {
        this.profileRepository = profileRepository;
        this.bookRepository = bookRepository;
    }

    public List<ProfileRs> getAll() {
        return ProfileRs.fromList(profileRepository.findAll());
    }

    public PageRs<ProfileRs> getAll(Pageable pageable) {
        return PageRs.from(profileRepository.findAll(pageable), ProfileRs::from);
    }

    public ProfileRs get(Long id) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Профиль не найден!!!"));
        return ProfileRs.from(profile);
    }

    public ProfileRs create(ProfileRq rq) {
        Profile profile = new Profile(rq.name(), rq.email());
        if (rq.borrowedBookIds() != null) {
            for (Long bookId : rq.borrowedBookIds()) {
                Book book = bookRepository.findById(bookId)
                        .orElseThrow(() -> new RuntimeException("Книга не найдена: " + bookId));
                profile.addBook(book);
            }
        }
        return ProfileRs.from(profileRepository.save(profile));
    }

    public ProfileRs update(Long id, ProfileRq rq) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Профиль не найден!!!"));

        profile.setName(rq.name());
        profile.setEmail(rq.email());

        if (rq.borrowedBookIds() != null) {
            profile.getBorrowedBooks().clear();
            for (Long bookId : rq.borrowedBookIds()) {
                Book book = bookRepository.findById(bookId)
                        .orElseThrow(() -> new RuntimeException("Книга не найдена: " + bookId));
                profile.addBook(book);
            }
        }
        return ProfileRs.from(profileRepository.save(profile));
    }

    public void delete(Long id) {
        if (!profileRepository.existsById(id)) {
            throw new RuntimeException("Профиль не найден!!!");
        }
        profileRepository.deleteById(id);
    }
}