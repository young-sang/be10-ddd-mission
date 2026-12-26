package com.back.boundedContext.market.app.usecase;

import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.rsData.RsData;
import com.back.shared.market.event.MarketMemberCreatedEvent;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketSyncMemberUseCase {

    private final MarketMemberRepository marketMemberRepository;
    private final EventPublisher eventPublisher;

    public RsData<MarketMember> syncMember(MemberDto memberDto){
        boolean isNew = true;
        if(marketMemberRepository.existsById(memberDto.getId())) isNew = false;
        MarketMember member = marketMemberRepository.save(new MarketMember(
                memberDto.getId(),
                memberDto.getCreateDate(),
                memberDto.getModifyDate(),
                memberDto.getUsername(),
                memberDto.getNickname(),
                memberDto.getActivityScore()
        ));

        if(isNew){
            eventPublisher.publish(new MarketMemberCreatedEvent(member.toDto()));
        }
        return new RsData<>("201-3", "맴버 복사 저장 완료", member);

    }
}
