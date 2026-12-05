const PASSWORD_CHECKS = [
    /[a-z]/,     // Lowercase
    /[A-Z]/,     // Uppercase
    /\d/,        // Digit
    /[@.#$!%^&*.?]/ // Special character
];

const PASSWORD_LEVELS = ["Null", "Très faible", "Faible", "Moyen", "Fort"];

function passwordScore(pwd) {
    if (pwd.length === 0){
        return 0
    }
    if (pwd.length <3){
        return 1
    }
    return PASSWORD_CHECKS.filter(rgx => rgx.test(pwd)).length
}

async function extractErrorMessage(response, fallback) {
    const text = await response.text();
    try {
        const data = JSON.parse(text);
        return data.message || data.error || fallback;
    } catch (_) {
        return text || fallback;
    }
}

function clientsData() {
    return {
        clients: [],
        loading: true,
        error: null,
        init() {
            apiFetch('/api/clients')
                .then(r => r.json())
                .then(data => {
                    this.clients = data;
                    this.loading = false;
                })
                .catch(e => {
                    this.error = e.message;
                    this.loading = false;
                });
        }
    }
}

function loginData() {
    return {
        loginValue: '',
        password: '',
        loading: false,
        error: '',

        init() {
            if (localStorage.getItem('token')) {
                window.location.replace('/accounts');
                return;
            }
            if (window.location.pathname === '/') {
                window.location.replace('/login');
            }
        },

        async login() {
            this.loading = true;
            this.error = '';

            try {
                const response = await fetch('/api/auth/login', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        login: this.loginValue,
                        password: this.password
                    })
                });

                if (!response.ok) {
                    throw new Error('Identifiant ou mot de passe incorrect');
                }

                const data = await response.json();

                localStorage.setItem('token', data.token);
                localStorage.setItem('login', data.login);
                localStorage.setItem('clientId', data.clientId);
                window.location.href = '/accounts';

            } catch (e) {
                this.error = e.message;
            } finally {
                this.loading = false;
            }
        }
    };
}

function registerData() {
    return {
        checkPwd(pwd) {
            if (pwd.length < 8) {
                this.error = 'Mot de passe trop courts (8 caractères minimums)'
                return false
            }

            if (passwordScore(pwd) < 4) {
                this.error = 'Mot de passe doit contenir au moins une Majuscule, ' +
                    'une minuscule, un numéro et un caracètre spécial.'
                return false
            } else return true
        },
        error: '',
        firstName: '',
        init() {
            if (localStorage.getItem('token')) {
                window.location.replace('/accounts');
            }
        },
        lastName: '',
        levelsPassword: '',
        loading: false,
        loginValue: '',
        password: '',

        async register() {
            this.loading = true;
            this.error = '';

            if (!this.checkPwd(this.password)) {
                this.loading = false;
                return;
            }

            try {
                const response = await fetch('/api/auth/register', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        firstName: this.firstName,
                        lastName: this.lastName,
                        login: this.loginValue.toLowerCase(),
                        password: this.password
                    })
                });

                if (!response.ok) {
                    throw new Error(
                        await extractErrorMessage(response, "Impossible de créer le compte.")
                    );
                }

                window.location.href = '/login';

            } catch (e) {
                this.error = e.message;
            } finally {
                this.loading = false;
            }
        },

        updateLevel(pwd) {
            let passwordScoreTotal = passwordScore(pwd)
            this.levelsPassword = pwd
                ? `La sécurité du mot de passe est : ${PASSWORD_LEVELS[passwordScoreTotal]}`
                : ''

            const bar = document.getElementById("level-bar");

            let level = "";

            switch (passwordScoreTotal) {

                case 1:
                    level = "level-veryLow";
                    break;
                case 2:
                    level = "level-low";
                    break;
                case 3:
                    level = "level-medium";
                    break;
                case 4:
                    level = pwd.length < 8
                        ? "level-medium"
                        : "level-good";
                    break;
            }

            bar.className = level;


        }
    };
}

