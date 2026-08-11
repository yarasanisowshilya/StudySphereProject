document.addEventListener("DOMContentLoaded", () => {

    const loginContainer = document.getElementById("loginContainer");
    const highlightContainer = document.getElementById("highlightContainer");

    const emailInput = document.getElementById("email");
    const passwordInput = document.getElementById("password");

    const loginBtn = document.getElementById("loginBtn");
    const saveBtn = document.getElementById("saveBtn");
    const viewBtn = document.getElementById("viewBtn");
    const logoutBtn = document.getElementById("logoutBtn");
    const registerContainer = document.getElementById("registerContainer");

const registerName = document.getElementById("registerName");
const registerEmail = document.getElementById("registerEmail");
const registerPassword = document.getElementById("registerPassword");

const registerBtn = document.getElementById("registerBtn");

const registerMessage = document.getElementById("registerMessage");

const showRegister = document.getElementById("showRegister");
const showLogin = document.getElementById("showLogin");
  const loginMessage = document.getElementById("loginMessage");

const forgotPasswordContainer = document.getElementById("forgotPasswordContainer");

const showForgotPassword = document.getElementById("showForgotPassword");

const backToLogin = document.getElementById("backToLogin");

const forgotEmail = document.getElementById("forgotEmail");

const sendResetLinkBtn = document.getElementById("sendResetLinkBtn");

const forgotMessage = document.getElementById("forgotMessage");
const exportPdfBtn = document.getElementById("exportPdfBtn");
const exportWordBtn = document.getElementById("exportWordBtn");

exportPdfBtn.addEventListener("click", async () => {

    const { token } = await chrome.storage.local.get("token");

    const response = await fetch(
        "http://localhost:8081/api/highlights/export/pdf",
        {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token
            }
        }
    );

    if (!response.ok) {
        alert("Failed to export PDF");
        return;
    }

    const blob = await response.blob();

    const url = URL.createObjectURL(blob);

    chrome.downloads.download({
        url: url,
        filename: "highlights.pdf",
        saveAs: true
    });
});
exportWordBtn.addEventListener("click", async () => {

    const { token } = await chrome.storage.local.get("token");

    const response = await fetch(
        "http://localhost:8081/api/highlights/export/word",
        {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token
            }
        }
    );

    if (!response.ok) {
        alert("Failed to export Word document");
        return;
    }

    const blob = await response.blob();

    const url = URL.createObjectURL(blob);

    chrome.downloads.download({
        url: url,
        filename: "highlights.docx",
        saveAs: true
    });
});

showRegister.addEventListener("click", () => {

    loginContainer.style.display = "none";
    registerContainer.style.display = "block";

});

showLogin.addEventListener("click", () => {

    registerContainer.style.display = "none";
    loginContainer.style.display = "block";

});

showForgotPassword.addEventListener("click", () => {

    loginContainer.style.display = "none";
    registerContainer.style.display = "none";
    forgotPasswordContainer.style.display = "block";

});

backToLogin.addEventListener("click", () => {

    forgotPasswordContainer.style.display = "none";
    loginContainer.style.display = "block";

});

  

    // Check if already logged in
    chrome.storage.local.get("token", (result) => {

        if (result.token) {

            loginContainer.style.display = "none";
            highlightContainer.style.display = "block";

            loadSelectedText();

        }

    });

    // Login
    loginBtn.addEventListener("click", async () => {

        const email = emailInput.value;
        const password = passwordInput.value;

        try {

            const response = await fetch("http://localhost:8081/api/auth/login", {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify({
                    email: email,
                    password: password
                })

            });

            if (!response.ok) {

                loginMessage.innerText = "Invalid Email or Password";
                return;

            }

            const data = await response.json();

            chrome.storage.local.set({

                token: data.token

            }, () => {

                loginContainer.style.display = "none";
                highlightContainer.style.display = "block";

                loadSelectedText();

            });

        }

        catch (error) {

            console.error(error);
            loginMessage.innerText = "Cannot connect to backend";

        }

    });

    registerBtn.addEventListener("click", async () => {

    const name = registerName.value.trim();
    const email = registerEmail.value.trim();
    const password = registerPassword.value.trim();

    try {

        const response = await fetch("http://localhost:8081/api/auth/register", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                name: name,
                email: email,
                password: password
            })

        });

        if (!response.ok) {

            const error = await response.text();
            registerMessage.innerText = error;
            return;

        }

        alert("Registration Successful!");

        registerName.value = "";
        registerEmail.value = "";
        registerPassword.value = "";

        registerContainer.style.display = "none";
        loginContainer.style.display = "block";

    }
    catch (error) {

        console.error(error);
        registerMessage.innerText = "Cannot connect to backend.";

    }

});

