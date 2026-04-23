package com.demoapp.server.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class HomeDtos {
    public record QuickAction(String title, String icon) {
    }

    public record HeroCard(String title, String subtitle, String imageUrl) {
    }

    public record ProductCard(UUID id, String title, String imageUrl, BigDecimal price, BigDecimal mrp, BigDecimal rating) {
    }

    public record DealCard(UUID id, UUID productId, String productTitle, String imageUrl, int offPct, String tag) {
    }

    public record BannerCard(UUID id, String imageUrl, String deeplink) {
    }

    public record Section(String title, String type, List<ProductCard> products, List<DealCard> deals, List<BannerCard> banners) {
    }

    public record HomeResponse(
            String userName,
            List<QuickAction> quickActions,
            String deliveryText,
            List<HeroCard> heroCards,
            List<Section> sections
    ) {
    }
}