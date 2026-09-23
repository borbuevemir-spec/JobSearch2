<#import "/spring.ftl" as spring>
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
            }
        }
        body {
            background-color: var(--bg-primary);
            color: var(--text-main);
            font-family: 'Nunito Sans', sans-serif;
            margin: 0;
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
            width: 100%; max-width: 550px;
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
            min-height: 120px;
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
            width: 100%; padding:
                12px; font-size:
                14px; color: var(--text-muted);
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
    </style>

    <div class="form-container">
        <div class="form-card">
            <div class="form-header">
                <h1>Создание вакансии</h1>
                <p>Заполните параметры, чтобы опубликовать позицию на JobSearch</p>
            </div>
            <form action="/vacancies/create" method="POST">
                <#if _csrf??>
                    <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                </#if>
                <div class="form-group">
                    <label for="title">Название должности</label>
                    <@spring.formInput "vacancyDto.title" 'placeholder="Например: Java Разработчик (Middle)" required' />
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label for="description">Описание обязанностей и требований</label>
                    <@spring.formTextarea "vacancyDto.description" 'placeholder="Опишите стек технологий, задачи и условия работы..." required' />
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label for="city">Город</label>
                    <@spring.formInput "vacancyDto.city" 'placeholder="Например: Бишкек" required' />
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label>Предлагаемая заработная плата</label>
                    <div style="display: flex; gap: 10px;">
                        <@spring.formInput "vacancyDto.salaryFrom" 'type="number" placeholder="От" min="0" style="flex: 1;"' />
                        <@spring.formInput "vacancyDto.salaryTo" 'type="number" placeholder="До" min="0" style="flex: 1;"' />
                    </div>
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label>Требуемый опыт работы (в годах)</label>
                    <div style="display: flex; gap: 10px;">
                        <@spring.formInput "vacancyDto.expFrom" 'type="number" placeholder="От" min="0" style="flex: 1;"' />
                        <@spring.formInput "vacancyDto.expTo" 'type="number" placeholder="До" min="0" style="flex: 1;"' />
                    </div>
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label for="categoryId">Профессиональная сфера</label>
                    <select id="categoryId" name="categoryId" required>
                        <option value="" disabled selected>Выберите категорию...</option>
                        <option value="2">Java development</option>
                        <option value="3">Project management</option>
                    </select>
                </div>
                <button type="submit" class="btn-submit">Опубликовать вакансию</button>
                <a href="/profile" class="btn-cancel">Отмена</a>
            </form>
        </div>
    </div>
</@layout.layout>