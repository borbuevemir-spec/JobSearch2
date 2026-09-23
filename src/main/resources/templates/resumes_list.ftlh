<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4">
        <h2 class="fw-bold mb-4">База резюме соискателей</h2>
        <div class="card shadow-sm border-0 bg-light p-3 mb-4 col-md-5">
            <form action="/resumes/list" method="get" id="sortForm">
                <label for="sortOrder" class="form-label fw-bold small text-secondary">Сортировка резюме:</label>
                <select name="sortOrder" id="sortOrder" class="form-select form-select-sm" onchange="document.getElementById('sortForm').submit()">
                    <option value="updatedTime_desc" ${((sortBy!'') == 'updatedTime' && (direction!'') == 'desc')?then('selected', '')}>Сначала новые</option>
                    <option value="updatedTime_asc" ${((sortBy!'') == 'updatedTime' && (direction!'') == 'asc')?then('selected', '')}>Сначала старые</option>
                    <option value="salaryFrom_asc" ${((sortBy!'') == 'salaryFrom' && (direction!'') == 'asc')?then('selected', '')}>Зарплата: по возрастанию</option>
                    <option value="salaryFrom_desc" ${((sortBy!'') == 'salaryFrom' && (direction!'') == 'desc')?then('selected', '')}>Зарплата: по убыванию</option>
                </select>
                <input type="hidden" name="size" value="10">
            </form>
        </div>
        <div class="row row-cols-1 g-3">
            <#list resumes as resume>
                <div class="col">
                    <div class="card shadow-sm p-3">
                        <div class="card-body">
                            <h4 class="card-title fw-bold text-primary">${resume.title}</h4>
                            <p class="text-muted mb-2">Город: ${resume.city!"Не указан"}</p>
                            <p class="card-text">${resume.description}</p>
                            <h5 class="fw-bold text-success">Желаемая зарплата: от ${resume.salaryFrom!0} до ${resume.salaryTo!0} сом</h5>
                            <p class="text-muted small mt-2 mb-0">Обновлено: ${resume.updatedTimeFormatted!"—"}</p>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="col-12">
                    <div class="alert alert-info text-center">Активных резюме в базе пока нет.</div>
                </div>
            </#list>
        </div>
        <#if (totalPages > 1)>
            <nav aria-label="Page navigation" class="mt-4">
                <ul class="pagination justify-content-center">
                    <li class="page-item ${(currentPage == 0)?string('disabled', '')}">
                        <a class="page-link" href="/resumes/list?page=${currentPage - 1}&sortOrder=${sortOrder!''}" aria-label="Previous">
                            <span aria-hidden="true">&laquo; Назад</span>
                        </a>
                    </li>
                    <#list 0..(totalPages - 1) as i>
                        <li class="page-item ${(i == currentPage)?string('active', '')}">
                            <a class="page-link" href="/resumes/list?page=${i}&sortOrder=${sortOrder!''}">${i + 1}</a>
                        </li>
                    </#list>
                    <li class="page-item ${(currentPage == totalPages - 1)?string('disabled', '')}">
                        <a class="page-link" href="/resumes/list?page=${currentPage + 1}&sortOrder=${sortOrder!''}" aria-label="Next">
                            <span aria-hidden="true">Вперед &raquo;</span>
                        </a>
                    </li>
                </ul>
            </nav>
        </#if>
    </div>
</@layout.layout>