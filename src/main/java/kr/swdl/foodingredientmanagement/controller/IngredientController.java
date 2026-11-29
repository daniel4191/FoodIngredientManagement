package kr.swdl.foodingredientmanagement.controller;

import kr.swdl.foodingredientmanagement.dto.IngredientSearchRequestDTO;
import kr.swdl.foodingredientmanagement.service.IngredientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientController
 * @since : 2026. 11. 29.
 */
@Controller
@RequiredArgsConstructor
public class IngredientController {
    private final IngredientService ingredientService;

    // 식재료 목록 화면
    @GetMapping("/ingredientList")
    public String ingredientList(Model model,
                                 @ModelAttribute("filter") IngredientSearchRequestDTO filter) {
        model.addAttribute("list", ingredientService.getIngredientList(
                filter.getStorageType(), filter.getSubCategoryName(), filter.getIngredientName()));
        model.addAttribute("subCategoryList", ingredientService.getSubCategoryList());
        model.addAttribute("storageTypeList", ingredientService.getStorageTypeList());
        return "ingredient/ingredientList";
    }
}
