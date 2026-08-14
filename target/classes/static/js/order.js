const form = document.querySelector("#orderForm");
const message = document.querySelector("#orderMessage");

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    message.className = "form-message";
    message.textContent = "Submitting your order...";

    const formData = new FormData(form);
    const order = Object.fromEntries(formData.entries());
    order.quantity = Number(order.quantity);

    try {
        const response = await fetch("/api/orders", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(order)
        });

        if (!response.ok) {
            throw new Error("Order request failed");
        }

        const savedOrder = await response.json();
        message.classList.add("success");
        message.textContent = `Order received. Your order number is ${savedOrder.id}.`;
        form.reset();
    } catch (error) {
        message.classList.add("error");
        message.textContent = "Could not submit order. Please check MySQL and try again.";
    }
});
