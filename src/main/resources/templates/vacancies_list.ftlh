<#import "./layout.ftlh" as layout>
<@layout.layout>
    <div class="container py-4">
        <h2 class="fw-bold mb-4">Доступные вакансии на JobSearch</h2>
        <div class="mb-4 col-md-4">
            <form action="/vacancies/list" method="get" id="sortForm">
                <label for="sortBy" class="form-label fw-bold">Сортировка:</label>
                <select name="sortBy" id="sortBy" class="form-select" onchange="document.getElementById('sortForm').submit()">
                    <option value="updatedTime" ${(sortBy == "updatedTime")?string("selected", "")}>По дате обновления</option>
                    <option value="responses" ${(sortBy == "responses")?string("selected", "")}>По количеству откликов</option>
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
                            <p class="text-muted mb-2">Город: ${vacancy.city!"Не указан"}</p>
                            <p class="card-text">${vacancy.description}</p>
                            <h5 class="fw-bold text-success">Зарплата: от ${vacancy.salaryFrom!0} до ${vacancy.salaryTo!0} сом</h5>
                        </div>
                        <div class="card-footer bg-white border-0">
                            <a href="/vacancies/${vacancy.id}" class="btn btn-primary btn-sm px-4">Посмотреть подробнее</a>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="alert alert-info text-center">Активных вакансий пока нет.</div>
            </#list>
        </div>
        <#if (totalPages > 1)>
            <nav aria-label="Page navigation" class="mt-4">
                <ul class="pagination justify-content-center">
                    <li class="page-item ${(currentPage == 0)?string('disabled', '')}">
                        <a class="page-link" href="/vacancies/list?page=${currentPage - 1}&sortBy=${sortBy!''}" aria-label="Previous">
                            <span aria-hidden="true">&laquo; Назад</span>
                        </a>
                    </li>
                    <#list 0..(totalPages - 1) as i>
                        <li class="page-item ${(i == currentPage)?string('active', '')}">
                            <a class="page-link" href="/vacancies/list?page=${i}&sortBy=${sortBy!''}">${i + 1}</a>
                        </li>
                    </#list>
                    <li class="page-item ${(currentPage == totalPages - 1)?string('disabled', '')}">
                        <a class="page-link" href="/vacancies/list?page=${currentPage + 1}&sortBy=${sortBy!''}" aria-label="Next">
                            <span aria-hidden="true">Вперед &raquo;</span>
                        </a>
                    </li>
                </ul>
            </nav>
        </#if>
    </div>
</@layout.layout>