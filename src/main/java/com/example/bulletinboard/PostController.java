package com.example.bulletinboard;

import com.example.bulletinboard.dto.PostRequestDto;
import com.example.bulletinboard.dto.PostResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Post API", description = "게시글 API")
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @Operation(summary = "게시글 생성", description = "새로운 게시글을 생성합니다.")
    @PostMapping
    public PostResponseDto createPost(@RequestBody PostRequestDto requestDto) {
        return postService.createPost(requestDto);
    }

    @Operation(summary = "게시글 목록 조회", description = "모든 게시글의 목록을 조회합니다.")
    @GetMapping
    public List<PostResponseDto> getPosts() {
        return postService.getPosts();
    }

    @Operation(summary = "게시글 단건 조회", description = "ID로 특정 게시글을 조회합니다.")
    @GetMapping("/{id}")
    public PostResponseDto getPost(@PathVariable Long id) {
        return postService.getPost(id);
    }

    @Operation(summary = "게시글 수정", description = "ID로 특정 게시글을 수정합니다.")
    @PutMapping("/{id}")
    public PostResponseDto updatePost(@PathVariable Long id, @RequestBody PostRequestDto requestDto) {
        return postService.updatePost(id, requestDto);
    }

    @Operation(summary = "게시글 삭제", description = "ID로 특정 게시글을 삭제합니다.")
    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        postService.deletePost(id);
    }
}
