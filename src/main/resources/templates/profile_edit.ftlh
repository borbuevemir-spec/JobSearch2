<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">
            <div class="card shadow-sm border-0 rounded-3 p-4 bg-light">
                <div class="card-body">
                    <h3 class="card-title fw-bold text-center mb-4">
                        <@spring.message "profile.edit.title"/>
                    </h3>
                    <#if bindingResult?? && bindingResult.hasErrors()>
                        <div class="alert alert-danger small py-2">
                            <ul class="mb-0">
                                <#list bindingResult.allErrors as error>
                                    <li>${error.defaultMessage}</li>
                                </#list>
                            </ul>
                        </div>
                    </#if>
                    <form action="/profile/edit" method="POST" enctype="multipart/form-data">
                        <#if _csrf??>
                            <input type="hidden" name="${(_csrf.parameterName)!'_csrf'}" value="${(_csrf.token)!''}" />
                        </#if>
                        <input type="hidden" name="id" value="${(user.id)!'0'}">
                        <input type="hidden" name="accountType" value="${(user.accountType?string)!''}">
                        <input type="hidden" name="password" value="${user.password!''}">
                        <div class="mb-3">
                            <label for="name" class="form-label small fw-semibold text-secondary">
                                <#if ((user.accountType!'') == "EMPLOYER")>
                                    <@spring.message "profile.edit.label.company"/>
                                <#else>
                                    <@spring.message "profile.edit.label.name"/>
                                </#if>
                            </label>
                            <input type="text" class="form-control px-3" id="name" name="name" value="${user.name!''}" required>
                        </div>
                        <#if (user.accountType!'') != "EMPLOYER">
                            <div class="mb-3">
                                <label for="surname" class="form-label small fw-semibold text-secondary">
                                    <@spring.message "profile.edit.label.surname"/>
                                </label>
                                <input type="text" class="form-control px-3" id="surname" name="surname" value="${user.surname!''}" required>
                            </div>
                            <div class="mb-3">
                                <label for="age" class="form-label small fw-semibold text-secondary">
                                    <@spring.message "profile.edit.label.age"/>
                                </label>
                                <input type="number" class="form-control px-3" id="age" name="age" value="${user.age!''}">
                            </div>
                        <#else>
                            <input type="hidden" name="surname" value="Company">
                        </#if>
                        <div class="mb-3">
                            <label for="email" class="form-label small fw-semibold text-secondary">
                                <@spring.message "profile.edit.label.email"/>
                            </label>
                            <input type="email" class="form-control px-3 bg-white" id="email" name="email" value="${user.email!''}" readonly>
                        </div>
                        <div class="mb-3">
                            <label for="phone" class="form-label small fw-semibold text-secondary">
                                <@spring.message "profile.edit.label.phone"/>
                            </label>
                            <input type="tel" class="form-control px-3" id="phone" name="phone" value="${user.phone!''}" required>
                        </div>
                        <div class="mb-4">
                            <label for="avatarFile" class="form-label small fw-semibold text-secondary">
                                <@spring.message "profile.edit.label.avatar"/>
                            </label>
                            <input type="file" class="form-control px-3" id="avatarFile" name="avatarFile" accept="image/*">
                        </div>
                        <div class="d-flex gap-2">
                            <a href="/profile" class="btn btn-outline-secondary w-50 py-2 fw-semibold">
                                <@spring.message "profile.edit.btn.cancel"/>
                            </a>
                            <button type="submit" class="btn btn-success w-50 py-2 fw-bold shadow-sm">
                                <@spring.message "profile.edit.btn.save"/>
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</@layout.layout>