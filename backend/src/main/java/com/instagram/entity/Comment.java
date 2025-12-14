
package com.instagram.entity;
import jakarta.persistence.*;
@Entity
public class Comment {
    @Id @GeneratedValue
    private Long id;

    private String text;

    @ManyToOne
    private User user;

    @ManyToOne
    private Post post;
}

