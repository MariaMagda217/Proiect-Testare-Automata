# Bug Reports — Practice Software Testing

Documentul listeaza defectele identificate pe parcursul rularii
automatizate (ID, componenta, severitate,
pasi, asteptat vs actual).

---

## BUG-001 — Validarea „Account number must be numeric" pe Bank Transfer.

| Camp | Valoare                                              |
|---|------------------------------------------------------|
| **ID** | BUG-001                                              |
| **Componenta** | UI — Payment step (`/checkout`), forma Bank Transfer |
| **Severitate** | Medie                                                |
| **Prioritate** | Medie                                                |
| **Status** | Open                                                 |

**Pasi de reproducere:**
1. La checkout, alege metoda de plata `Bank Transfer`.
2. Completeaza campul „Account number" cu un IBAN valid (`RO49AAAA1B31007593840000`).
3. Apasa `Confirm`.

**Asteptat:** un camp denumit „Account number" pentru un transfer bancar ar trebui sa accepte IBAN (cifre + litere).

**Actual:** se afiseaza eroarea `Account number must be numeric`, plata nu se finalizeaza.

**Impact:** eticheta sugereaza IBAN dar validatorul cere doar cifre. In test s-a folosit `49000759384000` (numeric).

---

## BUG-002 — Contul de client se blocheaza dupa cateva login-uri esuate, fara mesaj user-friendly

| Camp | Valoare |
|---|-------|
| **ID** | BUG-002 |
| **Componenta** | API — `POST /users/login` |
| **Severitate** | Medie |
| **Prioritate** | Joasa |
| **Status** | Open  |

**Pasi de reproducere:**
1. Trimite repetat (5+ ori) `POST /users/login` cu email valid + parola gresita pe `customer@practicesoftwaretesting.com`.
2. Trimite acum login cu credentiale **corecte** pe acelasi cont.

**Asteptat:** ori 200 OK (cont valid), ori un mesaj clar de tip „Account temporarily locked, retry in N minutes".

**Actual:** API returneaza `423 Locked` cu body `{ "error": "Account locked, too many failed attempts. Please contact the administrator." }`. 

**Impact pe testare:** testele negative la care se incearca autentificare vor primi erroare cu account locked. Nu exista nici o modalitate de a contacta administratorul pentru a debloca contul.

---
## Sumar

| Bug     | Severitate | Componenta |
|---------|---|---|
| BUG-001 | Medie | UI – Bank Transfer |
| BUG-002 | Medie | API – Login lockout |

