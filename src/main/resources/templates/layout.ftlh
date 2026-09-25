<#import "/spring.ftl" as spring>

<#macro layout>
    <!doctype html>
    <html lang="en">
    <head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>JobSearch</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </head>
    <body>
    <nav class="navbar navbar-expand-lg mb-5" data-bs-theme="dark" style="background-color: #0b3d91;">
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
                <div class="d-flex gap-2 align-items-center">
                    <div class="locale-switcher d-flex align-items-center gap-1 rounded-pill px-2 py-1"
                         style="background-color: rgba(255, 255, 255, 0.12);">
                        <a href="?lang=ru" class="btn btn-sm btn-outline-light px-2 py-0 border-0 fw-bold" style="font-size: 0.8rem;">RU</a>
                        <span style="color: rgba(255, 255, 255, 0.4);">|</span>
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
                        <a href="/auth/register" class="btn btn-sm fw-semibold"
                           style="background-color: #ffffff; color: #0b3d91;"><@spring.message "layout.navbar.register"/></a>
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