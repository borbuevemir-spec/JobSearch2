<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container py-4" style="max-width: 650px;">
        <div class="card shadow-sm border-1 rounded-3">
            <div class="card-header bg-light py-3 border-bottom d-flex justify-content-between align-items-center">
                <h4 class="fw-bold text-primary m-0">
                    <@spring.message "chat.title"/>
                </h4>
                <#if user.accountType == "EMPLOYER">
                    <a href="/responses/company" class="btn btn-outline-secondary btn-sm">
                        <@spring.message "vacancy.details.btn.back"/>
                    </a>
                <#else>
                    <a href="/responses/applicant" class="btn btn-outline-secondary btn-sm">
                        <@spring.message "responses.applicant.btn.back"/>
                    </a>
                </#if>
            </div>
            <div class="card-body p-4 bg-light" style="height: 400px; overflow-y: auto;">
                <div class="d-flex flex-column gap-3 w-100">
                    <#if chatMessages?? && (chatMessages?size > 0)>
                        <#list chatMessages as msg>
                            <#assign isMyMessage = (msg.sender.id == user.id)>
                            <div class="d-flex ${isMyMessage?string('justify-content-end', 'justify-content-start')}">
                                <div class="p-3 rounded-3 shadow-sm ${isMyMessage?string('bg-primary text-white', 'bg-white text-dark')}" style="max-width: 75%; font-size: 1rem;">
                                    <p class="m-0">${msg.content}</p>
                                </div>
                            </div>
                        </#list>
                    <#else>
                        <p class="text-muted text-center my-auto">
                            <@spring.message "chat.no_messages"/>
                        </p>
                    </#if>
                </div>
            </div>
            <div class="card-footer bg-white p-3 border-top">
                <form action="/responses/${response.id}/chat/send" method="POST" class="m-0 d-flex gap-2">
                    <#if _csrf??>
                        <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                    </#if>
                    <input type="text" name="text" class="form-control form-control-sm" placeholder="<@spring.message 'chat.placeholder'/>" required autocomplete="off">
                    <button type="submit" class="btn btn-success btn-sm px-4 fw-bold shadow-sm">
                        <@spring.message "chat.btn.send"/>
                    </button>
                </form>
            </div>
        </div>
    </div>
</@layout.layout>