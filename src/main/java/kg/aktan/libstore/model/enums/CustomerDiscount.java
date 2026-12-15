package kg.aktan.libstore.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CustomerDiscount {
    NONE("Без скидки", 0),
    BRONZE("Бронзовая скидка", 3),
    SILVER("Серебряная скидка", 7),
    GOLD("Золотая скидка", 10);

    private final String str;
    private final int value;
}
