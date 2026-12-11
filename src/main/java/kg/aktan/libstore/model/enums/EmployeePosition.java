package kg.aktan.libstore.model.enums;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum EmployeePosition {
    SELLER("Продавец"),
    INVENTORY_MANAGER("Менеджер по инвентарю");

    private final String str;
}
