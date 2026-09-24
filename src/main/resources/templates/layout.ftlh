<#import '/spring.ftl' as spring>

<#macro layout>
    <!doctype html>
    <html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport"
              content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
        <meta http-equiv="X-UA-Compatible" content="ie=edge">
        <title>JobSearch</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    </head>
    <body>
    <nav class="navbar navbar-expand-lg bg-body-tertiary bg-primary mb-5" data-bs-theme="dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="/">JobSearch</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                    <li class="nav-item">
                        <a class="nav-link" href="/"><@spring.message "layout.navbar.main"/></a>
                    </li>
                    <#if user??>
                        <#if user.accountType?? && user.accountType == "EMPLOYER">
                            <li class="nav-item">
                                <a class="nav-link" href="/resumes/list"><@spring.message "layout.navbar.find_employees"/></a>
                            </li>
                        </#if>
                        <#if user.accountType?? && user.accountType == "APPLICANT">
                            <li class="nav-item">
                                <a class="nav-link" href="/vacancies/list"><@spring.message "layout.navbar.find_job"/></a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="/companies/list"><@spring.message "layout.navbar.all_companies"/></a>
                            </li>
                        </#if>
                    <#else>
                        <li class="nav-item">
                            <a class="nav-link" href="/vacancies/list"><@spring.message "layout.navbar.vacancies"/></a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="/resumes/list"><@spring.message "layout.navbar.resumes"/></a>
                        </li>
                    </#if>
                </ul>
                <div class="d-flex gap-2">
                    <div class="locale-switcher d-flex gap-1 bg-dark-subtle p-1 rounded">
                        <a href="?lang=ru" class="btn btn-sm btn-outline-light px-2 py-0 border-0 fw-bold" style="font-size: 0.8rem;">RU</a>
                        <span class="text-secondary small">|</span>
                        <a href="?lang=en" class="btn btn-sm btn-outline-light px-2 py-0 border-0 fw-bold" style="font-size: 0.8rem;">EN</a>
                    </div>
                    <#if user??>
                        <a href="/profile" class="btn btn-outline-light btn-sm"><@spring.message "layout.navbar.profile"/></a>
                        <form action="/auth/logout" method="post" class="m-0">
                            <#if _csrf??>
                                <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                            </#if>
                            <button type="submit" class="btn btn-danger btn-sm"><@spring.message "layout.navbar.logout"/></button>
                        </form>
                    <#else>
                        <a href="/auth/login" class="btn btn-outline-light btn-sm"><@spring.message "layout.navbar.login"/></a>
                        <a href="/auth/register" class="btn btn-primary btn-sm"><@spring.message "layout.navbar.register"/></a>
                    </#if>
                </div>
            </div>
        </div>
    </nav>
    <div class="container">
        <#nested spring>
    </div>
    </body>
    </html>
</#macro>