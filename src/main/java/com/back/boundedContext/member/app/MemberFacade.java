package com.back.boundedContext.member.app;

import com.back.boundedContext.member.app.usecase.MemberGetRandomSecureTipUseCase;
import com.back.boundedContext.member.app.usecase.MemberIncreaseActivityScoreUseCase;
import com.back.boundedContext.member.app.usecase.MemberJoinUseCase;
import com.back.boundedContext.member.app.usecase.MemberSupport;
import com.back.boundedContext.member.domain.Member;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class MemberFacade {

    private final MemberJoinUseCase memberJoinUseCase;
    private final MemberSupport memberSupport;
    private final MemberGetRandomSecureTipUseCase memberGetRandomSecureTipUseCase;
    private final MemberIncreaseActivityScoreUseCase memberIncreaseActivityScoreUseCase;

    @Transactional
    public RsData<Member> join(String username, String password, String nickname){
        return memberJoinUseCase.join(username, password, nickname);
    }

    @Transactional(readOnly = true)
    public Optional<Member> findById(int id){
        return memberSupport.findById(id);
    }

    @Transactional(readOnly = true)
    public long count() {
        return memberSupport.count();
    }

    public String getRandomSecureTip(){
        return memberGetRandomSecureTipUseCase.getRandomSecureTip();
    }


    @Transactional
    public int increaseActivityScore(int memberId, int score) {
        return memberIncreaseActivityScoreUseCase.increase(memberId, score);
    }

}
