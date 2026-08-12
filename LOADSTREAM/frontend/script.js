document.addEventListener("DOMContentLoaded", () => {
    // 1. UPDATE USERNAME DISPLAY
    // Get from storage or default to shantanu, then force small letters
    const storedUsername = localStorage.getItem("username") || "shantanu";
    const username = storedUsername.toLowerCase();
    
    // Inject into the sidebar span
    const displaySpan = document.getElementById("display-username");
    if (displaySpan) {
        displaySpan.innerText = username;
    }

    // 2. LOGOUT LOGIC
    const logoutBtn = document.getElementById("logoutBtn");
    if (logoutBtn) {
        logoutBtn.onclick = () => {
            localStorage.removeItem("username");
            window.location.href = "login.html";
        };
    }

    // 3. BOOKING BUTTONS LOGIC
    const bookButtons = document.querySelectorAll(".bookbtn");

    bookButtons.forEach(btn => {
        btn.onclick = async () => {
            const row = btn.closest("tr");
            const loadType = btn.getAttribute("data-load");
            const origin = row.cells[1].innerText.trim();
            const destination = row.cells[2].innerText.trim();
            const price = row.cells[3].innerText.trim();

            // Prepare API request for Spring Boot
            const bookingRequest = {
                username: username,
                email: `${username}@loadstream.com`,
                role: "BOOKER_" + loadType.toUpperCase()
            };

            // Order Object for Local Storage
            const orderData = {
                id: "ORD" + Math.floor(Math.random() * 1000),
                loadId: "LD" + Math.floor(Math.random() * 500),
                type: loadType,
                source: origin,
                destination: destination,
                price: price,
                status: "Processing"
            };

            try {
                // Fetch call to your Spring Boot Backend
                const response = await fetch('/api/signup', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(bookingRequest)
                });

                // Save locally regardless of server status for demo purposes
                saveOrderLocally(orderData);
                
                if (response.ok) {
                    alert(`✅ Success! ${loadType} load from ${origin} synced to server.`);
                } else {
                    alert(`📦 Saved! ${loadType} load from ${origin} added to My Orders.`);
                }

                updateButtonToBooked(btn);

            } catch (error) {
                // If backend is not running
                console.warn("Backend offline, saving locally...");
                orderData.status = "Local Save";
                saveOrderLocally(orderData);
                
                alert("Booked locally! (Backend connection skipped)");
                updateButtonToBooked(btn);
            }
        };
    });

    // --- Helper Functions ---

    function saveOrderLocally(order) {
        let orders = JSON.parse(localStorage.getItem("myOrders")) || [];
        orders.push(order);
        localStorage.setItem("myOrders", JSON.stringify(orders));
    }

    function updateButtonToBooked(btn) {
        btn.innerText = "Booked";
        btn.classList.replace("btn-primary", "btn-success");
        btn.disabled = true;
    }
});