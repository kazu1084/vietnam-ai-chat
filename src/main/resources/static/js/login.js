document.getElementById("login-form").addEventListener("submit", async (e) => {
    e.preventDefault();

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    try {
        const res = await fetch("/api/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email, password })
        });

        if (!res.ok) throw new Error("ログイン失敗");

        const data = await res.json();
        sessionStorage.setItem("token", data.token);
        window.location.href = "/home";
    } catch (err) {
        alert(err.message);
    }
});