document.addEventListener('DOMContentLoaded', () => {
    document.getElementById('searchBtn').addEventListener('click', searchIngredient);
});

// 식재료 목록 조회
async function loadIngredientList(params) {
    const tbody = document.getElementById('ingredientTableBody');
    try {
        const response = await fetch('/api/ingredient/list?' + params.toString());
        if (!response.ok) throw new Error('식재료 목록 조회 실패: ' + response.status);

        const list = await response.json();

        if (list.length === 0) {
            tbody.innerHTML = '<tr><td colspan="7" class="text-center text-secondary py-4">조회된 식재료가 없습니다.</td></tr>';
            return;
        }

        tbody.innerHTML = list.map(item => `
            <tr>
              <td>
                <input type="checkbox" class="form-check-input ingredient-check"
                       value="${item.ingredientId}" aria-label="선택">
              </td>
              <td>${item.subCategoryName}</td>
              <td>${item.storageType}</td>
              <td>${item.ingredientName}</td>
              <td>${item.capacity} ${item.capacityUnit}</td>
              <td>${item.supplyPrice.toLocaleString()}원</td>
              <td>
                <button type="button" class="btn btn-outline-primary btn-sm btn-detail"
                        data-ingredient-id="${item.ingredientId}">상세</button>
              </td>
            </tr>
        `).join('');
    } catch (e) {
        console.error(e);
        tbody.innerHTML = '<tr><td colspan="7" class="text-center text-danger py-4">식재료 목록을 불러오지 못했습니다.</td></tr>';
    }
}

// 검색 버튼
function searchIngredient() {
    const params = new URLSearchParams();

    const subCategoryName = document.getElementById('subCategoryName').value;
    if (subCategoryName) params.append('subCategoryName', subCategoryName);

    const storageType = document.getElementById('storageType').value;
    if (storageType) params.append('storageType', storageType);

    const ingredientName = document.getElementById('ingredientName').value.trim();
    if (ingredientName) params.append('ingredientName', ingredientName);

    loadIngredientList(params);
}