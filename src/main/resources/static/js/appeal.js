
document.getElementById("verifyAwardBtn").addEventListener("click", async function () {

    const awardNumber = document.getElementById("eicAwardNumber").value.trim();
    const verifyMessage = document.getElementById("verifyMessage");

    if (!awardNumber) {
        verifyMessage.textContent = "Please enter an EIC Award Number.";
        return;
    }

    try {
        verifyMessage.textContent = "Requesting token and verifying award with EIC...";

        const response = await fetch(
            "/api/appeal/verify-award?awardNumber=" + encodeURIComponent(awardNumber),
            {
                method: "GET"
            }
        );

        if (!response.ok) {
            throw new Error("Verification failed. HTTP " + response.status);
        }

        const data = await response.json();

        document.getElementById("displayAwardNumber").textContent = data.awardNumber;

        document.getElementById("displayCaseNumber").textContent = data.caseNumber;

        document.getElementById("displayFirstParty").textContent = data.firstParty;

        document.getElementById("displayOppParty").textContent = data.oppParty;

        verifyMessage.textContent = "Award successfully verified with EIC.";

        document.getElementById("registerAppealBtn").disabled = false;

        console.log("Award verification successful:", data);

    } catch (error) {
        verifyMessage.textContent = error.message;
        console.error(error);
    }
});

document.getElementById("registerAppealBtn").addEventListener("click", async function () {

    const awardNumber = document.getElementById("eicAwardNumber").value.trim();

    const highCourtCaseNumber = document.getElementById("highCourtCaseNumber").value.trim();

    const registerMessage = document.getElementById("registerMessage");

    if (!awardNumber || !highCourtCaseNumber) {
        registerMessage.textContent = "Please complete all required fields.";
        return;
    }

    try {
        registerMessage.textContent = "Registering appeal...";

        const response = await fetch("/api/appeal/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                eicAwardNumber: awardNumber,
                highCourtCaseNumber: highCourtCaseNumber
            })
        });

        if (!response.ok) {
            throw new Error("Registration failed. HTTP " + response.status);
        }

        const data = await response.json();

        registerMessage.textContent =
            "Appeal successfully registered! EHC Appeal ID: " + data.appealId;

    } catch (error) {
        registerMessage.textContent = error.message;
        console.error(error);
    }
});

