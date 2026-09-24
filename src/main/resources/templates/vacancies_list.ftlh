<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4">
        <h2 class="fw-bold mb-4">
            <@spring.message "vacancies.list.title"/>
        </h2>
        <div class="card shadow-sm border-0 bg-light p-3 mb-4 col-md-5">
            <form action="" method="get" id="sortForm">
                <label for="sortOrder" class="form-label fw-bold small text-secondary">
                    <@spring.message "vacancies.list.sort.label"/>
                </label>
                <select name="sortOrder" id="sortOrder" class="form-select form-select-sm" onchange="document.getElementById('sortForm').submit()">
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
                <input type="hidden" name="size" value="10">
            </form>
        </div>
        <div class="row row-cols-1 g-3">
            <#list vacancies as vacancy>
                <div class="col">
                    <div class="card shadow-sm p-3">
                        <div class="card-body">
                            <h4 class="card-title fw-bold text-primary">${vacancy.title}</h4>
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
                       href="/vacancies/list?page=${currentPage - 1}&sortOrder=${sortOrder!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}"
                       aria-label="Previous">
                        <span aria-hidden="true"><@spring.message "vacancies.list.pagination.prev"/></span>
                    </a>
                </li>
                <#list 0..(totalPages - 1) as i>
                    <li class="page-item ${(i == currentPage)?string('active', '')}">
                        <a class="page-link"
                           href="/vacancies/list?page=${i}&sortOrder=${sortOrder!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}">
                            ${i + 1}
                        </a>
                    </li>
                </#list>
                <li class="page-item ${(currentPage == totalPages - 1)?string('disabled', '')}">
                    <a class="page-link"
                       href="/vacancies/list?page=${currentPage + 1}&sortOrder=${sortOrder!''}&lang=${springMacroRequestContext.getLocale().getLanguage()}"
                       aria-label="Next">
                        <span aria-hidden="true"><@spring.message "vacancies.list.pagination.next"/></span>
                    </a>
                </li>
            </ul>
        </nav>
    </#if>
</@layout.layout>