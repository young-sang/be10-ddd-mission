package com.back.boundedContext.market.in;

import com.back.boundedContext.market.app.MarketFacade;
import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Product;
import com.back.shared.post.dto.PostDto;
import com.back.shared.post.out.PostApiClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Configuration
@Slf4j
public class MarketDataInit {
    private final MarketDataInit self;
    private final MarketFacade marketFacade;
    private final PostApiClient postApiClient;

    public MarketDataInit(
            @Lazy MarketDataInit self,
            MarketFacade marketFacade,
            PostApiClient postApiClient) {
        this.self = self;
        this.marketFacade = marketFacade;
        this.postApiClient = postApiClient;
    }

    @Bean
    @Order(3)
    public ApplicationRunner marketDataInitApplicationRunner() {
        return args -> {
            self.makeBaseProducts();
            self.makeBaseCartItems();
        };
    }

    @Transactional
    public void makeBaseProducts() {
        if (marketFacade.productsCount() > 0) return;

        List<PostDto> posts = postApiClient.getPostList();

        PostDto post1 = posts.get(5);
        PostDto post2 = posts.get(4);
        PostDto post3 = posts.get(3);
        PostDto post4 = posts.get(2);
        PostDto post5 = posts.get(1);
        PostDto post6 = posts.get(0);


        Product product1 = marketFacade.createProduct(
                post1,
                10_000
        );

        Product product2 = marketFacade.createProduct(
                post2,
                15_000
        );

        Product product3 = marketFacade.createProduct(
                post3,
                20_000
        );

        Product product4 = marketFacade.createProduct(
                post4,
                25_000
        );

        Product product5 = marketFacade.createProduct(
                post5,
                30_000
        );

        Product product6 = marketFacade.createProduct(
                post6,
                35_000
        );
    }

    @Transactional
    public void makeBaseCartItems() {
        MarketMember user1Member = marketFacade.findMemberByUsername("user1");
        MarketMember user2Member = marketFacade.findMemberByUsername("user2");
        MarketMember user3Member = marketFacade.findMemberByUsername("user3");

        Cart cart1 = marketFacade.findCartByMarketMember(user1Member);
        Cart cart2 = marketFacade.findCartByMarketMember(user2Member);
        Cart cart3 = marketFacade.findCartByMarketMember(user3Member);

        Product product1 = marketFacade.findProductById(1);
        Product product2 = marketFacade.findProductById(2);
        Product product3 = marketFacade.findProductById(3);
        Product product4 = marketFacade.findProductById(4);
        Product product5 = marketFacade.findProductById(5);
        Product product6 = marketFacade.findProductById(6);

        if (cart1.hasItems()) return;

        cart1.addItem(product1);
        cart1.addItem(product2);
        cart1.addItem(product3);
        cart1.addItem(product4);

        cart2.addItem(product1);
        cart2.addItem(product2);
        cart2.addItem(product3);

        cart3.addItem(product1);
        cart3.addItem(product2);
    }
}