package kr.swdl.foodingredientmanagement.controller;

import kr.swdl.foodingredientmanagement.dto.HqDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.dto.StoreDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.dto.UserDTO;
import kr.swdl.foodingredientmanagement.security.uitl.AuthUser;
import kr.swdl.foodingredientmanagement.service.DisposalCategoryService;
import kr.swdl.foodingredientmanagement.service.DisposalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class DisposalController {

    private final DisposalService disposalService;
    private final DisposalCategoryService disposalCategoryService;

    @GetMapping("/hq/disposalList")
    public String disposalList(Model model,
                               @AuthUser UserDTO userDTO,
                               @ModelAttribute HqDisposalSerachFilterDTO filter,
                               @RequestParam(defaultValue = "1") int page,
                               @RequestParam(defaultValue = "5") int size) {
        // TODO : 페이지가 처음 열리는 경우에는 본인 아이디로만 접근하면 된다. 다른 필터가 필요없다. 메서드 오버로딩할것.
        model.addAttribute("disposalTypeList", disposalCategoryService.getDisposalTypes());
        model.addAttribute("list", disposalService.getHqDisposals(filter, userDTO.getUserId(), page, size));
        model.addAttribute("disposalSummary", disposalService.getHqDisposalSummary(userDTO.getUserId()));

        return "disposal/hqDisposalList";
    }

    @GetMapping("/store/disposalList")
    public String storeDisposalList(Model model,
                                    @AuthUser UserDTO userDTO,
                                    @ModelAttribute StoreDisposalSerachFilterDTO filter,
                                    @RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "5") int size) {
        // TODO : 페이지가 처음 열리는 경우에는 본인 아이디로만 접근하면 된다. 다른 필터가 필요없다. 메서드 오버로딩할것.
        model.addAttribute("needToUpdateAppInfoCount", disposalService.getCountNeedToUpdateAppInfoByStoreId(userDTO.getStoreId()));
        model.addAttribute("list", disposalService.getStoreDisposals(filter, userDTO.getStoreId(), page, size));
        return "disposal/storeDisposalList";
    }
}
