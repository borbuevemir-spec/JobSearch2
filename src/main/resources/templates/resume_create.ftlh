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
            margin: 0;
            padding: 0;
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
            max-width: 550px;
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
    </style>

    <div class="form-container">
        <div class="form-card">
            <div class="form-header">
                <h1>Создание резюме</h1>
                <p>Опишите ваши навыки и опыт, чтобы работодатели могли вас найти</p>
            </div>
            <form action="/resumes/create" method="POST">
                <div class="form-group">
                    <label for="title">Желаемая должность</label>
                    <@spring.formInput "resumeDto.title" 'placeholder="Например: Junior Java Developer" required' />
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label for="description">О себе (Ключевые навыки и достижения)</label>
                    <@spring.formTextarea "resumeDto.description" 'placeholder="Расскажите о своем опыте, стеке технологий и проектах..." required' />
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label for="city">Город проживания</label>
                    <@spring.formInput "resumeDto.city" 'placeholder="Например: Бишкек" required' />
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label>Желаемая заработная плата</label>
                    <div style="display: flex; gap: 10px;">
                        <@spring.formInput "resumeDto.salaryFrom" 'type="number" placeholder="От" min="0" style="flex: 1;"' />
                        <@spring.formInput "resumeDto.salaryTo" 'type="number" placeholder="До" min="0" style="flex: 1;"' />
                    </div>
                    <#if spring.status??><span class="error-text"><@spring.showErrors "" /></span></#if>
                </div>
                <div class="form-group">
                    <label for="categoryId">Профессиональная область</label>
                    <select id="categoryId" name="categoryId" required>
                        <option value="" disabled selected>Выберите категорию...</option>
                        <option value="1">IT / Программирование</option>
                        <option value="2">Маркетинг / Реклама</option>
                        <option value="3">Продажи / Работа с клиентами</option>
                        <option value="4">Управление персоналом (HR)</option>
                    </select>
                </div>
                <input type="hidden" name="contacts[0].type" value="EMAIL">
                <input type="hidden" name="contacts[0].value" value="test@test.com">
                <button type="submit" class="btn-submit">Опубликовать резюме</button>
                <a href="/profile" class="btn-cancel">Отмена</a>
            </form>
        </div>
    </div>
</@layout.layout>