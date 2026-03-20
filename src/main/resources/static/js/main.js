// Esperamos a que el HTML cargue completamente
document.addEventListener("DOMContentLoaded", () => {

    const modal = document.getElementById("loginModal");
    const btnLogin = document.querySelector(".btn-login"); // Tu botón del header
    const btnCerrar = document.querySelector(".cerrar-login"); // La X

    // 1. Al hacer clic en "Login", mostramos el modal (cambiando display de 'none' a 'flex')
    btnLogin.addEventListener("click", () => {
        modal.style.display = "flex";
    });

    // 2. Al hacer clic en la "X", lo ocultamos
    btnCerrar.addEventListener("click", () => {
        modal.style.display = "none";
    });

    // 3. Pro-Tip: Si el usuario hace clic fuera de la caja blanca (en el fondo oscuro), también se cierra
    window.addEventListener("click", (event) => {
        if (event.target === modal) {
            modal.style.display = "none";
        }
    });
});