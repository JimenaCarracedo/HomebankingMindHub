Vue.createApp({
    data() {
        return {
            email: "",
            firstName: "",
            lastName: "",
            password: "",
            outPut: "",
            clients: []
        }
    },
    created() {
        this.loadData();
    },
    methods: {
        loadData() {
            axios.get("/api/admin")
                .then((response) => {
                    this.outPut = response.data;
                    this.clients = response.data;
                })
                .catch((error) => {
                    alert("Error loading clients: " + error)
                })
        },
        addClient() {
            if (this.email.length > 1 && this.firstName.length > 1 && this.lastName.length > 1 && this.password.length > 1) {
                this.postClient(this.email, this.firstName, this.lastName, this.password);
            }
        },
        postClient(email, firstName, lastName, password) {
            axios.post("/api/admin/clients", {
                "email": email,
                "firstName": firstName,
                "lastName": lastName,
                "password": password
            })
                .then(() => {
                    this.loadData();
                    this.clearData();
                })
                .catch((error) => {
                    alert("Error creating client: " + error)
                })
        },
        clearData() {
            this.firstName = "";
            this.lastName = "";
            this.email = "";
            this.password = "";
        },
        formatCurrency(amount) {
            return new Intl.NumberFormat('en-US', { style: 'currency', currency: 'USD' }).format(amount || 0);
        }
    }
}).mount("#app");

