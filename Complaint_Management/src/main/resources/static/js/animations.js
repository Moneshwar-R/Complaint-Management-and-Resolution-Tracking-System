// Modern UI Animations and Interactions
document.addEventListener('DOMContentLoaded', function() {
    
    // Add loading animation to forms
    const forms = document.querySelectorAll('form');
    forms.forEach(form => {
        form.addEventListener('submit', function(e) {
            const submitBtn = form.querySelector('button[type="submit"]');
            if (submitBtn) {
                const originalText = submitBtn.innerHTML;
                submitBtn.innerHTML = '<span class="loading-spinner me-2"></span>Processing...';
                submitBtn.disabled = true;
                
                // Re-enable after 3 seconds if form hasn't submitted
                setTimeout(() => {
                    if (submitBtn.disabled) {
                        submitBtn.innerHTML = originalText;
                        submitBtn.disabled = false;
                    }
                }, 3000);
            }
        });
    });
    
    // Add hover effects to cards (but not in modals)
    const cards = document.querySelectorAll('.card-modern:not(.modal .card-modern)');
    cards.forEach(card => {
        card.addEventListener('mouseenter', function() {
            this.style.transform = 'translateY(-8px)';
        });
        
        card.addEventListener('mouseleave', function() {
            this.style.transform = 'translateY(0)';
        });
    });
    
    // Add click animation to buttons
    const buttons = document.querySelectorAll('.btn-modern');
    buttons.forEach(button => {
        button.addEventListener('click', function(e) {
            const ripple = document.createElement('span');
            const rect = this.getBoundingClientRect();
            const size = Math.max(rect.width, rect.height);
            const x = e.clientX - rect.left - size / 2;
            const y = e.clientY - rect.top - size / 2;
            
            ripple.style.width = ripple.style.height = size + 'px';
            ripple.style.left = x + 'px';
            ripple.style.top = y + 'px';
            ripple.classList.add('ripple');
            
            this.appendChild(ripple);
            
            setTimeout(() => {
                ripple.remove();
            }, 600);
        });
    });
    
    // Add smooth scroll for anchor links
    const anchorLinks = document.querySelectorAll('a[href^="#"]');
    anchorLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            const target = document.querySelector(this.getAttribute('href'));
            if (target) {
                target.scrollIntoView({
                    behavior: 'smooth',
                    block: 'start'
                });
            }
        });
    });
    
    // Add fade-in animation for table rows
    const tableRows = document.querySelectorAll('tbody tr');
    tableRows.forEach((row, index) => {
        row.style.animationDelay = `${index * 0.1}s`;
    });
    
    // Add typing effect for alerts
    const alerts = document.querySelectorAll('.alert-modern');
    alerts.forEach(alert => {
        alert.style.opacity = '0';
        alert.style.transform = 'translateX(-20px)';
        
        setTimeout(() => {
            alert.style.transition = 'all 0.5s ease';
            alert.style.opacity = '1';
            alert.style.transform = 'translateX(0)';
        }, 100);
    });
    
    // Add progress bar animation for form fields (exclude modal forms)
    const formControls = document.querySelectorAll('.form-control-modern:not(.modal .form-control-modern)');
    formControls.forEach(control => {
        control.addEventListener('focus', function() {
            this.parentElement.classList.add('focused');
        });
        
        control.addEventListener('blur', function() {
            if (!this.value) {
                this.parentElement.classList.remove('focused');
            }
        });
        
        // Check if field has value on load
        if (control.value) {
            control.parentElement.classList.add('focused');
        }
    });
    
    // Ensure modal forms work properly
    const modalForms = document.querySelectorAll('.modal form');
    modalForms.forEach(form => {
        const inputs = form.querySelectorAll('input, select, textarea');
        inputs.forEach(input => {
            input.style.pointerEvents = 'auto';
            input.style.userSelect = 'auto';
            input.style.transform = 'none';
        });
    });
    
    // Add floating label effect
    const labels = document.querySelectorAll('.form-label-modern');
    labels.forEach(label => {
        const input = label.nextElementSibling;
        if (input && input.classList.contains('form-control-modern')) {
            input.addEventListener('focus', function() {
                label.style.transform = 'translateY(-10px) scale(0.9)';
                label.style.color = 'var(--primary-color)';
            });
            
            input.addEventListener('blur', function() {
                if (!this.value) {
                    label.style.transform = 'translateY(0) scale(1)';
                    label.style.color = 'var(--dark-color)';
                }
            });
        }
    });
    
    // Add counter animation for badges
    const badges = document.querySelectorAll('.badge-modern');
    badges.forEach(badge => {
        const text = badge.textContent;
        if (/^\d+$/.test(text)) {
            const finalNumber = parseInt(text);
            let currentNumber = 0;
            const increment = finalNumber / 20;
            
            const timer = setInterval(() => {
                currentNumber += increment;
                if (currentNumber >= finalNumber) {
                    badge.textContent = finalNumber;
                    clearInterval(timer);
                } else {
                    badge.textContent = Math.floor(currentNumber);
                }
            }, 50);
        }
    });
    
    // Add parallax effect to background
    window.addEventListener('scroll', function() {
        const scrolled = window.pageYOffset;
        const parallax = document.querySelector('body');
        const speed = scrolled * 0.5;
        
        if (parallax) {
            parallax.style.backgroundPosition = `center ${speed}px`;
        }
    });
    
    // Add auto-hide for success messages
    const successAlerts = document.querySelectorAll('.alert-success-modern');
    successAlerts.forEach(alert => {
        setTimeout(() => {
            alert.style.transition = 'all 0.5s ease';
            alert.style.opacity = '0';
            alert.style.transform = 'translateY(-20px)';
            
            setTimeout(() => {
                alert.remove();
            }, 500);
        }, 5000);
    });
});

// Add CSS for ripple effect
const style = document.createElement('style');
style.textContent = `
    .btn-modern {
        position: relative;
        overflow: hidden;
    }
    
    .ripple {
        position: absolute;
        border-radius: 50%;
        background: rgba(255, 255, 255, 0.6);
        transform: scale(0);
        animation: ripple-animation 0.6s linear;
        pointer-events: none;
    }
    
    @keyframes ripple-animation {
        to {
            transform: scale(4);
            opacity: 0;
        }
    }
    
    .form-control-modern:focus + .form-label-modern {
        transform: translateY(-10px) scale(0.9);
        color: var(--primary-color);
    }
    
    .focused .form-label-modern {
        transform: translateY(-10px) scale(0.9);
        color: var(--primary-color);
    }
    
    .modal * {
        pointer-events: auto !important;
    }
    
    .modal .form-control-modern,
    .modal .form-select,
    .modal select,
    .modal textarea,
    .modal input {
        pointer-events: auto !important;
        user-select: auto !important;
        transform: none !important;
        z-index: 1061 !important;
    }
`;
document.head.appendChild(style);