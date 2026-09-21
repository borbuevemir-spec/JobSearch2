<#import "./layout.ftlh" as layout>

<@layout.layout ; spring>
<link rel="preconnect" href="https://bunny.net" crossorigin>
<link href="https://bunny.net/css?family=Nunito+Sans:400,600,700" rel="stylesheet">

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
    .form-group input,
    .form-group .form-control {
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
    .form-group input:focus,
    .form-group .form-control:focus {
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
                <h1>JobSearch</h1>
                <p>Создайте аккаунт, чтобы начать поиск работы или сотрудников</p>
            </div>
            <form action="/auth/register" method="POST">
                <div class="form-group">
                    <label>Кто вы?</label>
                    <div class="role-selector">
                        <div class="role-option">
                            <input type="radio" name="accountType" id="applicantRadio" value="APPLICANT" checked>
                            <label class="role-label" for="applicantRadio">🔍 Соискатель</label>
                        </div>
                        <div class="role-option">
                            <input type="radio" name="accountType" id="employerRadio" value="EMPLOYER">
                            <label class="role-label" for="employerRadio">💼 Работодатель</label>
                        </div>
                    </div>
                </div>
                <div class="form-group">
                    <label for="name" id="nameLabel">Имя</label>
                    <input type="text" id="name" name="name" required placeholder="Введите ваше имя">
                </div>
                <div class="form-group" id="surnameBlock">
                    <label for="surname">Фамилия</label>
                    <input type="text" id="surname" name="surname" value="Company" required placeholder="Введите вашу фамилию">
                </div>
                <div class="form-group">
                    <label for="age">Возраст</label>
                    <input type="number" id="age" name="age" required min="14" max="100" placeholder="Укажите ваш возраст">
                </div>
                <div class="form-group">
                    <label for="email">Электронная почта</label>
                    <@spring.formInput "userDto.email" 'placeholder="example@gmail.com" required autocomplete="email"' />
                    <#if spring.status??>
                        <span class="error-text"><@spring.showErrors "" /></span>
                    </#if>
                </div>
                <div class="form-group">
                    <label for="phone">Номер телефона</label>
                    <input type="tel" id="phone" name="phone" required placeholder="+996555123456">
                </div>
                <div class="form-group">
                    <label for="password">Пароль</label>
                    <@spring.formInput "userDto.password" 'type="password" placeholder="Придумайте пароль" required' />
                    <#if spring.status??>
                        <span class="error-text"><@spring.showErrors "" /></span>
                    </#if>
                </div>
                <div class="form-group">
                    <label for="avatarUrl">Ссылка на аватар</label>
                    <input type="url" id="avatarUrl" name="avatarUrl" placeholder=https://example.com">
                </div>
                <button type="submit" class="btn-submit">Зарегистрироваться</button>
            </form>
            <div class="register-footer">
                Уже есть аккаунт? <a href="/auth/login">Войти</a>
            </div>
        </div>
    </div>
    <script>
        document.addEventListener("DOMContentLoaded", function() {
            const applicantRadio = document.getElementById("applicantRadio");
            const employerRadio = document.getElementById("employerRadio");
            const surnameBlock = document.getElementById("surnameBlock");
            const surnameInput = document.getElementById("surname");
            const nameLabel = document.getElementById("nameLabel");

            function toggleFields() {
                if (employerRadio.checked) {
                    surnameBlock.style.with = "none";
                    surnameBlock.style.display = "none";
                    surnameInput.value = "Company";
                    nameLabel.textContent = "Название компании";
                } else {
                    surnameBlock.style.display = "block";
                    if (surnameInput.value === "Company") {
                        surnameInput.value = "";
                    }
                    nameLabel.textContent = "Имя";
                }
            }

            applicantRadio.addEventListener("change", toggleFields);
            employerRadio.addEventListener("change", toggleFields);
            toggleFields();
        });
    </script>
</@layout.layout>