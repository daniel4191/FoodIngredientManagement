(function () {
    var modalElement = document.getElementById('commonDetailModal');
    var title = document.getElementById('commonModalTitle');
    var body = document.getElementById('commonModalBody');
    var modal = bootstrap.Modal.getOrCreateInstance(modalElement);

    function loadDetail(ingredientId) {
        title.textContent = '식재료 상세 정보';
        body.innerHTML = '<div class="text-center text-secondary py-5">불러오는 중...</div>';
        modal.show();

        fetch('/api/ingredient/detail?ingredientId=' + ingredientId)
            .then(function (res) {
                if (!res.ok) throw new Error(res.status);
                return res.json();
            })
            .then(function (d) {
                body.innerHTML = renderDetail(d);
            })
            .catch(function () {
                body.innerHTML = '<div class="text-center text-danger py-5">상세 정보를 불러오지 못했습니다.</div>';
            });
    }

    function show(value) {
        return (value === null || value === undefined || value === '') ? '-' : value;
    }

    // "Y" → 사용, "N" → 미사용
    function usable(flag) {
        if (flag === 'Y') return '사용';
        if (flag === 'N') return '미사용';
        return '-';
    }

// "2026-11-15T10:50:00" → "2026-11-15 10:50"
    function formatDateTime(value) {
        return value ? value.replace('T', ' ').substring(0, 16) : '-';
    }

    function item(label, value) {
        return '<div class="col-3 text-secondary mb-2">' + label + '</div>'
            + '<div class="col-3 mb-2">' + value + '</div>';
    }

    function section(heading, items) {
        return '<section class="bg-light rounded p-3 mb-3">'
            + (heading ? '<h6 class="fw-bold mb-3">' + heading + '</h6>' : '')
            + '<div class="row">' + items + '</div>'
            + '</section>';
    }

    function renderDetail(d) {
        var method = d.managementMethod ?? '관리';

        return ''
            + section('기본 식재료 정보',
                item('식재료명', show(d.ingredientName))
                + item('대분류', show(d.majorCategoryName))
                + item('소분류', show(d.subCategoryName))
                + item('입고 단위', show(d.orderUnit))
                + item('용량 단위', d.capacity + ' ' + show(d.capacityUnit))
                + item('보관유형', show(d.storageType)))
            + section('공급 정보',
                item('공급 단가', d.supplyPrice.toLocaleString() + '원')
                + item('공급 수량', show(d.supplyQuantity)))
            + section('보관 및 소비기한 정보',
                item('관리방식', show(d.managementMethod))
                + item('유통기한', '제조일자 후 + ' + d.expirationPeriod + '일')
                + item('소비기한', method + ' 후 + ' + d.consumptionPeriod + '일')
                + item('여름 소비기한', d.summerConsumptionPeriod == null
                    ? '-'
                    : method + ' 후 + ' + d.summerConsumptionPeriod + '일'))

            + section('',
                item('사용가능여부', usable(d.usableFlag))
                + item('등록/수정 일시', formatDateTime(d.registAt)));
    }

    document.addEventListener('click', function (event) {
        var btn = event.target.closest('.btn-detail');
        if (!btn) return;
        loadDetail(btn.dataset.ingredientId);
    });
})();