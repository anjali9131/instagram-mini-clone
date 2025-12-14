
package com.instagram.controller;

import com.instagram.entity.Post;
import com.instagram.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

        import java.util.List;   // ✅ THIS LINE

@RestController
@RequestMapping("/api/feed")
public class FeedController {

    @Autowired
    private PostRepository postRepository;

    @GetMapping
    public List<Post> getFeed() {
        return postRepository.findAll();
    }
}
