
const logoutBtn = document.querySelector('.Logout');


logoutBtn.addEventListener('click', () => {
 
  const confirmLogout = confirm("Are you sure you want to logout?");

  if (confirmLogout) {
    
    sessionStorage.clear();
    localStorage.clear();

    window.location.href = "login.html"; 
  }
});