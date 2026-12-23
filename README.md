# CRUX — Terminal-Based Password Manager

CRUX is a Java-based password manager designed with a terminal-inspired interface. It allows users to securely register, log in, store, list, and retrieve their website credentials through custom commands.

The project combines Java programming, database management, password hashing, and encryption to demonstrate fundamental software development and security concepts.

## Features

- **User Registration:** Create a personal CRUX account.
- **User Authentication:** Log in using a username and master password.
- **Secure Password Storage:** Encrypt stored website passwords using AES-GCM.
- **Password Hashing:** Protect account master passwords using PBKDF2 with HMAC-SHA256.
- **Add Credentials:** Save website names and passwords.
- **List Credentials:** View saved website entries.
- **Reveal Passwords:** Retrieve decrypted passwords after authentication.
- **User Isolation:** Each account can access only its own saved credentials.
- **Terminal-Inspired Interface:** Interact with CRUX through custom commands.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| Java Swing | Terminal-style desktop interface |
| MySQL | Database management |
| JDBC | Java–MySQL connectivity |
| PBKDF2-HMAC-SHA256 | Master password hashing |
| AES-256-GCM | Encryption of stored credentials |
| MVC Architecture | Separation of application responsibilities |

## Project Architecture

CRUX follows the Model-View-Controller (MVC) design pattern.

```text
CRUX/
│
├── src/
│   ├── Main.java
│   ├── view/
│   │   ├── SplashScreen.java
│   │   └── TerminalUI.java
│   │
│   ├── controller/
│   │   └── CommandController.java
│   │
│   ├── model/
│   │   ├── UserDAO.java
│   │   ├── VaultDAO.java
│   │   ├── Credential.java
│   │   ├── PasswordHasher.java
│   │   └── VaultCrypto.java
│   │
│   └── database/
│       └── DBConnection.java
│
├── assets/
│   ├── crux.gif
│   ├── padlock.gif
│   └── crux-icon.png
│
├── lib/
│   └── mysql-connector-j-26.10.0.jar
│
├── out/
├── dist/
└── README.md
```

### MVC Responsibilities

- **Model:** Handles database operations, credential storage, password hashing, and encryption.
- **View:** Displays the terminal interface and receives user input.
- **Controller:** Processes commands and coordinates communication between the model and view.

## Database Setup

CRUX uses MySQL.

### 1. Create the database

```sql
CREATE DATABASE crux_db;
```

### 2. Create the application database user

```sql
CREATE USER 'crux_term'@'localhost'
IDENTIFIED BY 'YOUR_STRONG_PASSWORD';

GRANT SELECT, INSERT, UPDATE, DELETE
ON crux_db.*
TO 'crux_term'@'localhost';
```

### 3. Configure database connection

Create the following directory and configuration file:

```bash
mkdir -p ~/.crux
nano ~/.crux/db.properties
```

Add:

```properties
db.url=jdbc:mysql://127.0.0.1:3306/crux_db
db.user=crux_term
db.password=YOUR_STRONG_PASSWORD
```

Replace the placeholder with your actual MySQL password.

Restrict access to the configuration file:

```bash
chmod 600 ~/.crux/db.properties
```

**Note:** The database tables must also be created using the SQL schema supplied with the project, if available.

## Installation and Execution

### Requirements

- Java Development Kit (JDK)
- MySQL Server
- MySQL Connector/J
- macOS, Windows, or Linux with a compatible Java environment

### 1. Clone the project

```bash
git clone YOUR_REPOSITORY_URL
cd CRUX
```

### 2. Compile the application

On macOS/Linux:

```bash
javac -cp "lib/*" -d out $(find src -name "*.java")
```

### 3. Run CRUX

```bash
java -cp "out:lib/*" Main
```

## Example Commands

CRUX uses custom terminal commands to interact with the password vault.

| Command | Description |
|---|---|
| `register` | Create a new account |
| `login` | Authenticate an existing user |
| `add` | Add a website credential |
| `list` | Display saved credentials |
| `reveal` | Reveal a saved password |
| `logout` | Lock the current vault |
| `help` | Display available commands |
| `exit` | Close the application |

*Commands are subject to the application's implemented command set.*

## Security Design

CRUX implements two different security mechanisms:

**1. Master Password Hashing**

User master passwords are processed using PBKDF2-HMAC-SHA256 with individual salts. The original master password is not stored in plaintext.

**2. Credential Encryption**

Website passwords are encrypted using AES-256-GCM. Each credential uses its own salt and initialization vector (IV).

**3. Account Isolation**

Credentials are associated with their respective user IDs. Database queries restrict access to the authenticated user's records.
