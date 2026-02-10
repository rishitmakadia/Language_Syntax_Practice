// Show login form in modal
function showLoginForm() {
    document.getElementById("modalOverlay").style.display = "flex"; // Show modal
    document.getElementById("LoginForm").style.display = "block";   // Show login form
    document.getElementById("SignupForm").style.display = "none";   // Hide sign-up form
}

// Show sign-up form in modal
function showSignUpForm() {
    document.getElementById("modalOverlay").style.display = "flex"; // Show modal
    document.getElementById("LoginForm").style.display = "none";    // Hide login form
    document.getElementById("SignupForm").style.display = "block";  // Show sign-up form
}

// Hide the modal
function hideModal() {
    document.getElementById("modalOverlay").style.display = "none"; // Hide modal
}
