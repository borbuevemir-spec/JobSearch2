<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
<link rel="preconnect" href="https://bunny.net" crossorigin>
<link href="https://bunny.net" rel="stylesheet">

<style>
    :root {
        --bg-primary: #f4f6f9;
        --card-bg: #ffffff;
        --text-main: #24292e;
        --text-muted: #586069;
        --accent-color: #0056b3;
        --accent-hover: #004085;
        --border-color: #e1e4e8;
        --input-focus: rgba(0, 86, 179, 0.25);
        --radio-bg-active: #e6f0fa;
    }

    @media (prefers-color-scheme: dark) {
        :root {
            --bg-primary: #121212;
            --card-bg: #1e1e1e;
            --text-main: #e1e4e8;
            --text-muted: #8b949e;
            --accent-color: #58a6ff;
            --accent-hover: #1f6feb;
            --border-color: #30363d;
            --input-focus: rgba(88, 166, 255, 0.25);
            --radio-bg-active: #1c2d42;
        }
    }

    body {
        background-color: var(--bg-primary);
        color: var(--text-main);
        font-family: 'Nunito Sans', sans-serif;
        margin: 0;
        padding: 0;
    }
    .register-container {
        display: flex;
        align-items: center;
        justify-content: center;
        min-height: 100vh;
        padding: 40px 20px;
        box-sizing: border-box;
    }
    .register-card {
        background-color: var(--card-bg);
        border: 1px solid var(--border-color);
        border-radius: 12px;
        box-shadow: 0 8px 24px rgba(0, 0, 0, 0.05);
        width: 100%;
        max-width: 460px;
        padding: 40px 30px;
        box-sizing: border-box;
    }
    .register-header {
        text-align: center;
        margin-bottom: 30px;
    }
    .register-header h1 {
        font-size: 28px;
        font-weight: 700;
        margin: 0 0 8px 0;
        color: var(--accent-color);
    }
    .register-header p {
        font-size: 14px;
        color: var(--text-muted);
        margin: 0;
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
    .form-group input {
        width: 100%;
        padding: 12px 14px;
        font-size: 15px;
        border: 1px solid var(--border-color);
        border-radius: 6px;
        background-color: transparent;
        color: var(--text-main);
        outline: none;
        box-sizing: border-box;
        transition: border-color 0.2s, box-shadow 0.2s;
    }
    .form-group input:focus {
        border-color: var(--accent-color);
        box-shadow: 0 0 0 3px var(--input-focus);
    }
    .role-selector {
        display: flex;
        gap: 10px;
        margin-bottom: 20px;
    }
    .role-option {
        flex: 1;
        position: relative;
    }
    .role-option input[type="radio"] {
        position: absolute;
        opacity: 0;
        width: 0;
        height: 0;
    }
    .role-label {
        display: block;
        text-align: center;
        padding: 12px;
        font-size: 15px;
        font-weight: 600;
        border: 1px solid var(--border-color);
        border-radius: 6px;
        cursor: pointer;
        transition: all 0.2s;
        background-color: transparent;
    }
    .role-option input[type="radio"]:checked + .role-label {
        border-color: var(--accent-color);
        background-color: var(--radio-bg-active);
        color: var(--accent-color);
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
    .register-footer {
        text-align: center;
        margin-top: 25px;
        font-size: 14px;
        color: var(--text-muted);
    }
    .register-footer a {
        color: var(--accent-color);
        text-decoration: none;
        font-weight: 600;
    }
    .register-footer a:hover {
        text-decoration: underline;
    }
    .error-text {
        color: #ea4335;
        font-size: 13px;
        margin-top: 5px;
        display: block;
        font-weight: 500;
    }
</style>

<div class="register-container">
    <div class="register-card">
        <div class="register-header">
            <h1><@spring.message "register.page.title"/></h1>
            <p><@spring.message "register.page.subtitle"/></p>
        </div>
        <form action="/auth/register" method="post" novalidate>
            <#if _csrf??>
                <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
            </#if>
            <div class="form-group">
                <label><@spring.message "register.label.role"/></label>
                <div class="role-selector">
                    <div class="role-option">
                        <input type="radio" name="accountType" id="applicantRadio" value="APPLICANT"
                               <#if (userDto.accountType)?? && userDto.accountType == "APPLICANT">checked</#if>>
                        <label class="role-label" for="applicantRadio">
                            <@spring.message "register.role.applicant"/>
                        </label>
                    </div>
                    <div class="role-option">
                        <input type="radio" name="accountType" id="employerRadio" value="EMPLOYER"
                               <#if (userDto.accountType)?? && userDto.accountType == "EMPLOYER">checked</#if>>
                        <label class="role-label" for="employerRadio">
                            <@spring.message "register.role.employer"/>
                        </label>
                    </div>
                </div>
            </div>
            <div class="form-group">
                <label for="nameInput" id="applicantLabel" style="display: block;">
                    <@spring.message "register.label.name"/>
                </label>
                <label for="nameInput" id="employerLabel" style="display: none;">
                    <@spring.message "register.label.company_name"/>
                </label>

                <input type="text" name="name" id="nameInput" class="form-control"
                       value="${(userDto.name)!''}"
                       data-placeholder-applicant="<@spring.message 'register.placeholder.name'/>"
                       data-placeholder-employer="<@spring.message 'register.label.company_name'/>"
                       required>

                <@spring.bind "userDto.name"/>
                <#if spring.status.error>
                    <span class="error-text">${spring.status.errorMessage}</span>
                </#if>
            </div>
            <div class="form-group" id="surnameBlock">
                <label for="surnameInput"><@spring.message "register.label.surname"/></label>
                <input type="text" name="surname" id="surnameInput" class="form-control"
                       value="${(userDto.surname)!''}"
                       placeholder="<@spring.message 'register.placeholder.surname'/>">
                <@spring.bind "userDto.surname"/>
                <#if spring.status.error><span class="error-text">${spring.status.errorMessage}</span></#if>
            </div>
            <div class="form-group" id="ageBlock">
                <label for="ageInput"><@spring.message "register.label.age"/></label>
                <input type="number" name="age" id="ageInput" class="form-control"
                       value="${(userDto.age)!''}"
                       placeholder="<@spring.message 'register.placeholder.age'/>">
                <@spring.bind "userDto.age"/>
                <#if spring.status.error><span class="error-text">${spring.status.errorMessage}</span></#if>
            </div>
            <div class="form-group">
                <label for="emailInput"><@spring.message "register.label.email"/></label>
                <input type="email" name="email" id="emailInput" class="form-control"
                       value="${(userDto.email)!''}"
                       placeholder="example@gmail.com" autocomplete="email">
                <@spring.bind "userDto.email"/>
                <#if spring.status.error><span class="error-text">${spring.status.errorMessage}</span></#if>
            </div>
            <div class="form-group">
                <label for="phoneInput"><@spring.message "register.label.phone"/></label>
                <input type="text" name="phone" id="phoneInput" class="form-control"
                       value="${(userDto.phone)!''}"
                       placeholder="<@spring.message 'register.placeholder.phone'/>">
                <@spring.bind "userDto.phone"/>
                <#if spring.status.error><span class="error-text">${spring.status.errorMessage}</span></#if>
            </div>
            <div class="form-group">
                <label for="passwordInput"><@spring.message "register.label.password"/></label>
                <input type="password" name="password" id="passwordInput" class="form-control"
                       placeholder="<@spring.message 'register.placeholder.password'/>">
                <@spring.bind "userDto.password"/>
                <#if spring.status.error><span class="error-text">${spring.status.errorMessage}</span></#if>
            </div>

            <button type="submit" class="btn-submit">
                <@spring.message "register.btn.submit"/>
            </button>
        </form>

        <div class="register-footer">
            <@spring.message "register.footer.text"/>
            <a href="/auth/login"><@spring.message "register.footer.link"/></a>
        </div>
    </div>
</div>

    <script>
        document.addEventListener("DOMContentLoaded", function () {
            const applicantRadio = document.getElementById('applicantRadio');
            const employerRadio = document.getElementById('employerRadio');

            const applicantLabel = document.getElementById('applicantLabel');
            const employerLabel = document.getElementById('employerLabel');
            const nameInput = document.getElementById('nameInput');
            const surnameBlock = document.getElementById('surnameBlock');
            const surnameInput = document.getElementById('surnameInput');
            const ageBlock = document.getElementById('ageBlock');
            const ageInput = document.getElementById('ageInput');

            let savedSurname = surnameInput ? surnameInput.value : '';
            let savedAge = ageInput ? ageInput.value : '';

            function toggleRoleFields() {
                if (employerRadio && employerRadio.checked) {
                    if (applicantLabel) applicantLabel.style.display = 'none';
                    if (employerLabel) employerLabel.style.display = 'block';
                    if (nameInput) nameInput.placeholder = nameInput.dataset.placeholderEmployer || '';
                    if (surnameBlock) surnameBlock.style.display = 'none';
                    if (ageBlock) ageBlock.style.display = 'none';
                    if (surnameInput && surnameInput.value !== '—') savedSurname = surnameInput.value;
                    if (ageInput && ageInput.value !== '0') savedAge = ageInput.value;
                    if (surnameInput) surnameInput.value = '—';
                    if (ageInput) ageInput.value = '25';
                } else {
                    if (applicantLabel) applicantLabel.style.display = 'block';
                    if (employerLabel) employerLabel.style.display = 'none';
                    if (nameInput) nameInput.placeholder = nameInput.dataset.placeholderApplicant || '';
                    if (surnameBlock) surnameBlock.style.display = '';
                    if (ageBlock) ageBlock.style.display = '';
                    if (surnameInput) surnameInput.value = (savedSurname === '—') ? '' : savedSurname;
                    if (ageInput) ageInput.value = (savedAge === '25' || savedAge === '0') ? '' : savedAge;
                }
            }

            if (applicantRadio) applicantRadio.addEventListener('change', toggleRoleFields);
            if (employerRadio) employerRadio.addEventListener('change', toggleRoleFields);

            toggleRoleFields();
        });
    </script>
</@layout.layout>