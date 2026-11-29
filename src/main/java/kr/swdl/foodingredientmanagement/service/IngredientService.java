package kr.swdl.foodingredientmanagement.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.dto.*;
import kr.swdl.foodingredientmanagement.repository.IngredientCategoryRepository;
import kr.swdl.foodingredientmanagement.repository.IngredientRepository;
import kr.swdl.foodingredientmanagement.exception.CreateFailedException;
import kr.swdl.foodingredientmanagement.exception.ErrorDomain;
import kr.swdl.foodingredientmanagement.repository.entitiy.IngredientCategories;
import kr.swdl.foodingredientmanagement.repository.vo.IngredientListVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class IngredientService {
    private final IngredientRepository ingredientRepository;
    private static final int PAGE_SIZE = 10;
    private final IngredientCategoryRepository ingredientCategoryRepository;

    @Transactional(readOnly = true)
    public PageInfo<IngredientListResponseDTO> getIngredientList(IngredientSearchRequestDTO request, int page) {
        PageHelper.startPage(page, PAGE_SIZE);
        List<IngredientListVO> list = ingredientRepository.getIngredientList(
                request.getStorageType(), request.getSubCategoryName(), request.getIngredientName());

        return new PageInfo<>(list).convert(this::toIngredientListResponse);
    }

    // 식재료 목록 조회 (조건 검색, 전체)
    @Transactional(readOnly = true)
    public List<IngredientListResponseDTO> getIngredientList(String storageType,
                                                             String subCategoryName,
                                                             String ingredientName) {
        return ingredientRepository.getIngredientList(storageType, subCategoryName, ingredientName).stream()
                .map(this::toIngredientListResponse)
                .toList();
    }
    private IngredientListResponseDTO toIngredientListResponse(IngredientListVO vo) {
        return IngredientListResponseDTO.builder()
                .ingredientId(vo.getIngredientId())
                .ingredientName(vo.getIngredientName())
                .subCategoryName(vo.getSubCategoryName())
                .capacity(vo.getCapacity())
                .capacityUnit(vo.getCapacityUnit())
                .storageType(vo.getStorageType())
                .supplyPrice(vo.getSupplyPrice())
                .build();
    }

    //         식재료    상세 조회 (본사)
    @Transactional(readOnly = true)
    public IngredientDetailDTO findIngredientDetail(Long ingredientId) {
        if (ingredientId == null) {
            throw new IllegalArgumentException("식재료 넘버가 없습니다");
        }

        IngredientDetailDTO detail = ingredientRepository.findIngredientDetail(ingredientId);
        if (detail == null) {
            throw new IllegalArgumentException("식재료정보를 찾을 수 없음::" + ingredientId);
        }
        return detail;
    }

    // 식재료 정보 등록 (본사)
    public Long addIngredientDetail(IngredientInsertDTO ingredientInsertDTO) {
        if (ingredientInsertDTO.getIngredientName() == null || ingredientInsertDTO.getIngredientName().isBlank()) {
            throw new IllegalArgumentException("식재료명은 필수");
        }

        int result = ingredientRepository.addIngredientDetail(ingredientInsertDTO);
        if (result != 1) {
            throw new CreateFailedException(ErrorDomain.INGREDIENT ,"식재료 등록에 실패!!!!!");
        }

        log.info("식재료 등록 완료 ingredientId:     {}", ingredientInsertDTO.getIngredientId());
        return ingredientInsertDTO.getIngredientId();
    }

    // 식재료 정보 수정 (본사)
    public void updateIngredient(IngredientInsertDTO ingredientInsertDTO) {
        if (ingredientInsertDTO.getIngredientId() == null) {
            throw new IllegalArgumentException("수정할 식재료 아이디가ㅇ벗ㅇㅁ없음");
        }

        if (ingredientRepository.findIngredientDetail(ingredientInsertDTO.getIngredientId()) == null) {
            throw new IllegalArgumentException("식재료 정보없음 ingredientId:" + ingredientInsertDTO.getIngredientId());
        }

        int result = ingredientRepository.updateIngredientDetail(ingredientInsertDTO);
        if (result != 1) {
            throw new IllegalStateException("식재료 수정 실패 ingredientId:" + ingredientInsertDTO.getIngredientId());
        }
    }

    // 식재료 정보 삭제 (본사
    public int deleteIngredient(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("삭제할 식재료를 선택해주세요.!");
        }
        int result = ingredientRepository.deleteIngredientDetail(ids);
        return result;
    }

    // 분류 드롭다운 목록
    @Transactional(readOnly = true)
    public List<String> getSubCategoryList() {
        return ingredientRepository.getSubCategoryList();
    }

    // 보관유형 드롭다운 목록
    @Transactional(readOnly = true)
    public List<String> getStorageTypeList() {
        return ingredientRepository.getStorageTypeList();
    }

    // 식재료 상세 (화면용)
    @Transactional(readOnly = true)
    public IngredientDetailResponseDTO getIngredientDetail(Long ingredientId) {
        IngredientDetailDTO d = ingredientRepository.findIngredientDetail(ingredientId);
        if (d == null) return null;   // 없는 식재료

        return IngredientDetailResponseDTO.builder()
                .ingredientId(d.getIngredientId())
                .ingredientName(d.getIngredientName())
                .majorCategoryName(d.getMajorCategoryName())
                .subCategoryName(d.getSubCategoryName())
                .orderUnit(d.getOrderUnit())
                .capacity(d.getCapacity())
                .capacityUnit(d.getCapacityUnit())
                .storageType(d.getStorageType())
                .supplyPrice(d.getSupplyPrice())
                .supplyQuantity(d.getSupplyQuantity())
                .managementMethod(d.getManagementMethod())
                .expirationPeriod(d.getExpirationPeriod())
                .consumptionPeriod(d.getConsumptionPeriod())
                .summerConsumptionPeriod(d.getSummerConsumptionPeriod())
                .usableFlag(d.getUsableFlag())
                .registAt(d.getRegistAt() == null ? null : d.getRegistAt().toLocalDateTime())
                .build();
    }

    @Transactional(readOnly = true)
    public List<String> getSubCategoryListByMajor(String majorCategoryName) {
        return ingredientCategoryRepository.getSubCategoryNameByMajorCategoryName(majorCategoryName);
    }

    // 식재료 등록 (화면용)
    public Long addIngredient(IngredientAddRequestDTO request) {

        String major = request.getMajorCategoryName();
        String sub = request.getSubCategoryName() == null ? null : request.getSubCategoryName().trim();

        if (sub == null || sub.isEmpty()) {
            throw new IllegalArgumentException("소분류는 필수");
        }

        if (major == null || major.isBlank()) {
            throw new IllegalArgumentException("대분류는 필수");
        }

        if (!ingredientCategoryRepository.getSubCategoryNameByMajorCategoryName(major).contains(sub)) {
            ingredientCategoryRepository.save(IngredientCategories.builder()
                    .majorCategoryName(major)
                    .subCategoryName(sub)
                    .build());
        }

        IngredientInsertDTO insert = IngredientInsertDTO.builder()
                .ingredientName(request.getIngredientName())
                .majorCategoryName(major)
                .subCategoryName(sub)
                .orderUnit(request.getOrderUnit())
                .capacity(request.getCapacity())
                .capacityUnit(request.getCapacityUnit())
                .storageType(request.getStorageType())
                .expirationPeriod(request.getExpirationPeriod())
                .managementMethod(request.getManagementMethod())
                .consumptionPeriod(request.getConsumptionPeriod())
                .summerConsumptionPeriod(request.getSummerConsumptionPeriod())
                .supplyPrice(request.getSupplyPrice())
                .supplyQuantity(request.getSupplyQuantity())
                .build();
        return addIngredientDetail(insert);
    }

}
