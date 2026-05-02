🩸 LifeLink – Blood Donation Platform
📌 About the Project

LifeLink is a web application I built to make the process of blood donation more organized and accessible. The idea came from a real-world problem — during emergencies, finding the right blood donor quickly is often difficult.

So, I created this platform to connect users, donors, patients, and medical camps in one system. The goal is simple: reduce the time and confusion involved in finding blood and make the process smoother.

🚀 What the Application Does

This system allows:

* Users to register with their personal and medical details.
* Users to become donors based on availability.
* Admins to manage medical camps.
* Patients to be added when blood is needed.
* Donors to be linked with patients.
* Emails to be sent for communication (like Thank You messages or SOS alerts).
Overall, it creates a complete flow from registration to emergency response.

🛠️ Technologies I Used

For this project, I worked with:

* Java & Spring Boot for backend development
* Spring Data JPA for database handling
* MySQL as the database
* HTML, CSS, and JavaScript for frontend
* Bootstrap for basic UI design
* Postman for testing APIs
* Maven for build management

🔄 How the System Works

The workflow of the application is straightforward:

1. A user registers on the platform
2. That user can be converted into a donor
3. A patient is added when blood is required
4. The system links donor and patient
5. An SOS or Thank You email is sent to the donor

This creates a complete cycle that handles both data and communication.

⚙️ How to Run the Project

To run this project locally:

1. Download or clone the project
2. Open it in an IDE like IntelliJ or Eclipse
3. Configure your MySQL database in application.properties
4. Add your email configuration (SMTP + App Password)
5. Run the application using:
mvn spring-boot:run
6. Open in browser:
http://localhost:8085

📧 Email Feature

One of the key features I implemented is email notification.
Using Spring Boot’s JavaMailSender, the system can send messages like Thank You emails to donors.

For this, I configured:

* Gmail SMTP
* App Password authentication

⚠️ Challenges I Faced

While working on this project, I faced several challenges:

* Managing relationships between entities like User, Donor, and Patient
* Handling foreign key constraints during delete operations
* Debugging API errors (500, 405, null issues)
* Setting up email configuration properly

Solving these helped me understand backend development much better.

💡 What I Learned

From this project, I learned:

* How to design and build REST APIs using Spring Boot
* How frontend and backend communicate
* How to handle database relationships using JPA
* How to debug real-world issues
* How to implement features like email notifications

🔮 Future Improvements

If I continue working on this project, I would like to:

* Add authentication (login system)
* Improve UI design
* Deploy the application online
* Add search/filter options for donors
* Implement real-time notifications

👨‍💻 About Me

I’m Mohammed Azam, currently transitioning into IT as a Full Stack Java Developer.
This project is part of my learning journey where I focused on building a complete, real-world application from scratch.

🏁 Final Note

LifeLink is not just a technical project — it’s an attempt to solve a real-life problem using technology.
It helped me understand how different parts of a system work together, and it gave me practical experience in full-stack development.