sendResetLinkBtn.addEventListener("click", async () => {

    const email = forgotEmail.value.trim();

    if (email === "") {

        forgotMessage.innerText = "Please enter your email.";
        return;

    }

    try {

        const response = await fetch(
            "http://localhost:8081/api/auth/forgot-password",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    email: email
                })
            }
        );

        if (response.ok) {

            forgotMessage.innerText =
                "Password reset link sent successfully.";

        } else {

            const error = await response.text();
            forgotMessage.innerText = error;

        }

    }
    catch (error) {

        console.error(error);

        forgotMessage.innerText =
            "Cannot connect to backend.";

    }

});
    // Save Highlight

    saveBtn.addEventListener("click", saveHighlight);


    viewBtn.addEventListener("click", loadHighlights);


    // Logout
    logoutBtn.addEventListener("click", logout);

});


// Load highlighted text from current webpage
function loadSelectedText() {

    chrome.tabs.query(
        {
            active: true,
            currentWindow: true
        },
        (tabs) => {

            chrome.tabs.sendMessage(
                tabs[0].id,
                {
                    action: "GET_PAGE_DATA"
                },
                (response) => {

                    if (chrome.runtime.lastError) {

                        console.error(chrome.runtime.lastError.message);
                        return;

                    }

                    if (response) {

                        document.getElementById("selectedText").value =
                            response.highlightedText;

                    }

                }
            );

        }
    );

}


// Save Highlight to Backend
function saveHighlight() {

    chrome.storage.local.get("token", (result) => {

        const token = result.token;

        chrome.tabs.query(
            {
                active: true,
                currentWindow: true
            },
            (tabs) => {

                chrome.tabs.sendMessage(
                    tabs[0].id,
                    {
                        action: "GET_PAGE_DATA"
                    },
                    async (response) => {

                        if (!response) {

                            alert("No highlighted text found.");
                            return;

                        }

                        try {

                            const apiResponse = await fetch("http://localhost:8081/api/highlights", {

                                method: "POST",

                                headers: {

                                    "Content-Type": "application/json",
                                    "Authorization": "Bearer " + token

                                },

                                body: JSON.stringify({

                                    highlightedText: response.highlightedText,
                                    pageTitle: response.pageTitle,
                                    pageUrl: response.pageUrl

                                })

                            });

                            if (apiResponse.ok) {

                                alert("Highlight saved successfully!");

                            }
                            else {

                                const error = await apiResponse.text();
                                console.log(error);

                                alert("Failed to save highlight.");

                            }

                        }

                        catch (error) {

                            console.error(error);

                            alert("Cannot connect to backend.");

                        }

                    }
                );

            }
        );

    });

}
async function loadHighlights() {

    chrome.storage.local.get("token", async (result) => {

        const token = result.token;

        try {

            const response = await fetch("http://localhost:8081/api/highlights", {

                method: "GET",

                headers: {
                    "Authorization": "Bearer " + token
                }

            });

            if (!response.ok) {

                alert("Unable to load highlights");
                return;

            }

            const highlights = await response.json();

            const list = document.getElementById("highlightsList");

            list.innerHTML = "";

            if (highlights.length === 0) {

                list.innerHTML = "<p>No highlights found.</p>";
                return;

            }

            highlights.forEach(highlight => {

  list.innerHTML += `
<div class="highlight-card">
    <p><strong>Text:</strong> ${highlight.highlightedText}</p>
    <p><strong>Title:</strong> ${highlight.pageTitle}</p>

    <a href="${highlight.pageUrl}" target="_blank">Open Page</a>

    <br><br>

    <button class="delete-btn" data-id="${highlight.id}">
        Delete
    </button>

</div>
`;
            });
            document.querySelectorAll(".delete-btn").forEach(button => {

    button.addEventListener("click", () => {

        const id = button.dataset.id;

        deleteHighlight(id);

    });

});

        }

        catch (error) {

            console.error(error);
            alert("Cannot connect to backend");

        }

    });

}

async function deleteHighlight(id) {

    chrome.storage.local.get("token", async (result) => {

        try {

            const response = await fetch(
                `http://localhost:8081/api/highlights/${id}`,
                {
                    method: "DELETE",
                    headers: {
                        "Authorization": "Bearer " + result.token
                    }
                }
            );

            if (response.ok) {

                alert("Highlight deleted successfully.");

                loadHighlights();

            } else {

                alert("Unable to delete highlight.");

            }

        } catch (error) {

            console.error(error);

            alert("Cannot connect to backend.");

        }

    });

}

// Logout
function logout() {

    chrome.storage.local.remove("token", () => {

        document.getElementById("loginContainer").style.display = "block";
        document.getElementById("highlightContainer").style.display = "none";

        document.getElementById("email").value = "";
        document.getElementById("password").value = "";
        document.getElementById("selectedText").value = "";

        alert("Logged out successfully");

    });

}