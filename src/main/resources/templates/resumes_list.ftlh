<#import "./layout.ftlh" as layout>
<@layout.layout>
    <div class="container py-4">
        <h2 class="fw-bold mb-4">База резюме соискателей (Для работодателей)</h2>
        <div class="mb-4 col-md-4">
            <form action="/resumes/list" method="get" id="sortForm">
                <label for="sortBy" class="form-label fw-bold">Сортировка:</label>
                <select name="sortBy" id="sortBy" class="form-select" onchange="document.getElementById('sortForm').submit()">
                    <option value="updatedTime" ${(sortBy == "updatedTime")?string("selected", "")}>По дате обновления</option>
                    <option value="salaryFrom" ${(sortBy == "salaryFrom")?string("selected", "")}>По возрастанию зарплаты</option>
                </select>
                <input type="hidden" name="size" value="10">
            </form>
        </div>
        <div class="row row-cols-1 g-3">
            <#list resumes as resume>
                <div class="col">
                    <div class="card shadow-sm p-3 border-left-danger" style="border-left: 4px solid #dc3545;">
                        <div class="card-body">
                            <h4 class="card-title fw-bold text-danger">${resume.title}</h4>
                            <p class="text-muted mb-2">Местоположение: ${resume.city!"Не указано"}</p>
                            <p class="card-text">${resume.description}</p>
                            <h5 class="fw-bold text-secondary">Ожидаемый доход: от ${resume.salaryFrom!0} до ${resume.salaryTo!0} сом</h5>
                        </div>
                        <div class="card-footer bg-white border-0">
                            <a href="/resumes/${resume.id}" class="btn btn-outline-danger btn-sm px-4">Открыть контакты</a>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="alert alert-info text-center">В базе пока нет опубликованных резюме.</div>
            </#list>
        </div>
        <#if (totalPages > 1)>
            <nav aria-label="Resume navigation" class="mt-4">
                <ul class="pagination justify-content-center">
                    <li class="page-item ${(currentPage == 0)?string('disabled', '')}">
                        <a class="page-link" href="/resumes/list?page=${currentPage - 1}" aria-label="Previous">
                            <span aria-hidden="true">&laquo; Назад</span>
                        </a>
                    </li>
                    <#list 0..(totalPages - 1) as i>
                        <li class="page-item ${(i == currentPage)?string('active', '')}">
                            <a class="page-link" href="/resumes/list?page=${i}">${i + 1}</a>
                        </li>
                    </#list>
                    <li class="page-item ${(currentPage == totalPages - 1)?string('disabled', '')}">
                        <a class="page-link" href="/resumes/list?page=${currentPage + 1}" aria-label="Next">
                            <span aria-hidden="true">Вперед &raquo;</span>
                        </a>
                    </li>
                </ul>
            </nav>
        </#if>
    </div>
</@layout.layout>