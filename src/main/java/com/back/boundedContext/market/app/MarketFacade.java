package com.back.boundedContext.market.app;

import com.back.boundedContext.market.app.usecase.MarketCreateCartUseCase;
import com.back.boundedContext.market.app.usecase.MarketSaveProductUseCase;
import com.back.boundedContext.market.app.usecase.MarketSupport;
import com.back.boundedContext.market.app.usecase.MarketSyncMemberUseCase;
import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Product;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.MarketMemberDto;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class MarketFacade {
    private final MarketSyncMemberUseCase marketSyncMemberUseCase;
    private final MarketSaveProductUseCase marketSaveProductUseCase;
    private final MarketSupport marketSupport;
    private final MarketCreateCartUseCase marketCreateCartUseCase;

    @Transactional
    public RsData<MarketMember> syncMember(MemberDto memberDto){
        return marketSyncMemberUseCase.syncMember(memberDto);
    }

    @Transactional
    public long productsCount(){
        return marketSupport.count();
    }

    @Transactional
    public MarketMember findMemberByUsername(String username){
        return marketSupport.findMemberByUsername(username);
    }

    @Transactional
    public Product createProduct(PostDto postDto, long price){
        return marketSaveProductUseCase.save(postDto, price);
    }

    @Transactional
    public RsData<Cart> createCart(MarketMemberDto memberDto){
        return marketCreateCartUseCase.create(memberDto);
    }

    @Transactional
    public Product findProductById(int id){
        return marketSupport.findProductById(id);
    }

    @Transactional(readOnly = true)
    public Cart findCartByMarketMember(MarketMember member){
        return marketSupport.findCartByMarketMember(member);
    }
}
