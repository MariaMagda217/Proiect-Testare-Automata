# Cazuri de Testare — Practice Software Testing

Documentul listeaza cazurile de testare automatizate in proiect, atat pentru
interfata web (UI) cat si pentru API. Fiecare caz corespunde unei metode
`@Test` din suita TestNG.

**Format ID:** `TC-UI-XX` pentru teste UI, `TC-API-XX` pentru teste API.

**Total:** 25 cazuri UI + 15 cazuri API = **40 cazuri automatizate**.

---

## A. Teste UI (Selenium, Chrome)

### A.1 Autentificare (`LoginTests`)

#### TC-UI-01 — Login cu credentiale valide (client)
- **Contul client:**  `customer@practicesoftwaretesting.com` .
- **Pasi:** Sign in → email + parola valide → Login.
- **Asteptat:** utilizatorul este autentificat, meniul de cont apare.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-02 — Login cu credentiale valide (admin)
- ** Contul admin:** 'admin@practicesoftwaretesting.com'
- **Pasi:** Sign in → email + parola valide → Login .
- **Asteptat:** autentificare reusita ca admin.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-03 — Login cu parola incorecta
- **Pasi:** email valid + parola gresita → Login.
- **Asteptat:** mesaj de eroare „Invalid email or password"; utilizatorul ramane pe pagina de login.
- **Tip:** Negativ • **Prioritate:** Inalta

#### TC-UI-04 — Login cu email necunoscut
- **Pasi:** email inexistent + orice parola.
- **Asteptat:** utilizatorul nu este logat, exista mesaj de eroare.
- **Tip:** Negativ • **Prioritate:** Medie

#### TC-UI-05 — Login cu campuri goale
- **Pasi:** click direct pe `Login` fara completare.
- **Asteptat:** submit-ul este blocat; utilizatorul NU este logat.
- **Tip:** Negativ • **Prioritate:** Medie

---

### A.2 Inregistrare (`RegisterTests`)

#### TC-UI-06 — Deschiderea paginii de Register
- **Pasi:** Sign in → link „Register".
- **Asteptat:** pagina de inregistrare e incarcata (campul `First name` vizibil).
- **Tip:** Pozitiv • **Prioritate:** Joasa

#### TC-UI-07 — Inregistrare cu cont nou
- **Pasi:** completare formular cu email unic + parola tare → Register → login cu noile date.
- **Asteptat:** contul este creat, autentificarea reuseste.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-08 — Inregistrare cu formular gol
- **Pasi:** click `Register` fara completare.
- **Asteptat:** utilizatorul ramane pe pagina de register (validari afisate).
- **Tip:** Negativ • **Prioritate:** Medie

#### TC-UI-09 — Inregistrare cu email existent
- **Pasi:** completare cu `customer@practicesoftwaretesting.com` + Register.
- **Asteptat:** utilizatorul ramane pe pagina de register; nu se creeaza cont duplicat.
- **Tip:** Negativ • **Prioritate:** Inalta

#### TC-UI-10 — Inregistrare cu parola prea scurta
- **Pasi:** completare formular cu parola `123` → Register.
- **Asteptat:** utilizatorul ramane pe pagina de register; validarea blocheaza inregistrarea.
- **Tip:** Negativ • **Prioritate:** Medie

---

### A.3 Cautare & sortare produse (`ProductSearchSortTests`)

#### TC-UI-11 — Cautare cu termen existent
- **Pasi:** introdu `Pliers` in search → Submit.
- **Asteptat:** rezultate valide, toate contin „plier" in nume.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-12 — Cautare cu termen inexistent
- **Pasi:** introdu `xyz-no-such-product-123` → Submit.
- **Asteptat:** niciun produs nu corespunde termenului.
- **Tip:** Negativ • **Prioritate:** Medie

#### TC-UI-13 — Reset al cautarii
- **Pasi:** cautare „Pliers" → buton Reset.
- **Asteptat:** lista revine la numarul initial de produse.
- **Tip:** Pozitiv • **Prioritate:** Medie

#### TC-UI-14 — Sortare crescator dupa pret
- **Pasi:** dropdown Sort → `Price (Low - High)`.
- **Asteptat:** preturile afisate sunt in ordine crescatoare.
- **Tip:** Pozitiv • **Prioritate:** Medie

#### TC-UI-15 — Sortare descrescator dupa pret
- **Pasi:** dropdown Sort → `Price (High - Low)`.
- **Asteptat:** preturile afisate sunt in ordine descrescatoare.
- **Tip:** Pozitiv • **Prioritate:** Medie

---

### A.4 Cos de cumparaturi (`AddToCartTests`)

#### TC-UI-16 — Pagina de detaliu produs se incarca
- **Pasi:** click pe primul produs din lista.
- **Asteptat:** pagina are nume valide si pret > 0.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-17 — Adaugare produs in cos
- **Pasi:** detaliu produs → Add to cart.
- **Asteptat:** insigna cosului afiseaza `1`.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-18 — Adaugare produs cu cantitate 
- **Pasi:** detaliu produs → quantity = 3 → Add to cart → mergi la cos.
- **Asteptat:** cosul este incarcat si contine cel putin un rand.
- **Tip:** Pozitiv • **Prioritate:** Medie

