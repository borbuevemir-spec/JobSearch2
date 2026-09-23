<#import "/spring.ftl" as spring>
<#import "./layout.ftlh" as layout>

<@layout.layout>
    <div class="text-center">
        <h2><@spring.message "message.page.title"/></h2>
        <p class="text-warning">${message}</p>
    </div>
</@layout.layout>