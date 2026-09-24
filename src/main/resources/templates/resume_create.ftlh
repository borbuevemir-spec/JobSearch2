<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout ; spring>
<link rel="preconnect" href="https://bunny.net" crossorigin>
<link href="https://bunny.net" rel="stylesheet">

<style>
    :root {
        --bg-primary: #f4f6f9;
        --card-bg: #ffffff;
        --text-main: #24292e;
        --text-muted: #586069;
        --accent-color: #dc3545;
        --accent-hover: #bd2130;
        --border-color: #e1e4e8;
        --input-focus: rgba(220, 53, 69, 0.25);
    }

    @media (prefers-color-scheme: dark) {
        :root {
            --bg-primary: #121212;
            --card-bg: #1e1e1e;
            --text-main: #e1e4e8;
            --text-muted: #8b949e;
            --accent-color: #ff6b6b;
            --accent-hover: #e64a4a;
            --border-color: #30363d;
            --input-focus: rgba(255, 107, 107, 0.25);
        }
    }

    body {
        background-color: var(--bg-primary);
        color: var(--text-main);
        font-family: 'Nunito Sans', sans-serif;
    }
    .form-container {
        display: flex;
        align-items: center;
        justify-content: center;
        min-height: 100vh;
        padding: 40px 20px;
        box-sizing: border-box;
    }
    .form-card {
        background-color: var(--card-bg);
        border: 1px solid var(--border-color);
        border-radius: 12px;
        box-shadow: 0 8px 24px rgba(0, 0, 0, 0.05);
        width: 100%;
        max-width: 650px;
        padding: 40px 30px;
        box-sizing: border-box;
    }
    .form-header {
        text-align: center;
        margin-bottom: 30px;
    }
    .form-header h1 {
        font-size: 26px;
        font-weight: 700;
        margin: 0 0 8px 0;
        color: var(--accent-color);
    }
    .form-group {
        margin-bottom: 20px;
    }
    .form-group label {
        display: block;
        font-size: 14px;
        font-weight: 600;
        margin-bottom: 6px;
        color: var(--text-main);
    }
    .form-group input,
    .form-group textarea,
    .form-group select {
        width: 100%;
        padding: 12px 14px;
        font-size: 15px;
        border: 1px solid var(--border-color);
        border-radius: 6px;
        background-color: transparent;
        color: var(--text-main);
        outline: none;
        box-sizing: border-box;
        transition: all 0.2s;
        font-family: inherit;
    }
    .form-group input:focus,
    .form-group textarea:focus,
    .form-group select:focus {
        border-color: var(--accent-color);
        box-shadow: 0 0 0 3px var(--input-focus);
    }
    .form-group textarea {
        resize: vertical;
        min-height: 100px;
    }
    .btn-submit {
        width: 100%;
        padding: 14px;
        font-size: 16px;
        font-weight: 600;
        color: #ffffff;
        background-color: var(--accent-color);
        border: none;
        border-radius: 6px;
        cursor: pointer;
        transition: background-color 0.2s;
        margin-top: 15px;
    }
    .btn-submit:hover {
        background-color: var(--accent-hover);
    }
    .btn-cancel {
        display: block;
        text-align: center;
        width: 100%;
        padding: 12px;
        font-size: 14px;
        color: var(--text-muted);
        text-decoration: none;
        margin-top: 10px;
    }
    .btn-cancel:hover {
        text-decoration: underline;
    }
    .error-text {
        color: #ea4335;
        font-size: 13px;
        margin-top: 5px;
        display: block;
        font-weight: 500;
    }
    .dynamic-item {
        background-color: rgba(0, 0, 0, 0.02);
        position: relative;
    }
    @media (prefers-color-scheme: dark) {
        .dynamic-item {
            background-color: rgba(255, 255, 255, 0.02);
        }
    }
</style>

