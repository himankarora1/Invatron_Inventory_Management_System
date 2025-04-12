# Invatron — Inventory & Stock Management System

A desktop inventory and stock management system built with JavaFX, covering the full lifecycle of stock control: purchasing, selling, supplier/customer management, reporting, and staff administration — with role-based dashboards for different parts of the business.

## Roles / Modules

- **Portfolio Manager** — high-level oversight: manage users, view suppliers/customers/stock, portfolio-level reporting
- **Accounting Manager** — stock, customer, and supplier views; generate and manage financial reports
- **Stock Keeper** — day-to-day operations: buy/sell products, manage products, add/update customers and suppliers, view invoices
- **HR Manager** — manage employees, customers, and suppliers; update/add records

## Tech Stack

- **Language:** Java
- **UI:** JavaFX (FXML views), styled with JFoenix (Material Design components) and FontAwesomeFX for icons
- **Database:** MySQL (via `mysql-connector-j`)
- **Build tool:** Maven (`javafx-maven-plugin` for running/packaging)
- **PDF generation:** Apache PDFBox (for reports/invoices)
- **Email:** Jakarta Mail

## Getting Started

### Prerequisites
- JDK (JavaFX-compatible — see `pom.xml` for exact version)
- Maven
- MySQL Server

### Setup
1. Create the database using the schema in `Lib/StockDB.sql` — this creates the `StockDB` database and all required tables (users, customer, supplier, stock, reports, transactions, invoices)
2. Default connection (in `MySqlCon.java`): `jdbc:mysql://localhost:3306/StockDB`, user `root`, blank password — update these to match your local MySQL setup if different
3. Run via Maven:
   ```bash
   mvn clean javafx:run
   ```
   Maven will pull all required dependencies automatically — no manual JAR management needed (aside from the `Lib/` folder, which holds a few extra JARs already bundled in the repo).

### Entry point
`com.stockportfoliomanagementsystem.Main`

## Project Structure

```
src/main/java/com/stockportfoliomanagementsystem/
├── PortfolioManager/
├── AccountingManager/
├── StockKeeper/
├── HRManager/
├── Reports/
├── Invoices/
└── Main.java

src/main/resources/com/stockportfoliomanagementsystem/
├── PortfolioManager/   # FXML views
├── AccountingManager/
├── StockKeeper/
├── HRManager/
├── Images/
└── CSS/                # Shared stylesheet
```

## Notes

- All UI screens now consistently use the "Invatron" brand name (a handful of screens previously had leftover placeholder text from an earlier template pass — cleaned up for consistency).
- The default DB credentials in `MySqlCon.java` (`root` / blank password) are meant for local development only — don't use these as-is if this is ever deployed anywhere beyond your own machine.
