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
                    <input type="text" name="search" id="searchTitle" class="form-control form-control-sm"
                           value="${search!''}"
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
                                    <option value="${cat.id}" ${(cat.id == selectedCategoryId!0)?string('selected', '')}>${cat.name}</option>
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
                        <option value="updatedTime_desc" ${((sortOrder!'') == 'updatedTime_desc')?then('selected', '')}>
                            <@spring.message "vacancies.list.sort.newest"/>
                        </option>
                        <option value="updatedTime_asc" ${((sortOrder!'') == 'updatedTime_asc')?then('selected', '')}>
                            <@spring.message "vacancies.list.sort.oldest"/>
                        </option>
                        <option value="salaryFrom_asc" ${((sortOrder!'') == 'salaryFrom_asc')?then('selected', '')}>
                            <@spring.message "vacancies.list.sort.salary_asc"/>
                        </option>
                        <option value="salaryFrom_desc" ${((sortOrder!'') == 'salaryFrom_desc')?then('selected', '')}>
                            <@spring.message "vacancies.list.sort.salary_desc"/>
                        </option>
                        <#if vacancies??>
                            <option value="responses_desc" ${((sortOrder!'') == 'responses_desc')?then('selected', '')}>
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
            <div class="card w-100 shadow-sm border-1 mb-4 position-relative">
                <div class="card-body d-flex flex-column gap-2">
                    <h4 class="fw-bold text-primary mb-1">
                        <a href="/vacancies/${vacancy.id}" class="text-decoration-none">${vacancy.title}</a>
                    </h4>
                    <p class="text-muted mb-1 small">
                        <@spring.message "vacancy.details.city"/> <strong>${vacancy.city!"—"}</strong>
                    </p>
                    <div class="text-secondary mb-3 text-truncate" style="max-width: 90%;">
                        ${vacancy.description!"—"}
                    </div>
                    <h5 class="fw-bold text-success mb-4">
                        <@spring.messageArgs "vacancy.details.salary.value", [vacancy.salaryFrom!0, vacancy.salaryTo!0] />
                    </h5>
                    <div class="d-flex flex-column flex-sm-row justify-content-between align-items-start align-items-sm-center gap-3">
                        <div class="d-flex gap-2">
                            <a href="/vacancies/${vacancy.id}" class="btn btn-primary btn-sm px-4 fw-semibold shadow-sm">
                                <@spring.message "vacancies.list.btn.more"/>
                            </a>
                            <a href="/companies/${vacancy.authorId!1}" class="btn btn-outline-secondary btn-sm px-4 fw-semibold shadow-sm">
                                <@spring.message "vacancy.list.company.link"/>
                            </a>
                        </div>
                        <small class="text-muted mt-auto" style="font-size: 0.85rem;">
                            ${(vacancy.updatedTimeFormatted)!"—"}
                        </small>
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
                       href="/vacancies/list?page=${currentPage - 1}&sortOrder=${sortOrder!''}&search=${search!''}&categoryId=${selectedCategoryId!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}"
                       aria-label="Previous">
                        <span aria-hidden="true"><@spring.message "vacancies.list.pagination.prev"/></span>
                    </a>
                </li>
                <#list 0..(totalPages - 1) as i>
                    <li class="page-item ${(i == currentPage)?string('active', '')}">
                        <a class="page-link"
                           href="/vacancies/list?page=${i}&sortOrder=${sortOrder!''}&search=${search!''}&categoryId=${selectedCategoryId!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}">
                            ${i + 1}
                        </a>
                    </li>
                </#list>
                <li class="page-item ${(currentPage == totalPages - 1)?string('disabled', '')}">
                    <a class="page-link"
                       href="/vacancies/list?page=${currentPage + 1}&sortOrder=${sortOrder!''}&search=${search!''}&categoryId=${selectedCategoryId!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}"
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

            let searchTimeout;

            filterForm.addEventListener('submit', function (e) {
            });

            searchTitle.addEventListener('input', function () {
                clearTimeout(searchTimeout);
                searchTimeout = setTimeout(() => {
                    filterForm.submit();
                }, 600);
            });

            filterCategory.addEventListener('change', function () {
                filterForm.submit();
            });

            sortOrderSelect.addEventListener('change', function () {
                filterForm.submit();
            });

            if (searchTitle && searchTitle.value.length > 0) {
                searchTitle.focus();
                searchTitle.setSelectionRange(searchTitle.value.length, searchTitle.value.length);
            }
        });
    </script>
</@layout.layout>