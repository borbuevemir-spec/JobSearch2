<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout ; spring>
<div class="container py-4" style="max-width: 650px;">
    <div class="card p-4 shadow-sm bg-white rounded-3">
        <h2 class="fw-bold text-center text-success mb-4">
            <@spring.message "resume.edit.title"/>
        </h2>

        <form action="/resumes/${resumeDto.id!0}/edit" method="POST" id="resumeForm">
            <#if _csrf??>
                <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
            </#if>
            <div class="mb-3">
                <label class="form-label fw-bold small">
                    <@spring.message "resume.create.label.title"/>
                </label>
                <@spring.formInput "resumeDto.title" 'class="form-control" required' />
            </div>
            <div class="mb-3">
                <label class="form-label fw-bold small">
                    <@spring.message "resume.create.label.desc"/>
                </label>
                <@spring.formTextarea "resumeDto.description" 'class="form-control" rows="3" required' />
            </div>
            <div class="mb-3">
                <label class="form-label fw-bold small">
                    <@spring.message "resume.create.label.city"/>
                </label>
                <@spring.formInput "resumeDto.city" 'class="form-control" required' />
            </div>
            <div class="mb-3">
                <label class="form-label fw-bold small">
                    <@spring.message "resume.create.label.salary"/>
                </label>
                <div class="d-flex gap-2">
                    <@spring.formInput "resumeDto.salaryFrom" 'type="number" class="form-control" placeholder="${springMacroRequestContext.getMessage(\"resume.create.ph.salary.from\")}"' />
                    <@spring.formInput "resumeDto.salaryTo" 'type="number" class="form-control" placeholder="${springMacroRequestContext.getMessage(\"resume.create.ph.salary.to\")}"' />
                </div>
            </div>
            <div class="border-top pt-3 mt-4">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h5 class="fw-bold text-success m-0">
                        <@spring.message "resume.create.sec.experience"/>
                    </h5>
                    <button type="button" class="btn btn-outline-dark btn-sm fw-semibold" id="addExperienceBtn">
                        <@spring.message "resume.create.btn.add"/>
                    </button>
                </div>
                <div id="experienceContainer">
                    <#if resumeDto.experiences??>
                        <#list resumeDto.experiences as exp>
                            <div class="dynamic-item card p-3 mb-3 bg-light border-secondary-subtle">
                                <div class="d-flex justify-content-between align-items-center mb-2">
                                    <strong class="text-secondary-title">
                                        <@spring.message "resume.create.sec.experience"/> №${exp?index + 1}
                                    </strong>
                                    <button type="button" class="btn btn-sm btn-link text-danger p-0 remove-btn" style="text-decoration:none;">
                                        <@spring.message "profile.edit.btn.cancel"/>
                                    </button>
                                </div>
                                <div class="row g-2">
                                    <div class="col-md-6">
                                        <input type="text" data-name="companyName" value="${exp.companyName!''}" class="form-control form-control-sm" required />
                                    </div>
                                    <div class="col-md-3">
                                        <input type="number" data-name="years" value="${exp.years!0}" class="form-control form-control-sm" min="0" required />
                                    </div>
                                    <div class="col-md-3">
                                        <input type="text" data-name="position" value="${exp.position!''}" class="form-control form-control-sm" required />
                                    </div>
                                    <div class="col-12">
                                        <textarea data-name="responsibilities" class="form-control form-control-sm" rows="2">${exp.responsibilities!''}</textarea>
                                    </div>
                                </div>
                            </div>
                        </#list>
                    </#if>
                </div>
            </div>
            <div class="border-top pt-3 mt-4">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h5 class="fw-bold text-success m-0">
                        <@spring.message "resume.create.sec.education"/>
                    </h5>
                    <button type="button" class="btn btn-outline-dark btn-sm fw-semibold" id="addEducationBtn">
                        <@spring.message "resume.create.btn.add"/>
                    </button>
                </div>
                <div id="educationContainer">
                    <#if resumeDto.educations??>
                        <#list resumeDto.educations as edu>
                            <div class="dynamic-item card p-3 mb-3 bg-light border-secondary-subtle">
                                <div class="d-flex justify-content-between align-items-center mb-2">
                                    <strong class="text-secondary-title">
                                        <@spring.message "resume.create.sec.education"/> №${edu?index + 1}
                                    </strong>
                                    <button type="button" class="btn btn-sm btn-link text-danger p-0 remove-btn" style="text-decoration:none;">
                                        <@spring.message "profile.edit.btn.cancel"/>
                                    </button>
                                </div>
                                <div class="row g-2">
                                    <div class="col-md-6">
                                        <input type="text" data-name="institution" value="${edu.institution!''}" class="form-control form-control-sm" required />
                                    </div>
                                    <div class="col-md-3">
                                        <input type="text" data-name="program" value="${edu.program!''}" class="form-control form-control-sm" required />
                                    </div>
                                    <div class="col-md-3">
                                        <input type="text" data-name="degree" value="${edu.degree!''}" class="form-control form-control-sm" required />
                                    </div>
                                    <div class="col-md-6">
                                        <label class="small text-muted mb-1"><@spring.message "resume.create.label.period"/> (Start)</label>
                                        <input type="date" data-name="startDate" value="${(edu.startDate)!''}" class="form-control form-control-sm" required />
                                    </div>
                                    <div class="col-md-6">
                                        <label class="small text-muted mb-1"><@spring.message "resume.create.label.period"/> (End)</label>
                                        <input type="date" data-name="endDate" value="${(edu.endDate)!''}" class="form-control form-control-sm" required />
                                    </div>
                                </div>
                            </div>
                        </#list>
                    </#if>
                </div>
            </div>
            <button type="submit" class="btn btn-success btn-lg w-100 mt-4 fw-bold shadow-sm">
                <@spring.message "resume.edit.btn.submit"/>
            </button>
            <a href="/profile" class="btn btn-link text-secondary d-block text-center mt-2" style="text-decoration:none;">
                <@spring.message "profile.edit.btn.cancel"/>
            </a>
        </form>
    </div>
