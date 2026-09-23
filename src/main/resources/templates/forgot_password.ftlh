<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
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
            padding: 0;
        }
        .forgot-container {
            display: flex;
            align-items: center;
            justify-content: center;
            min-height: 100vh;
            padding: 20px;
            box-sizing: border-box;
        }
        .forgot-card {
            background-color: var(--card-bg);
            border: 1px solid var(--border-color);
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.05);
            width: 100%;
            max-width: 400px;
            padding: 40px 30px;
            box-sizing: border-box;
        }
        .forgot-header {
            text-align: center;
            margin-bottom: 25px;
        }
        .forgot-header h1 {
            font-size: 24px;
            font-weight: 700;
            margin: 0 0 8px 0;
            color: var(--accent-color);
        }
        .forgot-header p {
            font-size: 14px;
            color: var(--text-muted);
            margin: 0;
            line-height: 1.4;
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
        .btn-submit {
            width: 100%;
            padding: 12px;
            font-size: 16px;
            font-weight: 600;
            color: #ffffff;
            background-color: var(--accent-color);
            border: none;
            border-radius: 6px;
            cursor: pointer;
            transition: background-color 0.2s;
            margin-top: 5px;
        }
        .btn-submit:hover {
            background-color: var(--accent-hover);
        }
        .forgot-footer {
            text-align: center;
            margin-top: 25px;
            font-size: 14px;
        }
        .forgot-footer a {
            color: var(--text-muted);
            text-decoration: none;
            font-weight: 600;
            transition: color 0.2s;
        }
        .forgot-footer a:hover {
            color: var(--accent-color);
            text-decoration: underline;
        }
        .status-message {
            background-color: rgba(40, 167, 69, 0.1);
            color: #28a745;
            border: 1px solid rgba(40, 167, 69, 0.2);
            border-radius: 6px;
            padding: 12px;
            font-size: 14px;
            margin-bottom: 20px;
            text-align: center;
            font-weight: 500;
        }
        .error-message {
            background-color: rgba(234, 67, 53, 0.1);
            color: #ea4335;
            border: 1px solid rgba(234, 67, 53, 0.2);
            border-radius: 6px;
            padding: 12px;
            font-size: 14px;
            margin-bottom: 20px;
            text-align: center;
        }
    </style>

    <div class="forgot-container">
        <div class="forgot-card">
            <div class="forgot-header">
                <h1><@spring.message "pwd.forgot.title"/></h1>
                <p><@spring.message "pwd.forgot.subtitle"/></p>
            </div>
            <#if message??>
                <div class="status-message">
                    ${message}
                </div>
            </#if>
            <#if error??>
                <div class="error-message">
                    ${error}
                </div>
            </#if>
            <form action="/auth/forgot_password" method="post">
                <#if _csrf??>
                    <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                </#if>
                <div class="form-group">
                    <label for="email"><@spring.message "pwd.forgot.label.email"/></label>
                    <input type="email" id="email" name="email"
                           placeholder="${springMacroRequestContext.getMessage
                           ('pwd.forgot.placeholder.email')}" required autocomplete="email">
                </div>
                <button type="submit" class="btn-submit"><@spring.message "pwd.forgot.btn.submit"/></button>
            </form>
            <div class="forgot-footer">
                <a href="/auth/login"><@spring.message "pwd.forgot.link.back"/></a>
            </div>
        </div>
    </div>
</@layout.layout>