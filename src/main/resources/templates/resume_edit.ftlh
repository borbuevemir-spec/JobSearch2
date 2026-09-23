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
            --accent-color: #28a745;
            --accent-hover: #218838;
            --border-color: #e1e4e8;
            --input-focus: rgba(40, 167, 69, 0.25);
        }

        @media (prefers-color-scheme: dark) {
            :root {
                --bg-primary: #121212;
                --card-bg: #1e1e1e;
                --text-main: #e1e4e8;
                --text-muted: #8b949e;
                --accent-color: #2ca58d;
                --accent-hover: #238470;
                --border-color: #30363d;
                --input-focus: rgba(44, 165, 141, 0.25);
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
        .form-group textarea {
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
        .form-group textarea:focus {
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
                <h1><@spring.message "resume.edit.title"/></h1>
                <p><@spring.message "resume.edit.subtitle"/></p>
            </div>
            <form action="" method="POST" novalidate>
                <#if _csrf??>
                    <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                </#if>
                <div class="form-group">
                    <label for="title"><@spring.message "resume.create.label.title"/></label>
                    <@spring.formInput "resumeDto.title"
                    'placeholder="${springMacroRequestContext.getMessage
                    (\"resume.create.ph.title\")}" required' />
                    <#if spring.status??><span class="error-text">
                        <@spring.showErrors "<br>" "error-text" /></span></#if>
                </div>
                <div class="form-group">
                    <label for="description"><@spring.message "resume.create.label.desc"/></label>
                    <@spring.formTextarea "resumeDto.description"
                    'placeholder="${springMacroRequestContext.getMessage
                    (\"resume.create.ph.desc\")}" required' />
                    <#if spring.status??><span class="error-text">
                        <@spring.showErrors "<br>" "error-text" /></span></#if>
                </div>
                <div class="form-group">
                    <label for="city"><@spring.message "resume.create.label.city"/></label>
                    <@spring.formInput "resumeDto.city"
                    'placeholder="${springMacroRequestContext.getMessage
                    (\"resume.create.ph.city\")}" required' />
                    <#if spring.status??><span class="error-text"><@spring.showErrors "<br>" "error-text" /></span></#if>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.salary"/></label>
                    <div style="display: flex; gap: 10px;">
                        <@spring.formInput "resumeDto.salaryFrom" 'type="number"
                        placeholder="${springMacroRequestContext.getMessage
                        (\"resume.create.ph.salary.from\")}" min="0" style="flex: 1;"' />
                        <@spring.formInput "resumeDto.salaryTo" 'type="number"
                        placeholder="${springMacroRequestContext.getMessage
                        (\"resume.create.ph.salary.to\")}" min="0" style="flex: 1;"' />
                    </div>
                    <#if spring.status??><span class="error-text"><@spring.showErrors "<br>" "error-text" /></span></#if>
                </div>

                <div class="form-header" style="margin-top: 40px; margin-bottom: 20px;">
                    <h2 style="font-size: 20px; font-weight: 700; margin: 0;
                    color: var(--accent-color);"><@spring.message "resume.create.sec.experience"/></h2>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.company"/></label>
                    <input type="text" name="experiences[0].companyName"
                           value="${(resumeDto.experiences[0].companyName)!''}"
                           placeholder="${springMacroRequestContext.getMessage('resume.create.ph.company')}"/>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.position"/></label>
                    <input type="text" name="experiences[0].position"
                           value="${(resumeDto.experiences[0].position)!''}"
                           placeholder="${springMacroRequestContext.getMessage('resume.create.ph.position')}" required/>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.resp"/></label>
                    <textarea name="experiences[0].responsibilities"
                              placeholder="${springMacroRequestContext.getMessage
                              ('resume.create.ph.resp')}">${(resumeDto.experiences[0].responsibilities)!''}</textarea>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.years"/></label>
                    <input type="number" name="experiences[0].years"
                           value="${(resumeDto.experiences[0].years)!''}"
                           placeholder="${springMacroRequestContext.getMessage
                           ('resume.create.ph.years')}" min="0"/>
                </div>

                <div class="form-header" style="margin-top: 40px; margin-bottom: 20px;">
                    <h2 style="font-size: 20px; font-weight: 700; margin: 0;
                    color: var(--accent-color);"><@spring.message "resume.create.sec.education"/></h2>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.inst"/></label>
                    <input type="text" name="educations[0].institution"
                           value="${(resumeDto.educations[0].institution)!''}"
                           placeholder="${springMacroRequestContext.getMessage
                           ('resume.create.ph.inst')}" required/>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.program"/></label>
                    <input type="text" name="educations[0].program"
                           value="${(resumeDto.educations[0].program)!''}"
                           placeholder="${springMacroRequestContext.getMessage
                           ('resume.create.ph.program')}" required/>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.degree"/></label>
                    <input type="text" name="educations[0].degree"
                           value="${(resumeDto.educations[0].degree)!''}"
                           placeholder="${springMacroRequestContext.getMessage
                           ('resume.create.ph.degree')}" required/>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.period"/></label>
                    <div style="display: flex; gap: 10px;">
                        <input type="date" name="educations[0].startDate"
                               value="${(resumeDto.educations[0].startDate)!''}"
                               required style="flex: 1;"/>
                        <input type="date" name="educations[0].endDate"
                               value="${(resumeDto.educations[0].endDate)!''}"
                               required style="flex: 1;"/>
                    </div>
                </div>

                <div class="form-group">
                    <label><@spring.message "resume.create.label.contact_type"/></label>
                    <select name="contacts[0].type.id" class="form-select" required>
                        <option value="1" ${( ((resumeDto.contacts[0].type.id)!0) == 1 )?string('selected', '')}>
                            <@spring.message "resume.create.contact.phone"/></option>
                        <option value="2" ${( ((resumeDto.contacts[0].type.id)!0) == 2 )?string('selected', '')}>
                            <@spring.message "resume.create.contact.telegram"/></option>
                        <option value="3" ${( ((resumeDto.contacts[0].type.id)!0) == 3 )?string('selected', '')}>
                            <@spring.message "resume.create.contact.email"/></option>
                    </select>
                </div>
                <div class="form-group">
                    <label><@spring.message "resume.create.label.contact_val"/></label>
                    <input type="text" name="contacts[0].contactValue"
                           value="${(resumeDto.contacts[0].contactValue)!''}"
                           placeholder="${springMacroRequestContext.getMessage
                           ('resume.create.ph.contact_val')}" required class="form-control"/>
                </div>

                <button type="submit" class="btn-submit"><@spring.message "resume.edit.btn.submit"/></button>
                <a href="/profile" class="btn-cancel"><@spring.message "resume.create.btn.cancel"/></a>
            </form>
        </div>
    </div>
</@layout.layout>