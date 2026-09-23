<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4">
        <div class="row bg-white p-4 rounded shadow-sm border mb-5 align-items-center">
            <div class="col-md-8 d-flex align-items-center">
                <div class="me-4">
                    <img src="${company.avatarUrl!'https://dicebear.com' + company.name}"
                         alt="Логотип компании"
                         class="rounded-circle shadow-sm"
                         style="width: 100px; height: 100px; object-fit: cover;">
                </div>
                <div>
                    <h2 class="fw-bold mb-2">${company.name}</h2>
                    <p class="text-muted mb-1">✉️ Электронная почта: <strong>${company.email}</strong></p>
                    <p class="text-muted mb-0">📞 Телефон: <strong>${company.phone!"—"}</strong></p>
                </div>
            </div>
            <div class="col-md-4 text-md-end mt-3 mt-md-0">
                <a href="/companies/list" class="btn btn-outline-secondary btn-sm px-3">Назад к списку компаний</a>
            </div>
        </div>
        <h3 class="fw-bold mb-4">Активные вакансии компании (${vacancies?size}):</h3>
        <div class="row row-cols-1 g-3">
            <#list vacancies as vacancy>
                <div class="col">
                    <div class="card shadow-sm p-3 border-2">
                        <div class="card-body">
                            <h4 class="card-title fw-bold text-primary">${vacancy.title}</h4>
                            <p class="text-muted mb-2">Город: ${vacancy.city!"Не указан"}</p>
                            <p class="card-text text-truncate" style="max-width: 100%;">${vacancy.description}</p>
                            <h5 class="fw-bold text-success mb-3">Зарплата: от ${vacancy.salaryFrom!0} до ${vacancy.salaryTo!0} сом</h5>
                            <a href="/vacancies/${vacancy.id}" class="btn btn-primary btn-sm px-4">Посмотреть подробнее</a>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="col-12">
                    <div class="alert alert-info text-center py-4">
                        У этой компании пока нет активных вакансий.
                    </div>
                </div>
            </#list>
        </div>
    </div>
</@layout.layout>