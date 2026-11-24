package com.example.library.dto.response;

import com.example.library.repository.projection.LibraryStatsProjection;

public record LibraryStatsRs(
        LibraryRs library,
        Long bookCount,
        Double avgYear) {

    public static LibraryStatsRs from(LibraryStatsProjection p) {
        return new LibraryStatsRs(LibraryRs.from(p.getLibrary()), p.getBookCount(), p.getAvgYear());
    }
}