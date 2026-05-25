package spring_boot.session09ex03;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InventoryService {
    public void updateStock(String productId, int qty) {
        log.info("Bắt đầu cập nhật kho cho SP: " + productId + ", SL: " + qty);
    }
}
