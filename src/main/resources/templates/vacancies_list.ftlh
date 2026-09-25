<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
<div class="container py-4">
    <h2 class="fw-bold text-primary mb-4">
        <@spring.message "vacancies.list.title"/>
    </h2>
    <div class="card shadow-sm border-1 bg-light p-3 mb-4">
        <form action="/vacancies/list" method="get" id="filter-form" class="m-0">
            <div class="row g-3 align-items-end">
                <div class="col-md-5">
                    <label for="searchTitle" class="form-label fw-bold small text-secondary mb-1">
                        <@spring.message "vacancies.list.filter.search"/>
                    </label>
                    <input type="text" name="title" id="searchTitle" class="form-control form-control-sm"
                           placeholder="${springMacroRequestContext.getMessage('vacancies.list.filter.placeholder')}">
                </div>
                <div class="col-md-4">
                    <label for="filterCategory" class="form-label fw-bold small text-secondary mb-1">
                        <@spring.message "vacancies.list.filter.category"/>
                    </label>
                    <select name="categoryId" id="filterCategory" class="form-select form-select-sm" style="cursor: pointer;">
                        <option value="">
                            <@spring.message "vacancies.list.filter.category.all"/>
                        </option>
                        <#if categories??>
                            <#list categories as cat>
                                <#if cat.parent??>
                                    <option value="${cat.id}">${cat.name}</option>
                                </#if>
                            </#list>
                        <#else>
                            <option value="2">Java development</option>
                            <option value="3">Project management</option>
                        </#if>
                    </select>
                </div>
                <div class="col-md-3">
                    <label for="sortOrder" class="form-label fw-bold small text-secondary mb-1">
                        <@spring.message "vacancies.list.sort.label"/>
                    </label>
                    <select name="sortOrder" id="sortOrder" class="form-select form-select-sm" style="cursor: pointer;">
                        <option value="updatedTime_desc" ${((sortBy!'') == 'updatedTime' && (direction!'') == 'desc')?then('selected', '')}>
                            <@spring.message "vacancies.list.sort.newest"/>
                        </option>
                        <option value="updatedTime_asc" ${((sortBy!'') == 'updatedTime' && (direction!'') == 'asc')?then('selected', '')}>
                            <@spring.message "vacancies.list.sort.oldest"/>
                        </option>
                        <option value="salaryFrom_asc" ${((sortBy!'') == 'salaryFrom' && (direction!'') == 'asc')?then('selected', '')}>
                            <@spring.message "vacancies.list.sort.salary_asc"/>
                        </option>
                        <option value="salaryFrom_desc" ${((sortBy!'') == 'salaryFrom' && (direction!'') == 'desc')?then('selected', '')}>
                            <@spring.message "vacancies.list.sort.salary_desc"/>
                        </option>
                        <#if vacancies??>
                            <option value="responses_desc" ${((sortBy!'') == 'responses')?then('selected', '')}>
                                <@spring.message "vacancies.list.sort.responses"/>
                            </option>
                        </#if>
                    </select>
                </div>

            </div>
            <input type="hidden" name="size" value="10">
        </form>
    </div>
    <div id="vacancies-container" class="row row-cols-1 g-3">
        <#list vacancies as vacancy>
            <div class="col vacancy-card" data-category-id="${(vacancy.categoryId?string)!''}">
                <div class="card shadow-sm p-3">
                    <div class="card-body">
                        <h4 class="card-title fw-bold text-primary vacancy-title">${vacancy.title}</h4>
                        <p class="text-muted mb-2">
                            <@spring.message "vacancies.list.city"/> ${vacancy.city!"—"}
                        </p>
                        <p class="card-text">${vacancy.description}</p>
                        <h5 class="fw-bold text-success">
                            <@spring.message "vacancies.list.salary"/> ${vacancy.salaryFrom!0}
                            <@spring.message "vacancies.list.salary.to"/> ${vacancy.salaryTo!0}
                            <@spring.message "vacancies.list.currency"/>
                        </h5>
                    </div>
                    <div class="card-footer bg-white border-0">
                        <a href="/vacancies/${vacancy.id}" class="btn btn-primary btn-sm px-4">
                            <@spring.message "vacancies.list.btn.view"/>
                        </a>
                    </div>
                </div>
            </div>
        <#else>
            <div class="col-12">
                <div class="alert alert-info text-center">
                    <@spring.message "vacancies.list.empty"/>
                </div>
            </div>
        </#list>
    </div>
