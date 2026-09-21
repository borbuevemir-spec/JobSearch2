<#import "./layout.ftlh" as layout>
<@layout.layout>
    <div class="container py-4">
        <h2 class="fw-bold mb-4">Доступные вакансии на JobSearch</h2>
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
    </div>
</@layout.layout>