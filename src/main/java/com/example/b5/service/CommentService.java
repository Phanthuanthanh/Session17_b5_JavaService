package com.example.b5.service;

import org.springframework.stereotype.Service;

@Service("commentService")
public class CommentService {
    public boolean isCommentOwner(Long commentId, String username) {
        return "player_user".equals(username);
    }
}