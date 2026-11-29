package kr.swdl.foodingredientmanagement.controller;

import kr.swdl.foodingredientmanagement.controller.request.HQInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.controller.request.StoreInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : HQInventoryController
 * @since : 2026. 11. 26.
 */
@Controller
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    // 본사 재고 목록 화면
    @GetMapping("/hqInventoryList")
    public String hqInventoryList(Model model,
                                  @ModelAttribute("filter") HQInventorySearchRequestDTO filter,
                                  @RequestParam(defaultValue = "1") int page) {
        model.addAttribute("list", inventoryService.getHqInventoryList(filter, page));
        return "inventory/hqInventoryList";
    }

    // 직영점 재고 목록 화면
    @GetMapping("/storeInventoryList")
    public String storeInventoryList(Model model,
                                     @ModelAttribute("filter") StoreInventorySearchRequestDTO filter,
                                     @RequestParam(defaultValue = "1") int page) {
        model.addAttribute("list", inventoryService.getStoreInventoryList(filter, page));
        model.addAttribute("subCategoryList", inventoryService.getSubCategoryList());
        return "inventory/storeInventoryList";
    }
}
