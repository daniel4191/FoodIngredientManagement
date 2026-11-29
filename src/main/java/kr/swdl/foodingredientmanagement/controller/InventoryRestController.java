package kr.swdl.foodingredientmanagement.controller;

import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.controller.request.HQInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.controller.request.StoreInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.controller.response.HQInventoryDetailResponseDTO;
import kr.swdl.foodingredientmanagement.controller.response.HQInventoryListResponseDTO;
import kr.swdl.foodingredientmanagement.controller.response.StoreInventoryDetailResponseDTO;
import kr.swdl.foodingredientmanagement.controller.response.StoreInventoryListResponseDTO;
import kr.swdl.foodingredientmanagement.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : StoreInventoryRestController
 * @since : 2026. 11. 26.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class InventoryRestController {
    private final InventoryService inventoryService;

    // 본사
    // 본사 재고 목록 (검색 + 페이징)
    @GetMapping("/inventory/list")
    public PageInfo<HQInventoryListResponseDTO> getHqInventoryList(@ModelAttribute HQInventorySearchRequestDTO request,
                                                                   @RequestParam(defaultValue = "1") int page) {
        return inventoryService.getHqInventoryList(request, page);
    }

    // 본사 재고 상세
    @GetMapping("/inventory/detail")
    public ResponseEntity<HQInventoryDetailResponseDTO> getHqInventoryDetail(@RequestParam Long storeId,
                                                                             @RequestParam Long ingredientId,
                                                                             @RequestParam Long orderDetailId) {
        HQInventoryDetailResponseDTO detail = inventoryService.getHqInventoryDetail(storeId, ingredientId, orderDetailId);
        return detail == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(detail);
    }

    // 직영점
    // 직영점 재고 목록 (검색 + 페이징)
    @GetMapping("/store/inventory/list")
    public PageInfo<StoreInventoryListResponseDTO> getStoreInventoryList(@ModelAttribute StoreInventorySearchRequestDTO request,
                                                                         @RequestParam(defaultValue = "1") int page) {
        return inventoryService.getStoreInventoryList(request, page);
    }

    // 직영점 재고 상세
    @GetMapping("/store/inventory/detail")
    public ResponseEntity<StoreInventoryDetailResponseDTO> getStoreInventoryDetail(@RequestParam Long ingredientId) {
        StoreInventoryDetailResponseDTO detail = inventoryService.getStoreInventoryDetail(ingredientId);
        return detail == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(detail);
    }
}