</div>

<template id="experienceTemplate">
    <div class="dynamic-item card p-3 mb-3 bg-light border-secondary-subtle">
        <div class="d-flex justify-content-between align-items-center mb-2">
            <strong class="text-secondary-title">
                <@spring.message "resume.create.sec.experience"/>
            </strong>
            <button type="button" class="btn btn-sm btn-link text-danger p-0 remove-btn" style="text-decoration: none;">
                <@spring.message "resume.create.btn.remove"/>
            </button>
        </div>
        <div class="row g-2">
            <div class="col-md-6">
                <input type="text" data-name="companyName" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.company')}" required />
            </div>
            <div class="col-md-3">
                <input type="number" data-name="years" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.years')}" min="0" required />
            </div>
            <div class="col-md-3">
                <input type="text" data-name="position" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.position')}" required />
            </div>
            <div class="col-12">
                <textarea data-name="responsibilities" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.resp')}" rows="2"></textarea>
            </div>
        </div>
    </div>
</template>

<template id="educationTemplate">
    <div class="dynamic-item card p-3 mb-3 bg-light border-secondary-subtle">
        <div class="d-flex justify-content-between align-items-center mb-2">
            <strong class="text-secondary-title">
                <@spring.message "resume.create.sec.education"/>
            </strong>
            <button type="button" class="btn btn-sm btn-link text-danger p-0 remove-btn" style="text-decoration:none;">
                <@spring.message "profile.edit.btn.cancel"/>
            </button>
        </div>
        <div class="row g-2">
            <div class="col-md-6">
                <input type="text" data-name="institution" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.inst')}" required />
            </div>
            <div class="col-md-3">
                <input type="text" data-name="program" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.program')}" required />
            </div>
            <div class="col-md-3">
                <input type="text" data-name="degree" class="form-control form-control-sm" placeholder="${springMacroRequestContext.getMessage('resume.create.ph.degree')}" required />
            </div>
            <div class="col-md-6">
                <label class="small text-muted mb-1">
                    <@spring.message "resume.create.label.period"/> (<@spring.message "resume.create.ph.salary.from"/>)
                </label>
                <input type="date" data-name="startDate" class="form-control form-control-sm" required />
            </div>
            <div class="col-md-6">
                <label class="small text-muted mb-1">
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

            reindexItems(expContainer, "experiences");
            reindexItems(eduContainer, "educations");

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