package com.example.library.repository.projection;

import com.example.library.model.Library;

public interface LibraryStatsProjection {
    Library getLibrary();
    Long getBookCount();
    Double getAvgYear();
}