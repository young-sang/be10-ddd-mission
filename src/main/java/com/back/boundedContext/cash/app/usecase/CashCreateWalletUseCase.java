package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.boundedContext.cash.out.CashWalletRepository;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import com.back.shared.cash.dto.CashMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashCreateWalletUseCase {
    private final CashWalletRepository cashWalletRepository;
    private final CashMemberRepository cashMemberRepository;

    public RsData<CashWallet> create(CashMemberDto cashMemberDto){
        CashMember member = cashMemberRepository.findById(cashMemberDto.getId()).orElseThrow(() -> new DomainException("404-1", "회원을 찾을 수 없습니다."));
        CashWallet cashWallet = cashWalletRepository.findByHolder(member).orElseGet(() -> cashWalletRepository.save(new CashWallet(member)));
        return new RsData<>("201-4", "회원 지갑이 생성되었습니다.", cashWallet);

    }
}
