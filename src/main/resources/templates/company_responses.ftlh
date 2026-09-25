<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4">
        <h2 class="fw-bold text-primary mb-4"><@spring.message "responses.company.title"/></h2>
        <#if vacancyApplicantsList?? && (vacancyApplicantsList?size > 0)>
            <#list vacancyApplicantsList as item>
                <#assign vacancy = item.vacancy>
                <#assign applicantsData = item.applicantsData>
                <div class="card shadow-sm border-1 mb-4">
                    <div class="card-header bg-light py-3 border-bottom">
                        <h4 class="fw-bold text-secondary m-0">
                            <@spring.message "responses.company.vacancy_label"/>: <span class="text-primary">${vacancy.title}</span>
                        </h4>
                        <small class="text-muted">${vacancy.city!"—"}</small>
                    </div>
                    <div class="card-body p-3">
                        <div class="row row-cols-1 g-3">
                            <#list applicantsData as appData>
                                <#assign applicant = appData.info>
                                <#assign currentResponseId = appData.responseId!0>
                                <div class="col">
                                    <div class="p-3 border rounded-3 bg-white shadow-sm d-flex justify-content-between align-items-center flex-wrap gap-2">
                                        <div>
                                            <h5 class="fw-bold text-dark mb-1">
                                                ${applicant.name} ${(applicant.surname)!""}
                                            </h5>
                                            <p class="text-muted mb-2 small"><@spring.message "responses.company.age_label"/>: ${(applicant.age)!"—"}</p>
                                            <div class="small">
                                                <span class="text-secondary"><@spring.message "responses.company.email_label"/>:</span> <strong>${applicant.email}</strong>
                                                <span class="text-secondary ms-3"><@spring.message "responses.company.phone_label"/>:</span> <strong>${(applicant.phone)!"—"}</strong>
                                            </div>
                                        </div>
                                        <div class="d-flex gap-2">
                                            <#if currentResponseId != 0>
                                                <a href="/responses/${currentResponseId?c}/chat" class="btn btn-primary btn-sm px-4 fw-semibold shadow-sm">
                                                    <@spring.message "responses.company.btn.chat"/>
                                                </a>
                                            <#else>
                                                <button class="btn btn-secondary btn-sm px-4" disabled>
                                                    <@spring.message "responses.applicant.chat.unavailable"/>
                                                </button>
                                            </#if>
                                        </div>
                                    </div>
                                </div>
                            </#list>
                        </div>
                    </div>
                </div>
            </#list>
        <#else>
            <div class="alert alert-info text-center py-4 rounded-3">
                <h5 class="m-0 text-muted"><@spring.message "responses.company.empty"/></h5>
            </div>
        </#if>
    </div>
</@layout.layout>