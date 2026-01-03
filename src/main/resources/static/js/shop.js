(function () {
    const categorySelector = document.querySelector('select[name=category]');
    const sortBySelect = document.querySelector('select[name=sortBy]');
    const elementsToWatch = [categorySelector, sortBySelect];

    const filterForm = document.getElementById('filter-form');
    const sortByInput = document.querySelector('input[name=sortBy]');

    elementsToWatch.forEach(function (element) {
        element.addEventListener('change', function () {
            sortByInput.value = sortBySelect.value;
            filterForm.submit();
        })
    })

    const querySubmit = document.querySelector("form.search-bar");
    const queryInput = document.querySelector("input[name=q]");
    const queryHiddenInput = document.querySelector("input[type=hidden][name=q]");
    querySubmit.addEventListener("submit", function (event) {
        event.preventDefault();
        queryHiddenInput.value = queryInput.value;
        filterForm.submit();
    });
}())

