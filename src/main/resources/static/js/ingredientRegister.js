document.addEventListener("DOMContentLoaded", function () {

    // 중복 생성 방지
    if (document.getElementById("ingredientRegisterModal")) return;

    // 등록 모달 생성
    const modalHTML = `
        <div class="modal fade" id="ingredientRegisterModal"
             tabindex="-1" aria-labelledby="ingredientRegisterTitle"
             aria-hidden="true">

            <div class="modal-dialog modal-lg modal-dialog-scrollable h-100 my-0 py-3">
                <div class="modal-content h-100">

                    <div class="modal-header">
                        <h5 class="modal-title fw-bold" id="ingredientRegisterTitle">
                            식재료 등록
                        </h5>
                        <button type="button" class="btn-close"
                                data-bs-dismiss="modal" aria-label="닫기"></button>
                    </div>

                    <form id="ingredientRegisterForm" class="d-flex flex-column flex-grow-1 overflow-hidden">

                        <div class="modal-body overflow-y-auto">

    <!-- 1. 기본 식재료 정보 -->
    <div class="bg-light rounded p-3 mb-3">
        <h6 class="fw-bold mb-3">기본 식재료 정보</h6>
        <div class="row g-3">
            <div class="col-md-6">
                <label for="regIngredientName" class="form-label fw-semibold">식재료명</label>
                <input type="text" class="form-control" id="regIngredientName" name="ingredientName"
                       placeholder="예: 토마토" required>
            </div>
            <div class="col-md-6">
                <label for="regMajorCategory" class="form-label fw-semibold">식재료 대분류</label>
                <select class="form-select" id="regMajorCategory" name="majorCategoryName" required>
                    <option value="">대분류 선택</option>
                    <option value="비가공식품">비가공식품</option>
                    <option value="가공식품">가공식품</option>
                </select>
            </div>
            <div class="col-md-6">
    <label for="regSubCategory" class="form-label fw-semibold">식재료 소분류</label>
    <select class="form-select" id="regSubCategory" name="subCategoryName" required disabled>
        <option value="">대분류를 먼저 선택하세요</option>
    </select>
    <input type="text" class="form-control mt-2 d-none" id="regSubCategoryDirect"
           placeholder="새 소분류를 입력하세요 (예: 과일류)" maxlength="50">
</div>
            <div class="col-md-6">
                <label for="regOrderUnit" class="form-label fw-semibold">입고 단위</label>
                <input type="text" class="form-control" id="regOrderUnit" name="orderUnit"
                       placeholder="예: 박스, 봉, 판" required>
            </div>
            <div class="col-md-6">
                <label for="regCapacity" class="form-label fw-semibold">용량</label>
                <input type="number" class="form-control" id="regCapacity" name="capacity"
                       min="1" step="1" placeholder="예: 1000" required>
            </div>
            <div class="col-md-6">
                <label for="regCapacityUnit" class="form-label fw-semibold">용량 단위</label>
                <select class="form-select" id="regCapacityUnit" name="capacityUnit" required>
                    <option value="">단위 선택</option>
                    <option value="g">g</option>
                    <option value="kg">kg</option>
                    <option value="ml">ml</option>
                    <option value="L">L</option>
                    <option value="개">개</option>
                    <option value="장">장</option>
                </select>
            </div>
        </div>
    </div>

    <!-- 2. 보관 및 소비기한 정보 -->
    <div class="bg-light rounded p-3 mb-3">
        <h6 class="fw-bold mb-3">보관 및 소비기한 정보</h6>
        <div class="row g-3">
            <div class="col-md-6">
                <label for="regStorageType" class="form-label fw-semibold">보관유형</label>
                <select class="form-select" id="regStorageType" name="storageType" required>
                    <option value="">보관유형 선택</option>
                    <option value="냉동">냉동</option>
                    <option value="냉장">냉장</option>
                    <option value="실온">실온</option>
                </select>
            </div>
            <div class="col-md-6">
                <label for="regExpirationPeriod" class="form-label fw-semibold">유통기한 (일)</label>
                <input type="number" class="form-control" id="regExpirationPeriod" name="expirationPeriod"
                       min="1" placeholder="예: 30" required>
            </div>
            <div class="col-md-6">
                <label for="regManagementMethod" class="form-label fw-semibold">관리방식</label>
                <select class="form-select" id="regManagementMethod" name="managementMethod" required>
                    <option value="">관리방식 선택</option>
                    <option value="손질">손질</option>
                    <option value="개봉">개봉</option>
                    <option value="해동">해동</option>
                </select>
            </div>
            <div class="col-md-6">
                <label for="regConsumptionPeriod" class="form-label fw-semibold">소비기한 (일)</label>
                <input type="number" class="form-control" id="regConsumptionPeriod" name="consumptionPeriod"
                       min="1" placeholder="예: 3" required>
            </div>
            <div class="col-md-6">
                <label for="regSummerConsumptionPeriod" class="form-label fw-semibold">여름 소비기한 (일)</label>
                <input type="number" class="form-control" id="regSummerConsumptionPeriod"
       name="summerConsumptionPeriod" min="1" placeholder="예: 2" required>
            </div>
        </div>
    </div>

    <!-- 3. 공급 정보 -->
    <div class="bg-light rounded p-3">
        <h6 class="fw-bold mb-3">공급 정보</h6>
        <div class="row g-3">
            <div class="col-md-6">
                <label for="regSupplyPrice" class="form-label fw-semibold">공급가액 (원)</label>
                <input type="number" class="form-control" id="regSupplyPrice" name="supplyPrice"
                       min="0" placeholder="예: 15000" required>
            </div>
            <div class="col-md-6">
                <label for="regSupplyQuantity" class="form-label fw-semibold">공급 수량</label>
                <input type="number" class="form-control" id="regSupplyQuantity" name="supplyQuantity"
                       min="1" step="1" placeholder="예: 10" required>
            </div>
        </div>
    </div>

</div>

                        <div class="modal-footer">
                            <button type="button" class="btn btn-outline-secondary"
                                    data-bs-dismiss="modal">취소</button>
                            <button type="submit" class="btn btn-primary">등록</button>
                        </div>

                    </form>
                </div>
            </div>
        </div>
    `;

    document.body.insertAdjacentHTML("beforeend", modalHTML);

    const modalElement = document.getElementById("ingredientRegisterModal");
    const form = document.getElementById("ingredientRegisterForm");
    const majorCategory = document.getElementById("regMajorCategory");
    const subCategory = document.getElementById("regSubCategory");
    const subCategoryDirect = document.getElementById("regSubCategoryDirect");
    const DIRECT = "__direct__";

    function toggleDirectInput(show) {
        subCategoryDirect.classList.toggle("d-none", !show);
        subCategoryDirect.required = show;
        if (!show) subCategoryDirect.value = "";
    }

    function resetSubCategory(message) {
        subCategory.replaceChildren(new Option(message, ""));
        subCategory.disabled = true;
        toggleDirectInput(false);
    }


//
    window.openIngredientRegisterModal = function () {
        form.reset();
        resetSubCategory("대분류를 먼저 선택하세요");
        bootstrap.Modal.getOrCreateInstance(modalElement).show();
    };

// 대분류 선택 → 소분류 조회
    majorCategory.addEventListener("change", async function () {
        if (!majorCategory.value) {
            resetSubCategory("대분류를 먼저 선택하세요");
            return;
        }

        try {
            const response = await fetch("/api/ingredient/sub-categories?majorCategoryName=" + encodeURIComponent(majorCategory.value));
            if (!response.ok) throw new Error("소분류 조회에 실패했습니다.");

            const names = await response.json();   // ["계란류", "채소류"]

            resetSubCategory("소분류 선택");
            names.forEach(name => subCategory.add(new Option(name, name)));
            subCategory.add(new Option("직접 입력", DIRECT));
            subCategory.disabled = false;
        } catch (error) {
            alert(error.message);
        }
    });

    subCategory.addEventListener("change", function () {
        toggleDirectInput(subCategory.value === DIRECT);
    });

// 식재료 등록
    form.addEventListener("submit", async function (event) {
        event.preventDefault();
        if (!form.reportValidity()) return;

        const data = Object.fromEntries(new FormData(form).entries());

        if (data.subCategoryName === DIRECT) {
            data.subCategoryName = subCategoryDirect.value.trim();
        }

        ["capacity", "expirationPeriod", "consumptionPeriod", "summerConsumptionPeriod", "supplyPrice", "supplyQuantity"]
            .forEach(key => data[key] = Number(data[key]));


        try {
            const response = await fetch("/api/ingredient", {
                method: "POST", headers: {"Content-Type": "application/json"}, body: JSON.stringify(data)
            });
            if (!response.ok) throw new Error("식재료 등록에 실패했습니다.");

            alert("식재료가 등록되었습니다.");
            bootstrap.Modal.getInstance(modalElement).hide();

           
            if (typeof loadIngredientList === "function") {
                loadIngredientList(1);
            }
        } catch (error) {
            alert(error.message);
        }
    });
});
