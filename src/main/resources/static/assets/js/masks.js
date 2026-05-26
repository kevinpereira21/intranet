(function () {
    function onlyDigits(value) {
        return (value || '').replace(/\D/g, '');
    }

    function maskCpf(value) {
        const digits = onlyDigits(value).slice(0, 11);

        return digits
            .replace(/(\d{3})(\d)/, '$1.$2')
            .replace(/(\d{3})(\d)/, '$1.$2')
            .replace(/(\d{3})(\d{1,2})$/, '$1-$2');
    }

    function maskCnpj(value) {
        const digits = onlyDigits(value).slice(0, 14);

        return digits
            .replace(/^(\d{2})(\d)/, '$1.$2')
            .replace(/^(\d{2})\.(\d{3})(\d)/, '$1.$2.$3')
            .replace(/\.(\d{3})(\d)/, '.$1/$2')
            .replace(/(\d{4})(\d{1,2})$/, '$1-$2');
    }

    function maskPhone(value) {
        const digits = onlyDigits(value).slice(0, 11);

        if (digits.length <= 10) {
            return digits
                .replace(/^(\d{2})(\d)/, '($1) $2')
                .replace(/(\d{4})(\d{1,4})$/, '$1-$2');
        }

        return digits
            .replace(/^(\d{2})(\d)/, '($1) $2')
            .replace(/(\d{5})(\d{1,4})$/, '$1-$2');
    }

    function resolveMask(field) {
        const key = `${field.id || ''} ${field.name || ''}`.toLowerCase();

        if (key.includes('cnpj')) return maskCnpj;
        if (key.includes('cpf')) return maskCpf;
        if (key.includes('phone') || key.includes('telefone')) return maskPhone;

        return null;
    }

    function applyMask(field) {
        const mask = resolveMask(field);
        if (!mask) return;

        field.value = mask(field.value);
    }

    function bindMask(field) {
        if (field.dataset.maskBound === 'true') return;

        const mask = resolveMask(field);
        if (!mask) return;

        field.dataset.maskBound = 'true';
        field.setAttribute('inputmode', 'numeric');
        field.addEventListener('input', () => applyMask(field));
        field.addEventListener('blur', () => applyMask(field));
        applyMask(field);
    }

    function applyInputMasks(scope) {
        const root = scope || document;
        root.querySelectorAll('input').forEach(bindMask);
    }

    window.applyInputMasks = applyInputMasks;
    window.CampanhaGovMasks = {
        apply: applyInputMasks,
        cpf: maskCpf,
        cnpj: maskCnpj,
        phone: maskPhone,
        onlyDigits
    };

    document.addEventListener('DOMContentLoaded', () => {
        applyInputMasks(document);

        document.querySelectorAll('.modal').forEach(modal => {
            modal.addEventListener('shown.bs.modal', () => applyInputMasks(modal));
        });
    });
})();
