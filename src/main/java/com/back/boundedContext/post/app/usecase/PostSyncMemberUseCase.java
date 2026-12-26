package com.back.boundedContext.post.app.usecase;

import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostMemberRepository;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostSyncMemberUseCase {
    private final PostMemberRepository postMemberRepository;

    public RsData<PostMember> syncMember(MemberDto memberDto){
        PostMember postmember = postMemberRepository.save(new PostMember(
                memberDto.getId(),
                memberDto.getCreateDate(),
                memberDto.getModifyDate(),
                memberDto.getUsername(),
                memberDto.getNickname(),
                memberDto.getActivityScore()
        ));
        return new RsData<>("201-3", "맴버 복사 저장 완료", postmember);
    }
}
