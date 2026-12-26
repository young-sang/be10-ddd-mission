package com.back.boundedContext.market.app.usecase;

import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Product;
import com.back.boundedContext.market.out.MarketCartRepository;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.boundedContext.market.out.MarketProductRepository;
import com.back.global.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketSupport {

    private final MarketProductRepository marketProductRepository;
    private final MarketMemberRepository marketMemberRepository;
    private final MarketCartRepository marketCartRepository;

    public long count(){
        return marketProductRepository.count();
    }

    public MarketMember findMemberByUsername(String username){
        return marketMemberRepository.findByUsername(username).orElseThrow(() -> new DomainException("401-1", "회원을 찾을 수 없습니다."));
    }

    public Product findProductById(int id){
        return marketProductRepository.findById(id).orElseThrow(() -> new DomainException("404-2", "상품을 찾을 수 없습니다."));
    }

    public Cart findCartByMarketMember(MarketMember member){
        return marketCartRepository.findByMarketMember(member).orElseThrow(() -> new DomainException("401-3", "장바구니를 찾을 수 없습니다."));
    }
}
