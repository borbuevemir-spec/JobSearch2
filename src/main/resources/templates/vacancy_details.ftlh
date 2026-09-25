<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
<div class="container py-4">
    <div class="mb-4">
        <a href="/vacancies/list" class="btn btn-outline-secondary btn-sm">
            <@spring.message "vacancy.details.btn.back"/>
        </a>
    </div>
    <div id="alert-container" class="mt-2"></div>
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
                <!-- Храним токен защиты CSRF для скрипта Fetch API -->
                <#if _csrf??>
                    <input type="hidden" id="csrf-token" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                </#if>

                <#if userResumes?? && (userResumes?size > 0)>
                    <!-- Кнопка "Apply for Job" с поддержкой i18n -->
                    <button type="button" class="btn btn-success btn-lg px-5 shadow-sm" data-bs-toggle="modal" data-bs-target="#applyModal">
                        <@spring.message "vacancy.details.btn.apply"/>
                    </button>
                <#else>
                    <button type="button" class="btn btn-success btn-lg px-5 shadow-sm" disabled>
                        <@spring.message "vacancy.details.btn.apply"/>
                    </button>
                    <small class="text-muted d-flex align-items-center">
                        <@spring.message "vacancy.apply.restriction"/>
                    </small>
                </#if>
            </div>
        </div>
    </div>
</div>
    <#if userResumes?? && (userResumes?size > 0)>
        <div class="modal fade" id="applyModal" tabindex="-1" aria-labelledby="applyModalLabel" aria-hidden="true">
            <div class="modal-dialog modal-dialog-centered">
                <div class="modal-content rounded-3 border-0 shadow">
                    <div class="modal-header">
                        <h5 class="modal-title fw-bold" id="applyModalLabel">
                            <@spring.message "vacancy.apply.modal.title"/>
                        </h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body py-3">
                        <form id="apply-vacancy-form">
                            <input type="hidden" id="modalVacancyId" value="${vacancy.id}">
                            <div class="mb-3">
                                <label for="modalResumeSelect" class="form-label small fw-bold text-secondary">
                                    <@spring.message "vacancy.apply.modal.label"/>
                                </label>
                                <select id="modalResumeSelect" class="form-select form-select-sm" required style="cursor: pointer;">
                                    <option value="" disabled selected>
                                        <@spring.message "vacancy.apply.modal.placeholder"/>
                                    </option>
                                    <#list userResumes as resume>
                                        <option value="${resume.id}">${resume.title}</option>
                                    </#list>
                                </select>
                            </div>
                            <div class="d-flex gap-2 mt-4">
                                <button type="button" class="btn btn-outline-secondary w-50 btn-sm" data-bs-dismiss="modal">
                                    <@spring.message "vacancy.apply.modal.btn.cancel"/>
                                </button>
                                <button type="submit" class="btn btn-success w-50 btn-sm fw-bold shadow-sm">
                                    <@spring.message "vacancy.apply.modal.btn.submit"/>
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
        <script>
            document.addEventListener("DOMContentLoaded", function () {
                const applyForm = document.getElementById('apply-vacancy-form');
                const alertContainer = document.getElementById('alert-container');
                const applyModalEl = document.getElementById('applyModal');

                if (!applyModalEl) return;

                const applyModal = new bootstrap.Modal(applyModalEl);
                const textSuccess = "${springMacroRequestContext.getMessage('vacancy.apply.alert.success')}";
                const textErrorBase = "${springMacroRequestContext.getMessage('vacancy.apply.alert.error')}";
                const textJsError = "${springMacroRequestContext.getMessage('vacancy.apply.alert.js_error')}";

                applyForm.addEventListener('submit', function (e) {
                    e.preventDefault();

                    const vacancyId = parseInt(document.getElementById('modalVacancyId').value);
                    const resumeId = parseInt(document.getElementById('modalResumeSelect').value);

                    if (!resumeId || isNaN(resumeId) || isNaN(vacancyId)) {
                        alert(textJsError);
                        return;
                    }

                    const responseData = {
                        vacancyId: vacancyId,
                        resumeId: resumeId
                    };

                    const csrfTokenElement = document.querySelector('input[name="_csrf"]');
                    const csrfToken = csrfTokenElement ? csrfTokenElement.value : "";

                    fetch('/api/responses', {
                        method: 'POST',
                        headers: {
                            'Content-Type': 'application/json',
                            'X-CSRF-TOKEN': csrfToken
                        },
                        body: JSON.stringify(responseData)
                    })
                        .then(async response => {
                            if (response.status === 200 || response.status === 201) {
                                applyModal.hide();
                                showAlert('success', textSuccess);
                            } else {
                                const text = await response.text();
                                applyModal.hide();
                                showAlert('danger', text || (textErrorBase + ' (Code: ' + response.status + ')'));
                            }
                        })
                        .catch(err => {
                            console.error(err);
                            applyModal.hide();
                            showAlert('danger', 'Server connection error.');
                        });
                });

                function showAlert(type, message) {
                    alertContainer.innerHTML =
                        '<div class="alert alert-' + type + ' alert-dismissible fade show rounded-3 shadow-sm" role="alert">' +
                        message +
                        '<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>' +
                        '</div>';
                }
            });
        </script>
    </#if>
</@layout.layout>