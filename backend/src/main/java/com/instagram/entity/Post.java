
package com.instagram.entity;
import jakarta.persistence.*;
import java.util.*;
@Entity

public class Post {
    @Id @GeneratedValue
    private Long id;

    private String imageUrl;
    private String caption;

    @ManyToOne
    private User user;

    @ManyToMany
    private Set<User> likes = new HashSet<>();

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL)
    private List<Comment> comments = new ArrayList<>();
}
