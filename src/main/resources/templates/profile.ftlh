<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="row bg-light p-4 rounded shadow-sm mb-5 align-items-center">
        <div class="col-md-6 d-flex align-items-center mb-3 mb-md-0">
            <div class="me-4">
                <#if user.accountType == "EMPLOYER">
                    <img src="${user.avatarUrl!'https://dicebear.com' + user.name}"
                         alt="Логотип компании"
                         class="rounded-circle shadow"
                         style="width: 120px; height: 120px; object-fit: cover;">
                <#else>
                    <img src="${user.avatarUrl!'https://dicebear.com' + user.email}"
                         alt="Фото профиля"
                         class="rounded-circle shadow"
                         style="width: 120px; height: 120px; object-fit: cover;">
                </#if>
            </div>
            <div>
                <span class="badge ${(user.accountType == 'EMPLOYER')?then('bg-primary', 'bg-secondary')} mb-1">
                    ${(user.accountType == 'EMPLOYER')?then('Работодатель', 'Соискатель')}
                </span>
                <#if user.accountType == "EMPLOYER">
                    <h2 class="fw-bold m-0">${user.name!"Company name"}</h2>
                <#else>
                    <h2 class="fw-bold m-0">${user.name} ${user.surname}</h2>
                    <p class="text-muted my-2">Возраст: <span class="badge bg-secondary">${user.age!"—"}</span></p>
                </#if>
                <a href="/profile/edit" class="btn btn-outline-success btn-sm px-3 shadow-sm mt-2">Редактировать</a>
            </div>
        </div>
        <div class="col-md-6 d-flex justify-content-md-end gap-3">
            <#if user.accountType == "EMPLOYER">
                <a href="/vacancies/create" class="btn btn-outline-primary d-flex flex-column align-items-center justify-content-center p-3 border-dashed" style="width: 130px; height: 130px; border-style: dashed; border-width: 2px;">
                    <span style="font-size: 1.8rem;">+</span>
                    <span class="small fw-semibold text-center mt-1">Создать вакансию</span>
                </a>
            <#else>
                <a href="/resumes/create" class="btn btn-outline-danger d-flex flex-column align-items-center justify-content-center p-3 border-dashed" style="width: 130px; height: 130px; border-style: dashed; border-width: 2px;">
                    <span style="font-size: 1.8rem;">+</span>
                    <span class="small fw-semibold text-center mt-1">Создать резюме</span>
                </a>
            </#if>
            <a href="/api/responses/user/${user.id}" class="btn btn-outline-dark d-flex flex-column align-items-center justify-content-center p-3 position-relative shadow-sm" style="width: 130px; height: 130px;">
                <span style="font-size: 1.8rem;">✉️</span>
                <span class="small fw-semibold mt-1">Отклики</span>
                <span class="position-absolute top-0 start-100 translate-middle badge rounded-circle bg-danger px-2 py-1 shadow" style="font-size: 0.85rem;">
                    5
                </span>
            </a>
        </div>
    </div>
    <#if user.accountType == "EMPLOYER">
        <h3 class="fw-bold mb-4">Созданные вакансии:</h3>
        <div class="row row-cols-1 row-cols-md-3 g-4">
            <#list vacancies as vacancy>
                <div class="col">
                    <div class="card h-100 shadow-sm border-2">
                        <div class="card-body">
                            <h5 class="card-title fw-bold text-truncate">${vacancy.title}</h5>
                            <p class="card-text text-muted mt-3 mb-1 small">Дата обновления:</p>
                            <p class="fw-semibold text-secondary small">
                                ${vacancy.updatedTimeFormatted!"—"}
                            </p>
                        </div>
                        <div class="card-footer bg-white border-0 d-flex gap-2 pb-3">
                            <form action="/vacancies/${vacancy.id}/refresh" method="POST" class="w-50">
                                <#if _csrf??>
                                    <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                                </#if>
                                <button type="submit" class="btn btn-primary btn-sm w-100 shadow-sm">Обновить</button>
                            </form>
                            <a href="/vacancies/${vacancy.id}/edit" class="btn btn-outline-success btn-sm w-50 shadow-sm">Редактировать</a>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="col-12">
                    <div class="alert alert-info text-center py-4" role="alert">
                        У вас пока нет созданных вакансий. Нажмите кнопку «Создать вакансию», чтобы добавить первую!
                    </div>
                </div>
            </#list>
        </div>
        <#if (totalVacancyPages > 1)>
            <nav aria-label="Vacancy page navigation" class="mt-4">
                <ul class="pagination justify-content-center">
                    <li class="page-item ${(currentVacancyPage == 0)?string('disabled', '')}">
                        <a class="page-link" href="/profile?vacancyPage=${currentVacancyPage - 1}">&laquo; Назад</a>
                    </li>
                    <#list 0..(totalVacancyPages - 1) as i>
                        <li class="page-item ${(i == currentVacancyPage)?string('active', '')}">
                            <a class="page-link" href="/profile?vacancyPage=${i}">${i + 1}</a>
                        </li>
                    </#list>
                    <li class="page-item ${(currentVacancyPage == totalVacancyPages - 1)?string('disabled', '')}">
                        <a class="page-link" href="/profile?vacancyPage=${currentVacancyPage + 1}">Вперед &raquo;</a>
                    </li>
                </ul>
            </nav>
        </#if>
    <#else>
        <h3 class="fw-bold mb-4">Мои резюме:</h3>
        <div class="row row-cols-1 row-cols-md-3 g-4">
            <#list resumes as resume>
                <div class="col">
                    <div class="card h-100 shadow-sm border-2">
                        <div class="card-body">
                            <h5 class="card-title fw-bold text-truncate">${resume.title}</h5>
                            <p class="card-text text-muted mt-3 mb-1 small">Дата обновления:</p>
                            <p class="fw-semibold text-secondary small">
                                ${resume.updatedTimeFormatted!"—"}
                            </p>
                        </div>
                        <div class="card-footer bg-white border-0 d-flex gap-2 pb-3">
                            <form action="/resumes/${resume.id}/refresh" method="POST" class="w-50">
                                <#if _csrf??>
                                    <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                                </#if>
                                <button type="submit" class="btn btn-primary btn-sm w-100 shadow-sm">Обновить</button>
                            </form>
                            <a href="/resumes/${resume.id}/edit" class="btn btn-outline-success btn-sm w-50 shadow-sm">Редактировать</a>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="col-12">
                    <div class="alert alert-info text-center py-4" role="alert">
                        У вас пока нет созданных резюме. Нажмите кнопку «Создать резюме», чтобы добавить первое!
                    </div>
                </div>
            </#list>
        </div>
    </#if>
</@layout.layout>