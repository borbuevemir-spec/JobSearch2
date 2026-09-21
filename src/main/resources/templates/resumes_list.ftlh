<#import "./layout.ftlh" as layout>
<@layout.layout>
    <div class="container py-4">
        <h2 class="fw-bold mb-4">База резюме соискателей (Для работодателей)</h2>
        <div class="row row-cols-1 g-3">
            <#list resumes as resume>
                <div class="col">
                    <div class="card shadow-sm p-3 border-left-danger" style="border-left: 4px solid #dc3545;">
                        <div class="card-body">
                            <h4 class="card-title fw-bold text-danger">${resume.title}</h4>
                            <p class="text-muted mb-2">Местоположение: ${resume.city!"Не указано"}</p>
                            <p class="card-text">${resume.description}</p>
                            <h5 class="fw-bold text-secondary">Ожидаемый доход: от ${resume.salaryFrom!0} до ${resume.salaryTo!0} сом</h5>
                        </div>
                        <div class="card-footer bg-white border-0">
                            <a href="/resumes/${resume.id}" class="btn btn-outline-danger btn-sm px-4">Открыть контакты</a>
                        </div>
                    </div>
                </div>
            <#else>
                <div class="alert alert-info text-center">В базе пока нет опубликованных резюме.</div>
            </#list>
        </div>
    </div>
</@layout.layout>