</div>
    <#if (totalPages > 1)>
        <nav aria-label="Page navigation" class="mt-4">
            <ul class="pagination justify-content-center">
                <li class="page-item ${(currentPage == 0)?string('disabled', '')}">
                    <a class="page-link"
                       href="/vacancies/list?page=${currentPage - 1}&sortOrder=${sortOrder!''}&title=${title!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}"
                       aria-label="Previous">
                        <span aria-hidden="true"><@spring.message "vacancies.list.pagination.prev"/></span>
                    </a>
                </li>
                <#list 0..(totalPages - 1) as i>
                    <li class="page-item ${(i == currentPage)?string('active', '')}">
                        <a class="page-link"
                           href="/vacancies/list?page=${i}&sortOrder=${sortOrder!''}&title=${title!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}">
                            ${i + 1}
                        </a>
                    </li>
                </#list>
                <li class="page-item ${(currentPage == totalPages - 1)?string('disabled', '')}">
                    <a class="page-link"
                       href="/vacancies/list?page=${currentPage + 1}&sortOrder=${sortOrder!''}&title=${title!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}"
                       aria-label="Next">
                        <span aria-hidden="true"><@spring.message "vacancies.list.pagination.next"/></span>
                    </a>
                </li>
            </ul>
        </nav>
    </#if>

    <script>
        document.addEventListener("DOMContentLoaded", function () {
            const filterForm = document.getElementById('filter-form');
            const searchTitle = document.getElementById('searchTitle');
            const filterCategory = document.getElementById('filterCategory');
            const sortOrderSelect = document.getElementById('sortOrder');
            const vacancyCards = document.querySelectorAll('.vacancy-card');
            const currentUserEmail = "${(user.email)!''}";
            const storageKey = currentUserEmail ? 'vacancy_search_filters_' + currentUserEmail : null;

            function saveFilters(filters) {

                if (storageKey) {
                    localStorage.setItem(storageKey, JSON.stringify(filters));
                }
            }

            function restoreFilters() {
                if (storageKey) {
                    const savedFilters = localStorage.getItem(storageKey);
                    return savedFilters ? JSON.parse(savedFilters) : null;
                }
                return null;
            }

            function applyFilters() {
                const query = searchTitle.value.toLowerCase().trim();
                const selectedCategory = filterCategory.value;

                vacancyCards.forEach(card => {
                    const titleText = card.querySelector('.vacancy-title').textContent.toLowerCase();
                    const cardCategoryId = card.getAttribute('data-category-id');

                    const matchesTitle = titleText.includes(query);
                    const matchesCategory = !selectedCategory || cardCategoryId === selectedCategory;

                    if (matchesTitle && matchesCategory) {
                        card.style.display = '';
                    } else {
                        card.style.display = 'none';
                    }
                });

                const formData = new FormData(filterForm);
                const filters = Object.fromEntries(formData);
                saveFilters(filters);
            }

            filterForm.addEventListener('submit', function (e) {
                e.preventDefault();
            });

            searchTitle.addEventListener('input', applyFilters);
            filterCategory.addEventListener('change', applyFilters);

            sortOrderSelect.addEventListener('change', function () {
                const formData = new FormData(filterForm);
                const filters = Object.fromEntries(formData);
                saveFilters(filters);
                filterForm.submit();
            });

            if (storageKey) {
                const savedFilters = restoreFilters();
                if (savedFilters) {
                    if (savedFilters.title) {
                        searchTitle.value = savedFilters.title;
                    }
                    if (savedFilters.categoryId) {
                        filterCategory.value = savedFilters.categoryId;
                    }
                    if (savedFilters.sortOrder) {
                        sortOrderSelect.value = savedFilters.sortOrder;
                    }

                    if (savedFilters.title || savedFilters.categoryId) {
                        applyFilters();
                    }
                }
            }
        });
    </script>
</@layout.layout>