package com.back.boundedContext.post.app;

import com.back.boundedContext.post.app.usecase.PostSupport;
import com.back.boundedContext.post.app.usecase.PostSyncMemberUseCase;
import com.back.boundedContext.post.app.usecase.PostWriteCommentUseCase;
import com.back.boundedContext.post.app.usecase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostComment;
import com.back.boundedContext.post.domain.PostMember;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PostFacade {
    private final PostWriteUseCase postWriteUseCase;
    private final PostSupport postSupport;
    private final PostSyncMemberUseCase postSyncMemberUseCase;
    private final PostWriteCommentUseCase postWriteCommentUseCase;


    @Transactional
    public RsData<Post> write(PostMember author, String title, String content){
        return postWriteUseCase.write(author, title, content);
    }

    @Transactional(readOnly = true)
    public long count() {
        return postSupport.count();
    }

    @Transactional(readOnly = true)
    public PostDto findByIdDto(int id) {
        return postSupport.findByIdDto(id);
    }

    @Transactional(readOnly = true)
    public Post findById(int id) {
        return postSupport.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Post> findAll() {
        return postSupport.findAll();
    }

    @Transactional(readOnly = true)
    public List<PostDto> findAllDto() {
        return postSupport.findAllDto();
    }

    @Transactional(readOnly = true)
    public Optional<PostMember> findByUsername(String username){
        return postSupport.findByUsername(username);
    }

    @Transactional
    public RsData<PostMember> syncMember(MemberDto  memberDto){
        return postSyncMemberUseCase.syncMember(memberDto);
    }

    @Transactional
    public PostComment writeComment(int postId, PostMember author, String content){
        return postWriteCommentUseCase.write(postId, author, content);
    }
}
