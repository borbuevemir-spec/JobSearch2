<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="fw-bold m-0">
                <@spring.message "companies.list.title"/>
            </h2>
            <a href="/vacancies/list" class="btn btn-outline-primary btn-sm px-3 shadow-sm">
                <@spring.message "companies.list.btn.back"/>
            </a>
        </div>
        <div class="row row-cols-1 row-cols-md-2 g-4">
            <#list companies as company>
                <div class="col">
                    <div class="card h-100 shadow-sm border border-light bg-light p-3 rounded-3 transition-hover">
                        <div class="d-flex align-items-center">
                            <div class="me-4">
                                <img src="${company.avatarUrl!'https://api.dicebear.com/10.x/lorelei/svg?seed=' + company.name}"
                                     alt="<@spring.message 'companies.list.avatar.alt'/>"
                                     class="rounded-circle shadow-sm"
                                     style="width: 75px; height: 75px; object-fit: cover;">
                            </div>
                            <div class="flex-grow-1">
                                <h5 class="fw-bold mb-2">
                                    <a href="/companies/${company.id}"
                                       class="text-decoration-none text-dark text-primary-hover">
                                        ${company.name}
                                    </a>
                                </h5>
                                <p class="text-muted small mb-1">
                                    <span class="me-1">✉️</span>${company.email}
                                </p>
                                <p class="text-muted small mb-2">
                                    <span class="me-1">📞</span>${company.phone!"—"}
                                </p>
                                <a href="/companies/${company.id}"
                                   class="btn btn-primary btn-sm py-1 px-3 mt-1 shadow-sm font-semibold">
                                    <@spring.message "companies.list.btn.view"/>
                                </a>
                            </div>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="col-12">
                    <div class="alert alert-info text-center py-4 rounded-3" role="alert">
                        <@spring.message "companies.list.empty"/>
                    </div>
                </div>
            </#list>
        </div>
        <#if (totalPages > 1)>
            <nav aria-label="Companies page navigation" class="mt-5">
                <ul class="pagination justify-content-center">
                    <li class="page-item ${(currentPage == 0)?string('disabled', '')}">
                        <a class="page-link shadow-sm"
                           href="/companies/list?page=${currentPage - 1}&lang=${springMacroRequestContext.getLocale().getLanguage()}">
                            <@spring.message "companies.list.pagination.prev"/>
                        </a>
                    </li>
                    <#list 0..(totalPages - 1) as i>
                        <li class="page-item ${(i == currentPage)?string('active', '')}">
                            <a class="page-link shadow-sm"
                               href="/companies/list?page=${i}&lang=${springMacroRequestContext.getLocale().getLanguage()}">
                                ${i + 1}
                            </a>
                        </li>
                    </#list>
                    <li class="page-item ${(currentPage == totalPages - 1)?string('disabled', '')}">
                        <a class="page-link shadow-sm"
                           href="/companies/list?page=${currentPage + 1}&lang=${springMacroRequestContext.getLocale().getLanguage()}">
                            <@spring.message "companies.list.pagination.next"/>
                        </a>
                    </li>
                </ul>
            </nav>
        </#if>
    </div>
    <style>
        .transition-hover {
            transition: transform 0.2s ease-in-out, box-shadow 0.2s ease-in-out;
        }
        .transition-hover:hover {
            transform: translateY(-2px);
            box-shadow: 0 0.5rem 1rem rgba(0, 0, 0, 0.08) !important;
        }
        .text-primary-hover:hover {
            color: #0d6efd !important;
        }
    </style>
</@layout.layout>