#### TC-UI-19 — Cosul afiseaza produsul adaugat
- **Pasi:** Add to cart → navigheaza la cos.
- **Asteptat:** cosul contine randul cu produsul adaugat.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-20 — Totalul cosului este afisat
- **Pasi:** Add to cart → navigheaza la cos.
- **Asteptat:** totalul (`data-test='cart-total'`) este afisat si nu e gol.
- **Tip:** Pozitiv • **Prioritate:** Medie

---

### A.5 Checkout (`CheckoutTests`)

#### TC-UI-21 — Proceed deschide pasul Sign In
- **Pasi:** Add to cart → Cart → Proceed to checkout.
- **Asteptat:** pasul de Sign In este afisat.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-22 — Dupa Sign In se deschide pasul Address
- **Pasi:** ca TC-UI-21 → autentificare cu credentiale client.
- **Asteptat:** pasul Billing Address este vizibil.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-23 — Dupa Address se deschide pasul Payment
- **Pasi:** ca TC-UI-22 → completare Country + Postcode + House number → Proceed.
- **Asteptat:** pasul Payment este vizibil.
- **Tip:** Pozitiv • **Prioritate:** Inalta

#### TC-UI-24 — Checkout end-to-end cu Bank Transfer
- **Pasi:** flow complet pana la Finish, plata `bank-transfer` cu cont numeric.
- **Asteptat:** comanda este confirmata (`payment-success-message`).
- **Tip:** Pozitiv • **Prioritate:** Critica

#### TC-UI-25 — Mesajul de confirmare este afisat
- **Pasi:** ca TC-UI-24 + verificare text de confirmare.
- **Asteptat:** comanda confirmata + textul de confirmare este afisat.
- **Tip:** Pozitiv • **Prioritate:** Inalta

---

## B. Teste API (RestAssured)

Base URL: `https://api.practicesoftwaretesting.com`

### B.1 Autentificare (`AuthApiTests`)

#### TC-API-01 — Login API cu credentiale valide
- **Endpoint:** `POST /users/login`
- **Body:** `{ "email": "admin@...", "password": "welcome01" }`
- **Asteptat:** `200 OK`, body contine `access_token` valid.

#### TC-API-02 — Login API cu parola gresita
- **Endpoint:** `POST /users/login`
- **Body:** `{ "email": "nobody.qa@example.invalid", "password": "wrong-password" }`
- **Asteptat:** `401 Unauthorized`.

#### TC-API-03 — Login fara password
- **Endpoint:** `POST /users/login`
- **Body:** `{ "email": "nobody.qa@example.invalid" }` (fara campul `password`)
- **Asteptat:** `401 Unauthorized`.

#### TC-API-04 — Login cu body gol
- **Endpoint:** `POST /users/login`
- **Body:** `{}`
- **Asteptat:** `401 Unauthorized`.

---

### B.2 Produse (`ProductsApiTests`)

#### TC-API-05 — Listare produse
- **Endpoint:** `GET /products`
- **Asteptat:** `200 OK`, array `data` nu e gol; primul produs are `id` si `name`.

#### TC-API-06 — Paginare produse
- **Endpoint:** `GET /products`
- **Asteptat:** `200 OK`, body contine `current_page >= 1` si `per_page >= 1`.

#### TC-API-07 — Cautare produse dupa keyword
- **Endpoint:** `GET /products/search?q=Pliers`
- **Asteptat:** `200 OK`, toate produsele returnate au „plier" in nume.

#### TC-API-08 — Produs inexistent returneaza 404
- **Endpoint:** `GET /products/00000000-0000-0000-0000-000000000000`
- **Asteptat:** `404 Not Found`.

#### TC-API-09 — Listare produse sub 3 secunde
- **Endpoint:** `GET /products`
- **Asteptat:** `200 OK`, response time `< 3000 ms`.
- **Categorie:** non-functional / performance.

---

### B.3 Categorii (`CategoriesApiTests`)

#### TC-API-10 — Arborele de categorii
- **Endpoint:** `GET /categories/tree`
- **Asteptat:** `200 OK`, lista de categorii nu e goala.

#### TC-API-11 — Toate categoriile au nume valide
- **Endpoint:** `GET /categories/tree`
- **Asteptat:** `200 OK`, fiecare element are `name` valid.

#### TC-API-12 — Prima categorie expune `sub_categories`
- **Endpoint:** `GET /categories/tree`
- **Asteptat:** `200 OK`, `[0].sub_categories` exista.

---

### B.4 Flow Bearer Token (`TokenUsageApiTests`)

#### TC-API-13 — Acces la `/users/me` cu Bearer token valid
- **Pasi:** login `customer@...` → extrage `access_token` → GET `/users/me` cu `Authorization: Bearer <token>`.
- **Asteptat:** `200 OK`, body contine `email = customer@...` si `first_name` valide.

#### TC-API-14 — Acces la endpoint protejat fara token
- **Endpoint:** `GET /users/me` (fara header `Authorization`)
- **Asteptat:** `401 Unauthorized`.

#### TC-API-15 — Acces la endpoint protejat cu token invalid
- **Endpoint:** `GET /users/me` cu `Authorization: Bearer invalid-token-123`
- **Asteptat:** `401 Unauthorized`.

