<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="container text-center py-5">
        <div class="p-5 mb-4 bg-light rounded-3 border">
            <div class="container-fluid py-5">
                <h1 class="display-5 fw-bold mb-3">Добро пожаловать в JobSearch!</h1>
                <p class="col-md-8 mx-auto fs-5 text-muted mb-5">
                    Здесь вы можете зарегистрироваться как соискатель или работодатель, создавать вакансии и размещать свои резюме
                </p>

                <div class="d-grid gap-3 d-sm-flex justify-content-sm-center">
                    <a href="/auth/register" class="btn btn-primary btn-lg px-4 gap-3">Регистрация</a>
                    <a href="/auth/login" class="btn btn-outline-secondary btn-lg px-4">Войти в аккаунт</a>
                </div>
            </div>
        </div>
    </div>
</@layout.layout>
