package com.pm.netflixclone.dao;

import com.pm.netflixclone.entity.User;
import com.pm.netflixclone.entity.Video;
import com.pm.netflixclone.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface UserRepository extends JpaRepository<User, Long> {

   Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findByVerificationToken(String verificationToken);

    Optional<User>  findByPasswordResetToken(String passwordResetToken);

    long countByRoleAndActive(Role role, boolean active);

    @Query(
            "select u From User u WHERE "
            + "LOWER(u.fullName) LIKE LOWER(CONCAT('%',:search,'%')) OR " // abc => %abc% means anything in between  matching abc
            + "LOWER(u.email) LIKE LOWER(CONCAT('%',:search,'%'))")
    Page<User> searchUsers(@Param("search") String search, Pageable pageable);

    long countByRole(Role role);

    @Query("SELECT v.id FROM User u JOIN u.watchlist v where u.email = :email AND v.id IN: videoIds" )
    Set<Long> findWatchlistVideoIds(@Param("email") String email, @Param("videoIds") List<Long> videoIds);

    @Query(
            "SELECT v FROM User u JOIN u.watchlist v " +
                    "WHERE u.id = :userId AND v.published = true AND (" +
                    "LOWER(v.title) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
                    "LOWER(v.description) LIKE LOWER(CONCAT('%', :search, '%')))"
    )
    Page<Video> searchWatchlistByUserId(@Param("userId")Long userId, @Param("search")String search, Pageable pageable);

    @Query(
            "SELECT v FROM User u JOIN u.watchlist v WHERE u.id = :userId AND v.published = true")
    Page<Video> findWatchlistByUserId(Long userId, Pageable pageable);
}
