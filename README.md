![Logo](https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/gointernLogo.png)


# *Go*Intern.

*Go*Intern. is an innovative, centralized platform designed to efficiently manage mandatory internships for both students and internship coordinators. It streamlines the entire process, making it easier for all parties involved.

Unlike traditional manual methods, our solution simplifies the application process, status tracking, and communication, reducing administrative workload and enhancing interaction between students and internship coordinators.


## 📹 Demo

<img src="internship_management/src/main/resources/demo/application.gif" width=800 height=500>


## 📸 Screenshots

<img src="https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/screenshots/home.png" width=800 height=500>

<img src="https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/screenshots/homeStudent.png" width=800 height=500>

<img src="https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/screenshots/homeSupervisor.png" width=800 height=500>

<img src="https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/screenshots/login.png" width=800 height=500>

<img src="https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/screenshots/registration.png" width=800 height=500> 

<img src="https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/screenshots/application.png" width=800 height=500>

<img src="https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/screenshots/applicationDetails.png" width=800 height=500>

<img src="https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/src/main/resources/static/images/screenshots/applicationOverview.png" width=800 height=500>



## 🤓 Features

**User Management:**
- User registration
- User login
- User logout

**Application Management (Students):**
- Submit an application for mandatory internships
- Review all applications
- Review a specific submitted application
- Check the status of an application
- Edit a submitted application
- Delete a submitted application as a student

**Application Management (Internship Coordinators):**
- Accept or decline a submitted application as an internship coordinator
- Comment on a submitted application


## 🧑🏻‍🔧 Installation

### Prerequisites  
Before you begin, make sure the following programs are installed:  
- [Git](https://git-scm.com/downloads)  
- [Maven](https://maven.apache.org/download.cgi)  
- [Java 17+](https://adoptium.net/)  

### **Initialize Git Repository**  
If you don't have a Git repository yet, initialize it by running:  

```bash
git init
```

**Clone Repositories**

Clone both the backend and frontend repositories:

```bash
git clone https://gitlab.rz.htw-berlin.de/s0592899/praktikumsverwaltung.git

git clone https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung.git
```

**Install and Start Backend**

Navigate to the backend directory and install the Maven dependencies:

```bash
cd praktikumsverwaltung

mvn clean install
```

To start the backend:

```bash
mvn spring-boot:run
```

**Install and Start Frontend**

Navigate to the frontend directory and install the Maven dependencies:

```bash
cd ../frontend-praktikumsverwaltung

mvn clean install
```

To start the frontend:

```bash
mvn vaadin:run
```

**Access the Application**

- **Frontend:** Open your browser and go to http://localhost:8080 to view the frontend.
- **Backend API Documentation:** Access the API documentation on [SwaggerHub](https://app.swaggerhub.com/apis/YadigarCamci/internship-management_api/1.0.0#/).

## 💻 Built with
Technologies used in the project:

**Client (Frontend):** Vaadin (for building the user interface with a Java-based framework)

**Server (Backend):** Spring Boot (for building the backend with Java, providing RESTful APIs and handling business logic)


## 📄 Documentation

The complete frontend documentation provides an overview of the available classes, methods, and packages. It was generated using Javadoc and serves as a useful reference for development.

👉 [View Frontend Documentation](https://gitlab.rz.htw-berlin.de/s0549057/frontend-praktikumsverwaltung/-/raw/All/praktikumsverwaltung/docs/index-all.html)


## 🚦 Running Tests

To run tests, run the following command

```bash
  mvn test
```


## Usage/Examples

**Accessing the User Interface**

```plaintext
http://localhost:8080
```

**User Login (Frontend – Vaadin)**

```java
@Route("")
public class LoginView extends VerticalLayout {
    
    private TextField emailField;
    private PasswordField passwordField;

    public LoginView() {
        add(new H1("Login"));

        emailField = new TextField("Email");
        passwordField = new PasswordField("Password");
        Button loginButton = new Button("Login");

        add(emailField, passwordField, loginButton);
    }
}
```
Creates a simple login page with an email field, password field, and login button.

**Login DTO (Backend – Spring Boot)**

```java
@Getter
@Setter
public class LoginRequestDTO {
    private String email;
    private String password;

    public LoginRequestDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public String toString() {
        return "LoginRequestDTO{" +
               "email='" + email + '\'' +
               ", password='" + password + '\'' +
               '}';
    }
}
```
The LoginRequestDTO is a Data Transfer Object (DTO) that carries user login credentials from the frontend to the backend via an HTTP request.