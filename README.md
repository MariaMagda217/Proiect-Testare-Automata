# <PROIECT TESTARE AUTOMATA>

**Autor:** _<Maria Magdalena Boboc>_
**Data:** _<25-05-2026>_

---

## Despre proiect

Framework de testare automata **UI + API** pentru aplicatia
[Practice Software Testing](https://practicesoftwaretesting.com/),
construit cu Java + Selenium + RestAssured + TestNG + ExtentReports.

---

## Instrumente și framework-uri

- Java 25
- Maven 3.9+
- Selenium WebDriver 4.41 (Chrome)
- RestAssured 6.0
- TestNG 7.12
- ExtentReports 5.1

---

## Structura

```
src/test/java/proiect/
├── base/        BaseTest, BaseApiTest
├── config/      TestConfig
├── data/        TestData
├── pages/       Page Object Model
├── reporting/   ExtentManager + ExtentTestListener
├── tests/
│   ├── ui/      25 teste UI
│   └── api/     15 teste API
└── utils/       DriverFactory, ScreenshotUtil, TokenUtils, WaitUtils

src/test/resources/
├── config.properties
├── testng.xml         (toate testele)
├── testng-api.xml     (doar API)
└── testng-ui.xml      (doar UI)

docs/
├── test-cases.md
└── bug-reports.md

reports/   (generat la rulare: HTML + screenshot-uri)
```

---

## Acoperire

**25 teste UI + 15 teste API = 40 teste automate**, care acopera:
inregistrare, autentificare, navigare, add to cart, checkout end-to-end,
search, sort, API GET, POST, PUT, DELETE + Bearer Token flow, response time.

---

## Documentatie

- `APITesting/docs/test-cases.md` — toate cele 40 de cazuri si mapping-ul la cod.
- `APITesting/docs/bug-reports.md` — defectele observate la rulare.
