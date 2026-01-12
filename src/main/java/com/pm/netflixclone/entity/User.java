package com.pm.netflixclone.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.pm.netflixclone.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name="users")
@Getter
@Setter
@ToString
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false ,unique = true)
    private String email;

    @Column(nullable = false )
    private String password;

    @Column(nullable = false )
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false )
    private Role role = Role.USER; // By default all users created will have role = USER from enums.ROLE

    @Column(nullable = false )
    private boolean active = true; // Users will be active by default

    @Column(nullable = false )
    private boolean emailVerified = false;

    @Column(unique = true )
    private String verificationToken;

    @Column
    private Instant verificationTokenExpiry;
   // private String verificationTokenExpiry;

    @Column
    private String passwordResetToken;

    @Column
    private Instant passwordResetTokenExpiry;

    @CreationTimestamp
    @Column(nullable = false, updatable = false )
    private Instant createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;

    @JsonIgnore
    @ManyToMany(fetch = FetchType.LAZY) // One user can be mapped to multiple Video & Multiple users can be mapped to Single Video
    @JoinTable(
            name = "user_watchlist",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "video_id")
    )
    private Set<Video> watchlist = new HashSet<>();

    public void addToWatchlist(Video video) {
        this.watchlist.add(video);
    }
    public void removeFromWatchlist(Video video) {
        this.watchlist.remove(video);
    }

}
