
document.addEventListener("DOMContentLoaded", function () {

    // Movie language filter
    const languageFilter = document.getElementById("languageFilter");

    if (languageFilter) {
        languageFilter.addEventListener("change", function () {
            const selectedLanguage = this.value;

            document.querySelectorAll(".movie-card").forEach(function (card) {
                const movieLanguage = card.dataset.language;

                card.style.display =
                    selectedLanguage === "All" ||
                    movieLanguage === selectedLanguage
                        ? ""
                        : "none";
            });
        });
    }

    // Show time selection
    const timeButtons = document.querySelectorAll(".time-btn");

    timeButtons.forEach(function (button) {
        button.addEventListener("click", function () {
            timeButtons.forEach(btn => btn.classList.remove("selected"));
            this.classList.add("selected");
        });
    });

    // Seat selection
    const seatMap = document.getElementById("seatMap");

    if (seatMap) {
        const bookedSeats = [
            "A3", "A4", "B5", "C7", "D2", "D3",
            "E8", "F9"
        ];

        const selectedSeats = [];

        const selectedSeatsDisplay =
            document.getElementById("selectedSeats");

        const totalAmountDisplay =
            document.getElementById("totalAmount");

        const seatsInput = document.getElementById("seatsInput");

        const ticketPrice = 220;

        const rows = ["A", "B", "C", "D", "E", "F"];

        rows.forEach(function (row) {
            for (let number = 1; number <= 10; number++) {

                const seatName = row + number;
                const seat = document.createElement("button");

                seat.type = "button";
                seat.textContent = seatName;
                seat.classList.add("seat");

                if (bookedSeats.includes(seatName)) {
                    seat.classList.add("booked-seat");
                    seat.disabled = true;
                }

                seat.addEventListener("click", function () {

                    const index = selectedSeats.indexOf(seatName);

                    if (index !== -1) {
                        selectedSeats.splice(index, 1);
                        seat.classList.remove("selected-seat");
                    } else {
                        if (selectedSeats.length >= 10) {
                            alert("You can select maximum 10 seats.");
                            return;
                        }

                        selectedSeats.push(seatName);
                        seat.classList.add("selected-seat");
                    }

                    selectedSeatsDisplay.textContent =
                        selectedSeats.length
                            ? selectedSeats.join(", ")
                            : "None";

                    totalAmountDisplay.textContent =
                        "₹" + (selectedSeats.length * ticketPrice);

                    seatsInput.value = selectedSeats.join(",");
                });

                seatMap.appendChild(seat);
            }
        });
    }

    // Booking form
    const bookingForm = document.getElementById("bookingForm");

    if (bookingForm) {
        bookingForm.addEventListener("submit", function (event) {

            const selected = document.getElementById("seatsInput").value;

            if (!selected) {
                event.preventDefault();
                alert("Please select at least one seat.");
                return;
            }

            document.getElementById("theatreInput").value =
                document.getElementById("theatre").value;

            const selectedTime =
                document.querySelector(".time-btn.selected");

            document.getElementById("showTimeInput").value =
                selectedTime ? selectedTime.textContent : "10:30 AM";
        });
    }

});
