package com.example.bulletinboard;

import com.example.bulletinboard.dto.PostRequestDto;
import com.example.bulletinboard.dto.PostResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    private PostService postService;

    @BeforeEach
    void setUp() {
        postService = new PostService(postRepository);
    }

    @Test
    @DisplayName("게시글 생성 테스트")
    void createPost() {
        // given
        PostRequestDto requestDto = new PostRequestDto();
        requestDto.setTitle("테스트 제목");
        requestDto.setContent("테스트 내용");

        Post post = new Post();
        post.setId(1L);
        post.setTitle(requestDto.getTitle());
        post.setContent(requestDto.getContent());

        when(postRepository.save(any(Post.class))).thenReturn(post);

        // when
        PostResponseDto responseDto = postService.createPost(requestDto);

        // then
        assertEquals("테스트 제목", responseDto.getTitle());
        assertEquals("테스트 내용", responseDto.getContent());
    }

    @Test
    @DisplayName("게시글 목록 조회 테스트")
    void getPosts() {
        // given
        Post post = new Post();
        post.setTitle("테스트 제목");
        post.setContent("테스트 내용");
        List<Post> posts = Collections.singletonList(post);

        when(postRepository.findAll()).thenReturn(posts);

        // when
        List<PostResponseDto> responseDtos = postService.getPosts();

        // then
        assertEquals(1, responseDtos.size());
        assertEquals("테스트 제목", responseDtos.get(0).getTitle());
    }

    @Test
    @DisplayName("게시글 단건 조회 테스트")
    void getPost() {
        // given
        Long postId = 1L;
        Post post = new Post();
        post.setId(postId);
        post.setTitle("테스트 제목");
        post.setContent("테스트 내용");

        when(postRepository.findById(postId)).thenReturn(Optional.of(post));

        // when
        PostResponseDto responseDto = postService.getPost(postId);

        // then
        assertEquals(postId, responseDto.getId());
        assertEquals("테스트 제목", responseDto.getTitle());
    }

    @Test
    @DisplayName("게시글 단건 조회 실패 테스트")
    void getPost_notFound() {
        // given
        Long postId = 1L;
        when(postRepository.findById(postId)).thenReturn(Optional.empty());

        // when & then
        assertThrows(IllegalArgumentException.class, () -> postService.getPost(postId));
    }

    @Test
    @DisplayName("게시글 수정 테스트")
    void updatePost() {
        // given
        Long postId = 1L;
        PostRequestDto requestDto = new PostRequestDto();
        requestDto.setTitle("수정된 제목");
        requestDto.setContent("수정된 내용");

        Post post = new Post();
        post.setId(postId);
        post.setTitle("원래 제목");
        post.setContent("원래 내용");

        when(postRepository.findById(postId)).thenReturn(Optional.of(post));

        // when
        PostResponseDto responseDto = postService.updatePost(postId, requestDto);

        // then
        assertEquals("수정된 제목", responseDto.getTitle());
        assertEquals("수정된 내용", responseDto.getContent());
    }

    @Test
    @DisplayName("게시글 삭제 테스트")
    void deletePost() {
        // given
        Long postId = 1L;
        Post post = new Post();
        post.setId(postId);

        when(postRepository.findById(postId)).thenReturn(Optional.of(post));

        // when
        postService.deletePost(postId);

        // then
        verify(postRepository, times(1)).delete(post);
    }
}
