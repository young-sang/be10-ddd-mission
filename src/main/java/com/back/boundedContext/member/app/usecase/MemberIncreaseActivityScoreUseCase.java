package com.back.boundedContext.member.app.usecase;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.exception.DomainException;
import com.back.shared.member.event.MemberModifiedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberIncreaseActivityScoreUseCase {

    private final MemberRepository memberRepository;
    private final EventPublisher eventPublisher;

    public int increase(int id, int addscore){
        Member member = memberRepository.findById(id).orElseThrow(() -> new DomainException("404-1", "회원을 찾을 수 없습니다."));
        if(addscore == 0) return member.getActivityScore();
        int score = member.increaseActivityScore(addscore);

        memberRepository.flush();
        eventPublisher.publish(new MemberModifiedEvent(member.toDto()));
        return score;
    }
}
