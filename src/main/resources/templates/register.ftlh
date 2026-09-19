<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">
            <div class="card shadow-sm border-0 rounded-3 p-4 bg-light">
                <div class="card-body">
                    <h3 class="card-title fw-bold text-center mb-4">Регистрация в JobSearch</h3>

                    <form action="/auth/register" method="POST">

                        <div class="mb-4 text-center">
                            <label class="form-label fw-semibold d-block mb-3">Кто вы?</label>
                            <div class="btn-group w-100" role="group">
                                <input type="radio" class="btn-check" name="accountType" id="applicantRadio" value="APPLICANT" checked>
                                <label class="btn btn-outline-primary py-2 fw-semibold" for="applicantRadio">🔍 Соискатель</label>
                                <input type="radio" class="btn-check" name="accountType" id="employerRadio" value="EMPLOYER">
                                <label class="btn btn-outline-primary py-2 fw-semibold" for="employerRadio">💼 Работодатель</label>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label for="name" class="form-label small fw-semibold text-secondary">Имя / Название компании</label>
                            <input type="text" class="form-control px-3" id="name" name="name" required placeholder="Введите имя или название">
                        </div>

                        <div class="mb-3" id="surnameBlock">
                            <label for="surname" class="form-label small fw-semibold text-secondary">Фамилия</label>
                            <input type="text" class="form-control px-3" id="surname" name="surname" value="Company" required placeholder="Введите вашу фамилию">
                        </div>

                        <div class="mb-3">
                            <label for="age" class="form-label small fw-semibold text-secondary">Возраст</label>
                            <input type="number" class="form-control px-3" id="age" name="age" value="25" required min="14" max="100">
                        </div>

                        <div class="mb-3">
                            <label for="email" class="form-label small fw-semibold text-secondary">Электронная почта</label>
                            <input type="email" class="form-control px-3" id="email" name="email" required placeholder="example@gmail.com">
                        </div>

                        <div class="mb-3">
                            <label for="phone" class="form-label small fw-semibold text-secondary">Номер телефона</label>
                            <input type="tel" class="form-control px-3" id="phone" name="phone" required placeholder="+996555123456">
                        </div>

                        <div class="mb-3">
                            <label for="password" class="form-label small fw-semibold text-secondary">Пароль</label>
                            <input type="password" class="form-control px-3" id="password" name="password" required placeholder="G123456Wq">
                        </div>

                        <div class="mb-4">
                            <label for="avatarUrl" class="form-label small fw-semibold text-secondary">Ссылка на аватар</label>
                            <input type="url" class="form-control px-3" id="avatarUrl" name="avatarUrl" value="https://example.com" required>
                        </div>

                        <button type="submit" class="btn btn-primary w-100 py-2.5 fw-bold shadow-sm mt-2">Зарегистрироваться</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</@layout.layout>