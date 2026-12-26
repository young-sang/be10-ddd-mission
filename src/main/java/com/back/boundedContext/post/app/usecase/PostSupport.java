package com.back.boundedContext.post.app.usecase;

import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostMemberRepository;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.exception.DomainException;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostSupport {
    private final PostRepository postRepository;
    private final PostMemberRepository postMemberRepository;

    public PostDto findByIdDto(int id) {
        Post post = postRepository.findById(id).orElseThrow(() -> new DomainException("404-1", "POST를 찾을 수 없습니다."));
        return post.toDto();
    }

    public Post findById(int id) {
        return postRepository.findById(id).orElseThrow(() -> new DomainException("404-1", "POST를 찾을 수 없습니다."));
    }


    public List<Post> findAll() {
        return  postRepository.findAll();
    }

    public List<PostDto> findAllDto() {
        return postRepository.findAll().stream().map(Post::toDto).toList();
    }

    public Optional<PostMember> findByUsername(String username){
        return postMemberRepository.findByUsername(username);
    }

    public long count() {
        return postRepository.count();
    }
}
