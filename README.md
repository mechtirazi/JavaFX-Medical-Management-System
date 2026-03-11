# Medical Management System (JavaFX) 🏥

A robust, Java-based Desktop application designed for medical facility management. This system provides a comprehensive suite of tools for handling patients, medications, staff, and prescriptions with a modern graphical interface.

## 🚀 Features

- **Personalized Access**: Secure login system for authorized personnel.
- **Patient Management**: Full CRUD (Create, Read, Update, Delete) operations for patient records.
- **Pharmacy & Medication Tracking**: Manage inventory and details of available medications.
- **Personnel Administration**: Maintain and manage professional staff records.
- **Medical Prescriptions**: Link medications to specific patients and track treatments.
- **PDF Reports**: Export patient data and medical records into professional PDF documents.
- **Interactive UI**: Built with JavaFX and FXML for a responsive and intuitive user experience.

## 🛠️ Tech Stack

- **Lanuage**: Java 17
- **UI Framework**: [JavaFX](https://openjfx.io/)
- **Build Tool**: [Maven](https://maven.apache.org/)
- **Database**: MySQL
- **Dependencies**:
  - `mysql-connector-java`: For database connectivity.
  - `itextpdf`: For generating medical reports and PDFs.
  - `javafx-fxml`: For UI design modularity.

## 📦 Prerequisites

Before running the project, ensure you have the following installed:
- [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/downloads/) or higher.
- [Apache Maven](https://maven.apache.org/download.cgi).
- [MySQL Server](https://dev.mysql.com/downloads/installer/).

## ⚙️ Installation & Setup

1. **Clone the Repository**
   ```bash
   git clone git@github.com:mechtirazi/JavaFX-Medical-Management-System.git
   cd JavaFX-Medical-Management-System
   ```

2. **Database Configuration**
   - Head to your MySQL instance.
   - Create a database named `hopital`.
   - Update the connection details in `src/main/java/dao/connexion.java` if your credentials differ from:
     - **URL**: `jdbc:mysql://localhost:3306/hopital`
     - **User**: `admin`
     - **Password**: `admin`

3. **Build the Project**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn javafx:run
   ```

## 📂 Project Structure

- `src/main/java/com/example/projet`: Main application entry point.
- `src/main/java/Controller`: FXML controllers logic.
- `src/main/java/model`: Data models (Patient, Medicament, Personnel, etc.).
- `src/main/java/dao`: Data Access Objects for database communication.
- `src/main/resources`: FXML views, CSS styles, and images.

## 📄 License

This project is open-source. Feel free to contribute or modify it for your own needs.

---
*Developed with ❤️ by [mechtirazi](https://github.com/mechtirazi)*
