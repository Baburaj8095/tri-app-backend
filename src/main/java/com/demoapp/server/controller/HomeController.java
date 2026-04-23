package com.demoapp.server.controller;

import com.demoapp.server.domain.Product;
import com.demoapp.server.dto.HomeDtos;
import com.demoapp.server.repository.BannerRepository;
import com.demoapp.server.repository.DealRepository;
import com.demoapp.server.repository.ProductRepository;
import com.demoapp.server.repository.UserRepository;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HomeController {
    private final ProductRepository productRepository;
    private final BannerRepository bannerRepository;
    private final DealRepository dealRepository;
    private final UserRepository userRepository;

    public HomeController(ProductRepository productRepository,
                          BannerRepository bannerRepository,
                          DealRepository dealRepository,
                          UserRepository userRepository) {
        this.productRepository = productRepository;
        this.bannerRepository = bannerRepository;
        this.dealRepository = dealRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/home")
    public HomeDtos.HomeResponse getHome(Authentication authentication) {
        String userName = null;
        if (authentication != null) {
            try {
                java.util.UUID userId = java.util.UUID.fromString(authentication.getName());
                userName = userRepository.findById(userId).map(u -> u.getName()).orElse(null);
            } catch (IllegalArgumentException ignored) {
                userName = null;
            }
        }
        List<HomeDtos.QuickAction> quickActions = List.of(
                new HomeDtos.QuickAction("Reorder", "repeat"),
                new HomeDtos.QuickAction("Offers", "tag"),
                new HomeDtos.QuickAction("Support", "help")
        );
        List<HomeDtos.HeroCard> heroCards = List.of(
                new HomeDtos.HeroCard("Daily essentials", "Save on top picks", "https://picsum.photos/seed/hero1/600/400"),
                new HomeDtos.HeroCard("Quick recharge", "Snacks & drinks", "https://picsum.photos/seed/hero2/600/400")
        );

        List<Product> products = productRepository.search(null, true, null, org.springframework.data.domain.PageRequest.of(0, 12))
                .getContent();
        List<HomeDtos.ProductCard> productCards = products.stream()
                .map(p -> new HomeDtos.ProductCard(p.getId(), p.getTitle(), p.getImageUrl(), p.getPrice(), p.getMrp(), p.getRating()))
                .collect(Collectors.toList());

        Instant now = Instant.now();
        List<HomeDtos.DealCard> dealCards = dealRepository.findByActiveTrueAndStartsAtBeforeAndEndsAtAfter(now, now).stream()
                .map(d -> new HomeDtos.DealCard(d.getId(), d.getProduct().getId(), d.getProduct().getTitle(), d.getProduct().getImageUrl(), d.getOffPct(), d.getTag()))
                .collect(Collectors.toList());

        List<HomeDtos.BannerCard> bannerCards = bannerRepository.findByActiveTrueOrderBySortOrderAsc().stream()
                .map(b -> new HomeDtos.BannerCard(b.getId(), b.getImageUrl(), b.getDeeplink()))
                .collect(Collectors.toList());

        List<HomeDtos.Section> sections = List.of(
                new HomeDtos.Section("Popular picks", "PRODUCT_ROW", productCards, null, null),
                new HomeDtos.Section("Hot deals", "DEAL_GRID", null, dealCards, null),
                new HomeDtos.Section("Featured", "BANNER", null, null, bannerCards)
        );

        return new HomeDtos.HomeResponse(userName, quickActions, "Delivering in 24 mins", heroCards, sections);
    }
}