<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
<div class="container py-4">
    <h2 class="fw-bold text-primary mb-4">
        <@spring.message "resumes.list.title"/>
    </h2>
    <div class="card shadow-sm border-1 bg-light p-3 mb-4">
        <form action="/resumes/list" method="get" id="filter-form" class="m-0">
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
                        <@spring.message "resumes.list.sort.label"/>
                    </label>
                    <select name="sortOrder" id="sortOrder" class="form-select form-select-sm" style="cursor: pointer;">
                        <option value="updatedTime_desc" ${((sortOrder!'') == 'updatedTime_desc')?then('selected', '')}>
                            <@spring.message "resumes.list.sort.newest"/>
                        </option>
                        <option value="updatedTime_asc" ${((sortOrder!'') == 'updatedTime_asc')?then('selected', '')}>
                            <@spring.message "resumes.list.sort.oldest"/>
                        </option>
                        <option value="salaryFrom_asc" ${((sortOrder!'') == 'salaryFrom_asc')?then('selected', '')}>
                            <@spring.message "resumes.list.sort.salary_asc"/>
                        </option>
                        <option value="salaryFrom_desc" ${((sortOrder!'') == 'salaryFrom_desc')?then('selected', '')}>
                            <@spring.message "resumes.list.sort.salary_desc"/>
                        </option>
                    </select>
                </div>
            </div>
            <input type="hidden" name="size" value="10">
        </form>
    </div>
    <div id="resumes-container" class="row row-cols-1 g-3">
        <#list resumes as resume>
            <div class="col resume-card" data-category-id="${(resume.categoryId?string)!''}">
                <div class="card shadow-sm p-3">
                    <div class="card-body">
                        <h4 class="card-title fw-bold text-primary resume-title">${resume.title}</h4>
                        <p class="text-muted mb-2">
                            <@spring.message "resumes.list.city"/> ${resume.city!"—"}
                        </p>
                        <p class="card-text">${resume.description!"—"}</p>
                        <h5 class="fw-bold text-success">
                            <@spring.message "resumes.list.salary"/> ${resume.salaryFrom!0}
                            <@spring.message "resumes.list.salary.to"/> ${resume.salaryTo!0}
                            <@spring.message "resumes.list.currency"/>
                        </h5>
                        <p class="text-muted small mt-2 mb-0">
                            <@spring.message "resumes.list.updated"/> ${resume.updatedTimeFormatted!"—"}
                        </p>
                    </div>
                </div>
            </div>
        <#else>
            <div class="col-12">
                <div class="alert alert-info text-center">
                    <@spring.message "resumes.list.empty"/>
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
                       href="/resumes/list?page=${currentPage - 1}&sortOrder=${sortOrder!''}&search=${search!''}&categoryId=${selectedCategoryId!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}"
                       aria-label="Previous">
                        <span aria-hidden="true"><@spring.message "resumes.list.pagination.prev"/></span>
                    </a>
                </li>
                <#list 0..(totalPages - 1) as i>
                    <li class="page-item ${(i == currentPage)?string('active', '')}">
                        <a class="page-link"
                           href="/resumes/list?page=${i}&sortOrder=${sortOrder!''}&search=${search!''}&categoryId=${selectedCategoryId!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}">
                            ${i + 1}
                        </a>
                    </li>
                </#list>
                <li class="page-item ${(currentPage == totalPages - 1)?string('disabled', '')}">
                    <a class="page-link"
                       href="/resumes/list?page=${currentPage + 1}&sortOrder=${sortOrder!''}&search=${search!''}&categoryId=${selectedCategoryId!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}"
                       aria-label="Next">
                        <span aria-hidden="true"><@spring.message "resumes.list.pagination.next"/></span>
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