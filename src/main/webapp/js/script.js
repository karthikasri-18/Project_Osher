// script.js

document.addEventListener("DOMContentLoaded", function () {
    // Basic client-side validation logic
    const forms = document.querySelectorAll("form.validate-form");

    forms.forEach(form => {
        form.addEventListener("submit", function (event) {
            let isValid = true;
            const requiredFields = form.querySelectorAll("[required]");

            requiredFields.forEach(field => {
                if (!field.value.trim()) {
                    isValid = false;
                    field.classList.add("error-field");
                } else {
                    field.classList.remove("error-field");
                }
            });

            if (!isValid) {
                event.preventDefault();
                alert("Please fill in all required fields.");
            }
        });
    });
});
