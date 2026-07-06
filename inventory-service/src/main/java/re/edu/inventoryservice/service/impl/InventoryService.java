package re.edu.inventoryservice.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.edu.inventoryservice.entity.InventoryStock;
import re.edu.inventoryservice.exception.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {
    private final static List<InventoryStock> inventoryStockList;

    static {
        inventoryStockList = new ArrayList<>();

        // Thuốc giảm đau hạ sốt
        inventoryStockList.add(new InventoryStock(
                1L, "Paracetamol 500mg", 500
        ));

        // Kháng sinh
        inventoryStockList.add(new InventoryStock(
                2L, "Amoxicillin 500mg", 300
        ));

        // Trị dạ dày
        inventoryStockList.add(new InventoryStock(
                3L, "Omeprazole 20mg", 200
        ));

        // Tăng sức đề kháng
        inventoryStockList.add(new InventoryStock(
                4L, "Vitamin C 1000mg", 400
        ));

        // Kháng viêm
        inventoryStockList.add(new InventoryStock(
                5L, "Ibuprofen 400mg", 350
        ));

        // Chống dị ứng
        inventoryStockList.add(new InventoryStock(
                6L, "Cetirizine 10mg", 450
        ));
    }

    @Transactional
    public void updateStock(Long productId, int quantity) {
        log.info("Processing stock update for product: {}, quantity change: {}", productId, quantity);

        // 1. Kiểm tra tồn tại
        InventoryStock ist= inventoryStockList.stream()
                .filter(s -> s.getId().equals(productId))
                .findFirst()
                .orElseThrow(
                        () -> new ResourceNotFoundException("Không tìm thấy sản phẩm tương ứng")
                );

        // 2. Kiểm tra quantity có đủ không
        if (ist.getQuantity() < quantity) {
            throw new RuntimeException("Số lượng trong kho không đủ. Hiện có: " + ist.getQuantity());
        }

        // 3. Trừ tồn kho
        ist.setQuantity(ist.getQuantity() - quantity);

        log.info("Successfully decreased stock for product: {}", productId);
    }


}