async function apiFetch(url, options = {}) {
    const token = localStorage.getItem('token');
    if (!token) {
        window.location.href = '/login';
        throw new Error("Not authenticated");
    }

    const response = await fetch(url, {
        ...options,
        headers: {
            'Accept': 'application/json',
            'Authorization': `Bearer ${token}`,
            ...options.headers
        }
    });

    if (response.status === 401) {

        localStorage.removeItem('token');
        localStorage.removeItem('user');
        window.location.href = '/login';
        throw new Error("Session expired");
    }

    if (response.status === 403) {
        window.location.href = '/403';
        throw new Error("Access denied");
    }

    if (response.status === 404) {
        window.location.href = '/404';
        throw new Error("Not found");
    }
    if (response.status === 500) {
        logout();
        window.location.href = '/login';
        throw new Error("Session expired");
    }
    return response;
}

function checkAuthentication() {
    console.log("here")
    const token = localStorage.getItem('token')
    if (!token) {
        window.location.href = '/login'
        return null
    }

    try {
        this.user = JSON.parse(
            localStorage.getItem('user') || null
        )
    } catch (error) {
        console.error("Erreur localstorage ", error)
        this.user = null
    }
    return token
}

function accountData() {

    const token = checkAuthentication()


    return {
        accounts: [],
        loading: true,
        error: null,

        init() {
            this.loadAccounts();
        },

        loadAccounts() {
            console.log("token ", token)
            this.loading = true;
            apiFetch('/api/accounts', {
                method: 'GET'
            })
                .then(r => {
                    if (!r.ok) throw new Error("Erreur lors du chargement");
                    return r.json();
                })
                .then(data => {
                    this.accounts = data;
                    this.loading = false;
                })
                .catch(e => {
                    this.error = e.message;
                    this.loading = false;
                });
        },

        async deleteAcc(accountId) {
            try{
                if (!confirm("Supprimer ce compte ?")) return;
                const response = await apiFetch(`/api/accounts/${accountId}`, {
                    method: 'DELETE'
                });
                if (!response.ok) {
                    throw new Error("Erreur lors de la suppression du compte");
                }
                this.accounts = this.accounts.filter(a => a.id !== accountId);
            } catch(e) {
                alert(e.message);
            }
        }
    };
}

function accountApp() {
    return {
        newAcc: {name: '', balance: '', type: ''},
        saving: false,

        async createAcc() {
            this.saving = true;
            try {
                const response = await apiFetch('/api/accounts', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify(this.newAcc)
                });
                if (!response.ok) {
                    throw new Error("Erreur lors de la création");
                }
                location.reload();
            } catch (e) {
                alert(e.message);
            } finally {
                this.saving = false;
            }
        }
    };
}

function indexData() {

    checkAuthentication()

    return {
        login: localStorage.getItem('login') || '',
        accounts: [],
        loading: true,
        error: null,

        init() {
            apiFetch('/api/accounts')
                .then(r => {
                    if (!r.ok) throw new Error("Erreur lors du chargement");
                    return r.json();
                })
                .then(data => {
                    this.accounts = data;
                    this.loading = false;
                })
                .catch(e => {
                    this.error = e.message;
                    this.loading = false;
                });
        },

        get total() {
            return this.accounts.reduce((sum, a) => sum + Number(a.balance), 0);
        },

        get topAccounts() {
            return [...this.accounts]
                .sort((a, b) => Number(b.balance) - Number(a.balance))
                .slice(0, 3);
        },

        get biggest() {
            return this.topAccounts[0] || null;
        },

        formatEuro(value) {
            return Number(value).toLocaleString('de-DE', { style: 'currency', currency: 'EUR' });
        },


    };
}

function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('login');
    localStorage.removeItem('clientId');
    window.location.href = '/login';
}