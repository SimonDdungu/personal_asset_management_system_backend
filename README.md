# Personal Asset Management System

A personal asset management system designed to help individuals **track, organize, and manage their assets in one place**.

The system allows users to keep records of different types of personal assets, including:
### Physical Assets
* Land
* Real Estate
* Vehicles
* Electronics
* Furniture
* Machinery & Equipment
* Other Physical Assets

### Financial Assets
* Bank Accounts
* Cash
* Savings
* Investments
* Stocks
* Retirement Funds
* Loans
* Liabilities
* Insurance Policies
* Other

Each asset can contain relevant information such as ownership details, acquisition information, current value, supporting images, and documents.

The system also tracks **asset transactions**, such as purchases and sales, providing a history of important financial activity related to assets.

### Key Features

* Personal asset tracking and organization
* Asset categorization
* Acquisition tracking
* Current asset valuation
* Purchase and sale transaction history
* Asset images and supporting documents
* Support for physical and financial assets
* Role-based access control for users and administrators

The goal of the project is to provide a **structured and centralized way to understand and manage personal assets and valuable possessions**.

*---- Final year project | work in progress -----*

## Payment reminder emails

The backend can send a daily email for active payment schedules whose due date has arrived. Add `GMAIL_USERNAME`, `GMAIL_APP_PASSWORD`, and `PAYMENT_REMINDERS_ENABLED=true` to the root `.env` file; Spring loads this Git-ignored file automatically when the app starts from the repository root. For Docker, pass it with `docker run --env-file .env ...`. Configure Gmail SMTP with a Google **App Password** (not your regular Gmail password); App Passwords require Google 2-Step Verification. Never commit or share the App Password.

Reminders default to 08:00 UTC. Override `PAYMENT_REMINDERS_CRON` with a Spring cron expression and `PAYMENT_REMINDERS_ZONE` with an IANA time zone (for example, `Africa/Kampala`) to change the send time. Failed sends remain pending and are retried on the next run; schedules already paid on their due date are skipped.

## License
Copyright © 2026 Simon Ddungu. All rights reserved.  
This project is licensed under the GNU GENERAL PUBLIC LICENSE - see the [LICENSE.md](LICENSE.md) file  
This Project is developed by [Simon Ddungu](https://simonddungu-portfolio.vercel.app/).
