const toast = Swal.mixin({
    toast: true,
    position: 'top',
    showConfirmButton: false,
    timer: 3000,
    timerProgressBar: true,
    didOpen: (toast) => {
        toast.addEventListener('mouseenter', Swal.stopTimer);
        toast.addEventListener('mouseleave', Swal.resumeTimer);
    }
});

function showSuccessAlert(message) {
    toast.fire({
        icon: 'success',
        title: message
    });
}

function showErrorAlert(message) {
    toast.fire({
        icon: 'error',
        title: message
    });
}

function showWarningAlert(message) {
    toast.fire({
        icon: 'warning',
        title: message
    });
}

function showInfoAlert(message) {
    toast.fire({
        icon: 'info',
        title: message
    });
}
