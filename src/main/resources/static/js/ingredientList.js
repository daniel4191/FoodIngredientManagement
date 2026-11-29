let currentParams = new URLSearchParams();
document.addEventListener('DOMContentLoaded', () => {
    document.getElementById('searchBtn').addEventListener('click', searchIngredient);

    // 페이지 버튼 (이전 / 숫자 / 다음)
    document.querySelectorAll('#prevPageBtn, #nextPageBtn, .page-number-btn').forEach(btn => {
        btn.addEventListener('click', () => loadIngredientList(Number(btn.dataset.page)));
    });
});
// 식재료 목록 조회
async function loadIngredientList(page = 1) {
    const tbody = document.getElementById('ingredientTableBody');
    const params = new URLSearchParams(currentParams);
    params.set('page', page);

    try {
        const response = await fetch('/api/ingredient/list?' + params.toString());
        if (!response.ok) throw new Error('식재료 목록 조회 실패: ' + response.status);

        const data = await response.json();   // PageInfo
        const list = data.list;

        updatePagination(data.pageNum, data.pages);
        updateListFooter(data);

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

    currentParams = params;
    loadIngredientList(1);
}


function updatePagination(currentPage, totalPages) {
    const pageButtons = document.querySelectorAll('.page-number-btn');
    const prevBtn = document.getElementById('prevPageBtn');
    const nextBtn = document.getElementById('nextPageBtn');
    const blockSize = pageButtons.length;   // 5

    const startPage = Math.floor((Math.max(1, currentPage) - 1) / blockSize) * blockSize + 1;
    const endPage = Math.min(startPage + blockSize - 1, totalPages);

    pageButtons.forEach((btn, i) => {
        const page = startPage + i;
        const out = page > totalPages;
        btn.textContent = page;
        btn.dataset.page = page;
        btn.parentElement.hidden = out;
        btn.parentElement.classList.toggle('active', page === currentPage && !out);
    });

    prevBtn.dataset.page = Math.max(1, startPage - blockSize);
    prevBtn.disabled = startPage === 1 || totalPages === 0;
    prevBtn.parentElement.classList.toggle('disabled', prevBtn.disabled);

    nextBtn.dataset.page = endPage + 1;
    nextBtn.disabled = endPage >= totalPages;
    nextBtn.parentElement.classList.toggle('disabled', nextBtn.disabled);
}

// "1–10 / 총 30건"
function updateListFooter(data) {
    document.getElementById('ingredientListFooter').textContent =
        data.total === 0 ? '총 0건' : `${data.startRow}–${data.endRow} / 총 ${data.total}건`;
}