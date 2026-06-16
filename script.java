// The destination Google Search URL
const targetUrl = "https://www.google.com/search?q=the+peanut+the+animated+series";

// 1. Make the "Read more" link work
document.getElementById("readMoreBtn").addEventListener("click", function(event) {
    event.preventDefault(); // Prevents the page from jumping
    window.open(targetUrl, "_blank");
});

// 2. Make the "view More" button work
document.getElementById("viewMoreBtn").addEventListener("click", function() {
    window.open(targetUrl, "_blank");
});

// 3. Make all other decorative elements (tickets, tags, links) clickable
const interactiveElements = document.querySelectorAll(".dynamic-link");
interactiveElements.forEach(element => {
    element.addEventListener("click", function() {
        window.open(targetUrl, "_blank");
    });
});