<div class="form-container">
    <div class="form-card">
        <div class="form-header">
            <h1>
                <@spring.message "resume.create.title"/>
            </h1>
            <p>
                <@spring.message "resume.create.subtitle"/>
            </p>
        </div>

        <form action="/resumes/create" method="POST" novalidate id="resumeForm">
            <#if _csrf??>
                <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
            </#if>
            <div class="form-group">
                <label for="title">
                    <@spring.message "resume.create.label.title"/>
                </label>
                <@spring.formInput "resumeDto.title" 'placeholder="${springMacroRequestContext.getMessage(\"resume.create.ph.title\")}" required' />
                <#if spring.status??>
                    <span class="error-text">
                        <@spring.showErrors "<br>" "error-text" />
                    </span>
                </#if>
            </div>
            <div class="form-group">
                <label for="description">
                    <@spring.message "resume.create.label.desc"/>
                </label>
                <@spring.formTextarea "resumeDto.description" 'placeholder="${springMacroRequestContext.getMessage(\"resume.create.ph.desc\")}" required' />
                <#if spring.status??>
                    <span class="error-text">
                        <@spring.showErrors "<br>" "error-text" />
                    </span>
                </#if>
            </div>
            <div class="form-group">
                <label for="city">
                    <@spring.message "resume.create.label.city"/>
                </label>
                <@spring.formInput "resumeDto.city" 'placeholder="${springMacroRequestContext.getMessage(\"resume.create.ph.city\")}" required' />
                <#if spring.status??>
                    <span class="error-text">
                        <@spring.showErrors "<br>" "error-text" />
                    </span>
                </#if>
            </div>
            <div class="form-group">
                <label>
                    <@spring.message "resume.create.label.salary"/>
                </label>
                <div style="display: flex; gap: 10px;">
                    <@spring.formInput "resumeDto.salaryFrom" 'type="number" placeholder="${springMacroRequestContext.getMessage(\"resume.create.ph.salary.from\")}" min="0" style="flex: 1;"' />
                    <@spring.formInput "resumeDto.salaryTo" 'type="number" placeholder="${springMacroRequestContext.getMessage(\"resume.create.ph.salary.to\")}" min="0" style="flex: 1;"' />
                </div>
                <#if spring.status??>
                    <span class="error-text">
                        <@spring.showErrors "<br>" "error-text" />
                    </span>
                </#if>
            </div>
            <div class="form-group">
                <label for="categoryId">
                    <@spring.message "resume.create.label.category"/>
                </label>
                <select id="categoryId" name="categoryId" class="form-select" required>
                    <option value="" disabled selected><@spring.message "resume.create.ph.category"/></option>
                    <option value="2">Java development</option>
                    <option value="3">Project management</option>
                </select>
            </div>
            <div class="border-top pt-4 mt-4">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h4 class="m-0 fw-bold" style="font-size: 18px; color: var(--accent-color);">
                        <@spring.message "resume.create.sec.experience"/>
                    </h4>
                    <button type="button" class="btn btn-outline-secondary btn-sm fw-semibold" id="addExperienceBtn">
                        <@spring.message "resume.create.btn.add"/>
                    </button>
                </div>
                <div id="experienceContainer"></div>
            </div>
            <div class="border-top pt-4 mt-4">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h4 class="m-0 fw-bold" style="font-size: 18px; color: var(--accent-color);">
                        <@spring.message "resume.create.sec.education"/>
                    </h4>
                    <button type="button" class="btn btn-outline-secondary btn-sm fw-semibold" id="addEducationBtn">
                        <@spring.message "resume.create.btn.add"/>
                    </button>
                </div>
                <div id="educationContainer"></div>
            </div>
            <button type="submit" class="btn-submit">
                <@spring.message "resume.create.btn.submit"/>
            </button>
            <a href="/profile" class="btn-cancel">
                <@spring.message "resume.create.btn.cancel"/>
            </a>
        </form>
    </div>
</div>

