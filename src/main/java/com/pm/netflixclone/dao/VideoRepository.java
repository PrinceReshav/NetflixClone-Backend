package com.pm.netflixclone.dao;

import com.pm.netflixclone.entity.Video;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface VideoRepository extends JpaRepository<Video,Long> {


    @Query(
            "select v from Video v where "
                + "LOWER(v.title) LIKE LOWER(CONCAT('%', :search, '%')) OR "
                + "LOWER(v.description) LIKE LOWER(CONCAT('%', :search, '%'))"
    )
    Page<Video> searchVideos(String search, Pageable pageable);

    @Query("SELECT COUNT(v) from Video v Where v.published = true")
    long countPublishedVideos();

    @Query("SELECT COALESCE(SUM(v.duration), 0) from Video v")
    long getTotalDuration();

    @Query(
            "SELECT v from Video v where v.published = true AND ("
                    + "LOWER(v.title) LIKE LOWER(CONCAT('%', :search, '%')) OR "
                    + "LOWER(v.description) LIKE LOWER(CONCAT('%', :search, '%'))) "
                    + "ORDER BY v.createdAt DESC")

    Page<Video> searchPublishedVideos(String trim, Pageable pageable);


    @Query("SELECT v from Video v where v.published = true ORDER BY v.createdAt DESC")
    Page<Video> findPublishedVideos(Pageable pageable);

    @Query("SELECT v from Video v where v.published = true ORDER BY FUNCTION('RAND')")
    List<Video> findRandomPublishedVideos(Pageable pageable);
}
