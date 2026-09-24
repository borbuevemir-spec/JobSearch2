<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4">
        <div class="mb-4">
            <a href="/vacancies/list" class="btn btn-outline-secondary btn-sm">
                <@spring.message "vacancy.details.btn.back"/>
            </a>
        </div>
        <div class="card shadow-sm p-4 border-2">
            <div class="card-body">
                <span class="badge bg-primary mb-2"><@spring.message "vacancy.details.badge"/></span>
                <h1 class="display-6 fw-bold text-primary mb-3">${vacancy.title}</h1>
                <p class="fs-5 text-muted mb-4">
                    <@spring.message "vacancy.details.city"/> <strong>${vacancy.city!"—"}</strong>
                </p>
                <hr>
                <h4 class="fw-bold mt-4 mb-3"><@spring.message "vacancy.details.desc.title"/></h4>
                <div class="p-3 bg-light rounded border text-secondary" style="white-space: pre-line; font-size: 1.1rem; line-height: 1.6;">
                    ${vacancy.description}
                </div>
                <div class="row mt-4 g-3">
                    <div class="col-md-6">
                        <div class="p-3 border rounded bg-white text-center">
                            <span class="text-muted d-block small"><@spring.message "vacancy.details.salary.label"/></span>
                            <h3 class="fw-bold text-success m-0">
                                <@spring.messageArgs "vacancy.details.salary.value", [vacancy.salaryFrom!0, vacancy.salaryTo!0] />
                            </h3>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="p-3 border rounded bg-white text-center">
                            <span class="text-muted d-block small"><@spring.message "vacancy.details.exp.label"/></span>
                            <h3 class="fw-bold text-secondary m-0">
                                <@spring.messageArgs "vacancy.details.exp.value", [vacancy.expFrom!0, vacancy.expTo!0] />
                            </h3>
                        </div>
                    </div>
                </div>
                <hr class="my-4">
                <div class="d-flex gap-3 mt-4">
                    <form action="/api/responses" method="POST" class="m-0">
                        <#if _csrf??>
                            <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                        </#if>
                        <input type="hidden" name="vacancyId" value="${vacancy.id}">
                        <button type="submit" class="btn btn-success btn-lg px-5 shadow-sm">
                            <@spring.message "vacancy.details.btn.apply"/>
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</@layout.layout>