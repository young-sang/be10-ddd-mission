package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.rsData.RsData;
import com.back.shared.cash.event.CashMemberCreatedEvent;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashSyncMemberUseCase {
    private final CashMemberRepository cashMemberRepository;
    private final EventPublisher eventPublisher;

    public RsData<CashMember> syncMember(MemberDto memberDto){
        boolean isNew = true;
        if(cashMemberRepository.existsById(memberDto.getId())){
            isNew = false;
        }

        CashMember cashMember = cashMemberRepository.save(new CashMember(
                memberDto.getId(),
                memberDto.getCreateDate(),
                memberDto.getModifyDate(),
                memberDto.getUsername(),
                memberDto.getNickname(),
                memberDto.getActivityScore()
        ));

        if(isNew){
            eventPublisher.publish(new CashMemberCreatedEvent(cashMember.toDto()));
        }
        return new RsData<>("201-3", "맴버 복사 저장 완료", cashMember);
    }
}
