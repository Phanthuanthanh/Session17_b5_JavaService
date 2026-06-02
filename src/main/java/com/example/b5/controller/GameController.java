package com.example.b5.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/games")
public class GameController {

    @PutMapping("/{gameId}")
    @PreAuthorize("hasAnyRole('MODERATOR', 'ADMIN')")
    public String updateGame(@PathVariable Long gameId) {
        return "Cập nhật thông tin game ID " + gameId + " thành công.";
    }

    @DeleteMapping("/comments/{commentId}")
    @PreAuthorize("hasAnyRole('MODERATOR', 'ADMIN') or @commentService.isCommentOwner(#commentId, authentication.name)")
    public String deleteComment(@PathVariable Long commentId) {
        return "Xóa bình luận ID " + commentId + " thành công.";
    }
}