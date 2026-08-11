document.addEventListener("DOMContentLoaded", () => {

    const params = new URLSearchParams(window.location.search);

    const token = params.get("token");

    const newPassword = document.getElementById("newPassword");

    const resetBtn = document.getElementById("resetBtn");

    const message = document.getElementById("message");

    resetBtn.addEventListener("click", async () => {

        if (!token) {

            message.innerText = "Invalid reset link.";

            return;

        }

        if (newPassword.value.trim() === "") {

            message.innerText = "Please enter a password.";

            return;

        }

        try {

            const response = await fetch(

                "http://localhost:8081/api/auth/reset-password",

                {

                    method: "POST",

                    headers: {

                        "Content-Type":"application/json"

                    },

                    body: JSON.stringify({

                        token: token,

                        newPassword: newPassword.value

                    })

                }

            );

            if(response.ok){

                message.style.color="green";

                message.innerText="Password updated successfully.";

                setTimeout(() => {

                    window.location.href="/";

                },2000);

            }

            else{

                const error=await response.text();

                message.style.color="red";

                message.innerText=error;

            }

        }

        catch(error){

            console.error(error);

            message.style.color="red";

            message.innerText="Cannot connect to server.";

        }

    });

});