<template id="experienceTemplate">
    <div class="dynamic-item card p-3 mb-3 border rounded border-secondary-subtle experience-item">
        <div class="d-flex justify-content-between align-items-center mb-2">
            <strong class="text-secondary-title">
                <@spring.message "resume.create.sec.experience"/>
            </strong>
            <button type="button" class="btn btn-sm btn-link text-danger p-0 remove-btn" style="text-decoration: none;">
                <@spring.message "resume.create.btn.remove"/>
            </button>
        </div>
        <div class="row g-2">
            <div class="col-md-6 mb-2">
                <input type="text" data-name="companyName" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.company')}" required />
            </div>
            <div class="col-md-3 mb-2">
                <input type="number" data-name="years" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.years')}" min="0" required />
            </div>
            <div class="col-md-3 mb-2">
                <input type="text" data-name="position" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.position')}" required />
            </div>
            <div class="col-12">
                <textarea data-name="responsibilities" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.resp')}" rows="2"></textarea>
            </div>
        </div>
    </div>
</template>

<template id="educationTemplate">
    <div class="dynamic-item card p-3 mb-3 border rounded border-secondary-subtle education-item">
        <div class="d-flex justify-content-between align-items-center mb-2">
            <strong class="text-secondary-title">
                <@spring.message "resume.create.sec.education"/>
            </strong>
            <button type="button" class="btn btn-sm btn-link text-danger p-0 remove-btn" style="text-decoration: none;">
                <@spring.message "profile.edit.btn.cancel"/>
            </button>
        </div>
        <div class="row g-2">
            <div class="col-md-6 mb-2">
                <input type="text" data-name="institution" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.inst')}" required />
            </div>
            <div class="col-md-3 mb-2">
                <input type="text" data-name="program" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.program')}" required />
            </div>
            <div class="col-md-3 mb-2">
                <input type="text" data-name="degree" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.degree')}" required />
            </div>
            <div class="col-md-6">
                <label class="small text-muted mb-1 d-block">
                    <@spring.message "resume.create.label.period"/> (<@spring.message "resume.create.ph.salary.from"/>)
                </label>
                <input type="date" data-name="startDate" class="form-control form-control-sm" required />
            </div>
            <div class="col-md-6">
                <label class="small text-muted mb-1 d-block">
                    <@spring.message "resume.create.label.period"/> (<@spring.message "resume.create.ph.salary.to"/>)
                </label>
                <input type="date" data-name="endDate" class="form-control form-control-sm" required />
            </div>
        </div>
    </div>
</template>

    <script>
        document.addEventListener("DOMContentLoaded", function () {
            const expContainer = document.getElementById("experienceContainer");
            const eduContainer = document.getElementById("educationContainer");

            const expTemplate = document.getElementById("experienceTemplate");
            const eduTemplate = document.getElementById("educationTemplate");

            document.getElementById("addExperienceBtn").addEventListener("click", function () {
                const clone = expTemplate.content.cloneNode(true);
                expContainer.appendChild(clone);
                reindexItems(expContainer, "experiences");
            });

            document.getElementById("addEducationBtn").addEventListener("click", function () {
                const clone = eduTemplate.content.cloneNode(true);
                eduContainer.appendChild(clone);
                reindexItems(eduContainer, "educations");
            });

            document.body.addEventListener("click", function (e) {
                if (e.target && e.target.classList.contains("remove-btn")) {
                    const item = e.target.closest(".dynamic-item");
                    const container = item.parentNode;
                    const prefix = container.id === "experienceContainer" ? "experiences" : "educations";

                    item.remove();
                    reindexItems(container, prefix);
                }
            });

            function reindexItems(container, prefix) {
                const items = container.querySelectorAll(".dynamic-item");
                items.forEach((item, index) => {

                    const titleElement = item.querySelector(".text-secondary-title");
                    if (titleElement) {
                        const originalText = prefix === "experiences"
                            ? expTemplate.content.querySelector(".text-secondary-title").textContent
                            : eduTemplate.content.querySelector(".text-secondary-title").textContent;
                        titleElement.textContent = originalText + " №" + (index + 1);
                    }

                    const inputs = item.querySelectorAll("[data-name]");
                    inputs.forEach(input => {
                        const fieldName = input.getAttribute("data-name");
                        input.setAttribute("name", prefix + "[" + index + "]." + fieldName);
                    });
                });
            }
        });
    </script>
</@layout.layout>