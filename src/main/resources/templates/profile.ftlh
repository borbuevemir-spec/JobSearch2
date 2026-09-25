<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="row bg-light p-4 rounded shadow-sm mb-5 align-items-center">
        <div class="col-md-6 d-flex align-items-center mb-3 mb-md-0">
            <div class="me-4">
                <#if user.accountType == "EMPLOYER">
                    <img src="${user.avatarUrl!'https://api.dicebear.com/10.x/lorelei/svg?seed=' + user.name}"
                         alt="<@spring.message 'profile.avatar.company.alt'/>"
                         class="rounded-circle shadow"
                         style="width: 120px; height: 120px; object-fit: cover;">
                <#else>
                    <img src="${user.avatarUrl!'https://api.dicebear.com/10.x/lorelei/svg?seed=' + user.email}"
                         alt="<@spring.message 'profile.avatar.user.alt'/>"
                         class="rounded-circle shadow"
                         style="width: 120px; height: 120px; object-fit: cover;">
                </#if>
            </div>
            <div>
                <span class="badge ${(user.accountType == 'EMPLOYER')?then('bg-primary', 'bg-secondary')} mb-1">
                    <#if user.accountType == "EMPLOYER"><@spring.message "profile.role.employer"/><#else><@spring.message "profile.role.applicant"/></#if>
                </span>
                <#if user.accountType == "EMPLOYER">
                    <h2 class="fw-bold m-0">${user.name!(springMacroRequestContext.getMessage('profile.info.company_name.none'))}</h2>
                <#else>
                    <h2 class="fw-bold m-0">${user.name} ${user.surname}</h2>
                    <p class="text-muted my-2"><@spring.message "profile.info.age"/> <span class="badge bg-secondary">${user.age!"—"}</span></p>
                </#if>
                <a href="/profile/edit" class="btn btn-outline-success btn-sm px-3 shadow-sm mt-2"><@spring.message "profile.btn.edit"/></a>
            </div>
        </div>
        <div class="col-md-6 d-flex justify-content-md-end gap-3">
            <#if user.accountType == "EMPLOYER">
                <a href="/vacancies/create" class="btn btn-outline-primary d-flex flex-column align-items-center justify-content-center p-3 border-dashed" style="width: 130px; height: 130px; border-style: dashed; border-width: 2px;">
                    <span style="font-size: 1.8rem;">+</span>
                    <span class="small fw-semibold text-center mt-1"><@spring.message "profile.btn.create_vacancy"/></span>
                </a>
            <#else>
                <a href="/resumes/create" class="btn btn-outline-danger d-flex flex-column align-items-center justify-content-center p-3 border-dashed" style="width: 130px; height: 130px; border-style: dashed; border-width: 2px;">
                    <span style="font-size: 1.8rem;">+</span>
                    <span class="small fw-semibold text-center mt-1"><@spring.message "profile.btn.create_resume"/></span>
                </a>
            </#if>
            <#if user.accountType == "EMPLOYER">
                <a href="/responses/company" class="btn btn-outline-dark d-flex flex-column align-items-center justify-content-center p-3 position-relative shadow-sm" style="width: 130px; height: 130px;">
                    <span style="font-size: 1.8rem;">✉️</span>
                    <span class="small fw-semibold mt-1"><@spring.message "profile.btn.responses"/></span>
                </a>
            <#else>
                <a href="/responses/applicant" class="btn btn-outline-dark d-flex flex-column align-items-center justify-content-center p-3 position-relative shadow-sm" style="width: 130px; height: 130px;">
                    <span style="font-size: 1.8rem;">✉️</span>
                    <span class="small fw-semibold mt-1"><@spring.message "profile.btn.responses"/></span>
                </a>
            </#if>
        </div>
    </div>

    <#if user.accountType == "EMPLOYER">
        <h3 class="fw-bold mb-4"><@spring.message "profile.vacancies.title"/></h3>
        <div class="row row-cols-1 row-cols-md-3 g-4">
            <#list vacancies as vacancy>
                <div class="col">
                    <div class="card h-100 shadow-sm border-2 ${(vacancy.isActive)?string('', 'border-secondary opacity-75')}">
                        <div class="card-body">
                            <div class="d-flex justify-content-between align-items-start mb-2">
                                <h5 class="card-title fw-bold text-truncate m-0" style="max-width: 70%;">${vacancy.title}</h5>
                                <#if vacancy.isActive>
                                    <span class="badge bg-success small"><@spring.message "profile.badge.active"/></span>
                                <#else>
                                    <span class="badge bg-secondary small"><@spring.message "profile.badge.archive"/></span>
                                </#if>
                            </div>
                            <p class="card-text text-muted mt-3 mb-1 small"><@spring.message "profile.card.updated"/></p>
                            <p class="fw-semibold text-secondary small">
                                ${vacancy.updatedTimeFormatted!"—"}
                            </p>
                        </div>
                        <div class="card-footer bg-white border-0 d-flex flex-column gap-2 pb-3">
                            <form action="/vacancies/${vacancy.id}/refresh" method="POST" class="w-100 m-0">
                                <#if _csrf??><input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" /></#if>
                                <button type="submit" class="btn btn-primary btn-sm w-100 shadow-sm" ${(vacancy.isActive)?string('', 'disabled')}>
                                    <@spring.message "profile.btn.refresh"/>
                                </button>
                            </form>
                            <div class="d-flex gap-2 w-100">
                                <form action="/vacancies/${vacancy.id}/toggle-status" method="POST" class="w-50 m-0">
                                    <#if _csrf??><input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" /></#if>
                                    <button type="submit" class="btn ${vacancy.isActive?string('btn-outline-warning', 'btn-outline-success')} btn-sm w-100 shadow-sm text-truncate">
                                        <@spring.message vacancy.isActive?string('profile.btn.deactivate', 'profile.btn.activate')/>
                                    </button>
                                </form>
                                <a href="/vacancies/${vacancy.id}/edit" class="btn btn-outline-success btn-sm w-50 shadow-sm d-flex align-items-center justify-content-center text-truncate">
                                    <@spring.message "profile.btn.modify"/>
                                </a>
                            </div>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="col-12">
                    <div class="alert alert-info text-center py-4" role="alert">
                        <@spring.message "profile.vacancies.empty"/>
                    </div>
                </div>
            </#list>
        </div>
        <#if (totalVacancyPages > 1)>
            <nav aria-label="Vacancy page navigation" class="mt-4">
                <ul class="pagination justify-content-center">
                    <li class="page-item ${(currentVacancyPage == 0)?string('disabled', '')}">
                        <a class="page-link" href="/profile?vacancyPage=${currentVacancyPage - 1}&lang=${springMacroRequestContext.getLocale().getLanguage()}"><@spring.message "profile.pagination.prev"/></a>
                    </li>
                    <#list 0..(totalVacancyPages - 1) as i>
                        <li class="page-item ${(i == currentVacancyPage)?string('active', '')}">
                            <a class="page-link" href="/profile?vacancyPage=${i}&lang=${springMacroRequestContext.getLocale().getLanguage()}">${i + 1}</a>
                        </li>
                    </#list>
                    <li class="page-item ${(currentVacancyPage == totalVacancyPages - 1)?string('disabled', '')}">
                        <a class="page-link" href="/profile?vacancyPage=${currentVacancyPage + 1}&lang=${springMacroRequestContext.getLocale().getLanguage()}"><@spring.message "profile.pagination.next"/></a>
                    </li>
                </ul>
            </nav>
        </#if>
    <#else>
        <h3 class="fw-bold mb-4"><@spring.message "profile.resumes.title"/></h3>
        <div class="row row-cols-1 row-cols-md-3 g-4">
            <#list resumes as resume>
                <div class="col">
                    <div class="card h-100 shadow-sm border-2 ${(resume.isActive)?string('', 'border-secondary opacity-75')}">
                        <div class="card-body">
                            <div class="d-flex justify-content-between align-items-start mb-2">
                                <h5 class="card-title fw-bold text-truncate m-0" style="max-width: 70%;">${resume.title}</h5>
                                <#if resume.isActive>
                                    <span class="badge bg-success small"><@spring.message "profile.badge.active"/></span>
                                </#if>
                            </div>
                            <p class="card-text text-muted mt-3 mb-1 small"><@spring.message "profile.card.updated"/></p>
                            <p class="fw-semibold text-secondary small">
                                ${(resume.updatedTimeFormatted)!"—"}
                            </p>
                        </div>
                        <div class="card-footer bg-white border-0 d-flex flex-column gap-2 pb-3">
                            <form action="/resumes/${resume.id}/refresh" method="POST" class="w-100 m-0">
                                <#if _csrf??><input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" /></#if>
                                <button type="submit" class="btn btn-primary btn-sm w-100 shadow-sm" ${(resume.isActive)?string('', 'disabled')}>
                                    <@spring.message "profile.btn.refresh"/>
                                </button>
                            </form>
                            <div class="d-flex gap-2 w-100">
                                <a href="/resumes/${resume.id}/edit" class="btn btn-outline-success btn-sm w-100 shadow-sm d-flex align-items-center justify-content-center text-truncate">
                                    <@spring.message "profile.btn.modify"/>
                                </a>
                            </div>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="col-12">
                    <div class="alert alert-info text-center py-4" role="alert">
                        <@spring.message "profile.resumes.empty"/>
                    </div>
                </div>
            </#list>
        </div>
        <#if totalResumePages?? && (totalResumePages > 1)>
            <nav aria-label="Resume page navigation" class="mt-4">
                <ul class="pagination justify-content-center">
                    <li class="page-item ${(currentResumePage == 0)?string('disabled', '')}">
                        <a class="page-link" href="/profile?resumePage=${currentResumePage - 1}&lang=${springMacroRequestContext.getLocale().getLanguage()}"><@spring.message "profile.pagination.prev"/></a>
                    </li>
                    <#list 0..(totalResumePages - 1) as i>
                        <li class="page-item ${(i == currentResumePage)?string('active', '')}">
                            <a class="page-link" href="/profile?resumePage=${i}&lang=${springMacroRequestContext.getLocale().getLanguage()}">${i + 1}</a>
                        </li>
                    </#list>
                    <li class="page-item ${(currentResumePage == totalResumePages - 1)?string('disabled', '')}">
                        <a class="page-link" href="/profile?resumePage=${currentResumePage + 1}&lang=${springMacroRequestContext.getLocale().getLanguage()}"><@spring.message "profile.pagination.next"/></a>
                    </li>
                </ul>
            </nav>
        </#if>
    </#if>
</@layout.layout>