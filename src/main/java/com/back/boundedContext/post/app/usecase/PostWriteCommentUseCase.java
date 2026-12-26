package com.back.boundedContext.post.app.usecase;

import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostComment;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostMemberRepository;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.exception.DomainException;
import com.back.shared.post.event.PostCommentCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostWriteCommentUseCase {
    private final PostRepository postRepository;
    private final PostMemberRepository postMemberRepository;
    private final EventPublisher eventPublisher;

    public PostComment write(int postId, PostMember member, String content){
        Post post = postRepository.findById(postId).orElseThrow(() -> new DomainException("404-5", "글을 찾을 수 없습니다."));
        PostMember author = postMemberRepository.findById(member.getId()).orElseThrow(() -> new DomainException("404-6", "글작성자를 찾을 수 없습니다."));
        PostComment comment = post.addComment(author, content);

        postRepository.flush();

        eventPublisher.publish(new PostCommentCreatedEvent(comment.toDto()));
        return comment;
    }
}
