<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4" style="max-width: 800px;">
        <h2 class="fw-bold text-primary mb-4">
            <@spring.message "responses.applicant.title"/>
        </h2>
        <#if applicantVacanciesList?? && (applicantVacanciesList?size > 0)>
            <div class="row row-cols-1 g-3">
                <#list applicantVacanciesList as item>
                    <#assign vacancy = item.vacancy>
                    <#assign currentResponseId = item.responseId!0>
                    <div class="card shadow-sm border-1 p-3 bg-white rounded-3 mb-2">
                        <div class="d-flex justify-content-between align-items-center flex-wrap gap-2">
                            <div>
                                <h5 class="fw-bold text-dark mb-1">
                                    <a href="/vacancies/${vacancy.id}" class="text-decoration-none text-primary">
                                        ${vacancy.title}
                                    </a>
                                </h5>
                                <p class="text-muted mb-0 small">
                                    ${vacancy.city!"—"}
                                </p>
                            </div>
                            <div class="d-flex align-items-center gap-3">
                                <#if currentResponseId != 0>
                                    <a href="/responses/${currentResponseId?c}/chat" class="btn btn-primary btn-sm px-3 fw-semibold shadow-sm">
                                        <@spring.message "responses.company.btn.chat"/>
                                    </a>
                                <#else>
                                    <button class="btn btn-secondary btn-sm px-3" disabled>
                                        <@spring.message "responses.applicant.chat.unavailable"/>
                                    </button>
                                </#if>
                                <span class="badge bg-success px-3 py-2 rounded-pill">
                                    <@spring.message "responses.applicant.status.sent"/>
                                </span>
                            </div>
                        </div>
                    </div>
                </#list>
            </div>
        <#else>
            <div class="alert alert-info text-center py-4 rounded-3">
                <h5 class="m-0 text-muted">
                    <@spring.message "responses.applicant.empty"/>
                </h5>
            </div>
        </#if>
    </div>
</@layout.layout>