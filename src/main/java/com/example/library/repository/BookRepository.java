package com.example.library.repository;

import com.example.library.model.Book;
import com.example.library.repository.projection.LibraryStatsProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Отчёт.
    @Query("select b.library as library, count(b) as bookCount, avg(b.year) as avgYear " +
            "from Book b where b.library is not null group by b.library order by count(b) desc")
    List<LibraryStatsProjection> getAllLibrariesStatistics();
}