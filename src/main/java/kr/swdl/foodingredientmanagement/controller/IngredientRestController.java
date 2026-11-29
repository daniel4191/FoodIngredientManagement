package kr.swdl.foodingredientmanagement.controller;

import kr.swdl.foodingredientmanagement.dto.IngredientListResponseDTO;
import kr.swdl.foodingredientmanagement.dto.IngredientSearchRequestDTO;
import kr.swdl.foodingredientmanagement.service.IngredientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientRestController
 * @since : 2026. 11. 29.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class IngredientRestController {
    private final IngredientService ingredientService;

    // 식재료 목록 검색
    @GetMapping("/ingredient/list")
    public List<IngredientListResponseDTO> getIngredientList(@ModelAttribute IngredientSearchRequestDTO request) {
        return ingredientService.getIngredientList(
                request.getStorageType(), request.getSubCategoryName(), request.getIngredientName());
    }
}
