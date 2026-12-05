function stocksData() {

    checkAuthentication()

    return {
        stocks: [],
        loading: true,
        error: null,

        init() {
            apiFetch('/api/stocks')
                .then(r => {
                    if (!r.ok) throw new Error("Erreur lors du chargement des cours de bourse");
                    return r.json();
                })
                .then(data => {
                    this.stocks = data;
                    this.loading = false;
                })
                .catch(e => {
                    this.error = e.message;
                    this.loading = false;
                });
        },

        get priciest() {
            if (this.stocks.length === 0) {
                return null;
            }
            return this.stocks.reduce((max, s) => Number(s.price) > Number(max.price) ? s : max);
        },

        formatEuro(value) {
            return Number(value).toLocaleString('fr-FR', { style: 'currency', currency: 'EUR' });
        },

        formatPercent(value) {
            const number = Number(value);
            const sign = number > 0 ? '+' : '';
            return sign + number.toLocaleString('fr-FR', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) + ' %';
        },

        variationClass(stock) {
            const variation = Number(stock.variation);
            if (variation > 0) return 'variation-up';
            if (variation < 0) return 'variation-down';
            return '';
        }
    };
}