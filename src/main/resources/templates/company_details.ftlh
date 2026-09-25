<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4">
        <div class="row bg-white p-4 rounded shadow-sm border mb-5 align-items-center">
            <div class="col-md-8 d-flex align-items-center">
                <div class="me-4">
                    <img src="${company.avatarUrl!'https://api.dicebear.com/10.x/lorelei/svg?seed=' + company.name}"
                         alt="<@spring.message 'company.profile.avatar.alt'/>"
                         class="rounded-circle shadow-sm"
                         style="width: 100px; height: 100px; object-fit: cover;">
                </div>
                <div>
                    <h2 class="fw-bold mb-2">${company.name}</h2>
                    <p class="text-muted mb-1">
                        <@spring.message "company.profile.email"/>
                        <strong>${company.email}</strong>
                    </p>
                    <p class="text-muted mb-0">
                        <@spring.message "company.profile.phone"/>
                        <strong>${company.phone!"—"}</strong>
                    </p>
                </div>
            </div>
            <div class="col-md-4 text-md-end mt-3 mt-md-0">
                <a href="/companies/list" class="btn btn-outline-secondary btn-sm px-3">
                    <@spring.message "company.profile.btn.back"/>
                </a>
            </div>
        </div>
        <h3 class="fw-bold mb-4">
            <@spring.message "company.profile.vacancies.title"/> (${vacancies?size}):
        </h3>
        <div class="row row-cols-1 g-3">
            <#list vacancies as vacancy>
                <div class="col">
                    <div class="card shadow-sm p-3 border-2">
                        <div class="card-body">
                            <h4 class="card-title fw-bold text-primary">${vacancy.title}</h4>
                            <p class="text-muted mb-2">
                                <@spring.message "company.profile.vacancy.city"/>
                                ${vacancy.city!(springMacroRequestContext.getMessage("company.profile.vacancy.city.none"))}
                            </p>
                            <p class="card-text text-truncate" style="max-width: 100%;">
                                ${vacancy.description}
                            </p>
                            <h5 class="fw-bold text-success mb-3">
                                <@spring.message "company.profile.vacancy.salary"/>
                                ${vacancy.salaryFrom!0}
                                <@spring.message "company.profile.vacancy.salary.to"/>
                                ${vacancy.salaryTo!0}
                                <@spring.message "company.profile.vacancy.currency"/>
                            </h5>
                            <a href="/vacancies/${vacancy.id}" class="btn btn-primary btn-sm px-4">
                                <@spring.message "company.profile.btn.view"/>
                            </a>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="col-12">
                    <div class="alert alert-info text-center py-4">
                        <@spring.message "company.profile.vacancies.empty"/>
                    </div>
                </div>
            </#list>
        </div>
    </div>
</@layout.layout>