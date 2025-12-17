# Professional Social Media Platform – Low-Level Design (LLD)

## Problem Overview

Design and implement a professional networking platform. The system should allow users to create and manage professional profiles, connect with other users, post and search for jobs, exchange messages, and receive notifications for relevant activities.

---

## Functional Requirements

- **User Management**  
  Users can register, log in, and manage their accounts.

- **Profile Management**  
  Users can build and update their professional profiles by adding education, work experience, and skills.

- **Connections**  
  Users can send, receive, accept, or reject connection requests.

- **Job Postings**  
  Users or companies can create and manage job listings.

- **Messaging**  
  Users can send direct messages to their connections.

- **Notifications**  
  Users receive notifications for events such as connection requests, messages, job matches, and other system activities.

- **Extensibility**  
  The system should be easy to extend with additional features such as skill endorsements, recommendations, and company pages.

---

## Core Entities

- **PlatformService**  
  Central service responsible for managing users, connections, job postings, messaging, and notifications.

- **User**  
  Represents a platform user with a profile, connections, messages, and notifications.

- **Profile**  
  Stores a user’s professional details, including skills, education, and experience.

- **Connection**  
  Represents a relationship between two users, including its acceptance status.

- **JobPosting**  
  Represents a job listing created by a user or company.

- **Message**  
  Represents a direct message exchanged between two users.

- **Notification**  
  Represents a system notification delivered to a user.

- **NotificationType (Enum)**  
  Defines notification categories such as connection requests, job matches, and messages.

- **Skill**  
  Represents a professional skill listed in a user’s profile.

- **Education**  
  Represents an educational qualification in a user’s profile.

- **Experience**  
  Represents a work experience entry in a user’s profile.

---

## Class Design

### UML Class Diagram

*(Refer to the provided UML diagram for structural relationships.)*

---

### LinkedInService

**Fields**
- `List<User> users`
- `List<JobPosting> jobPostings`
- `List<Connection> connections`
- `List<Notification> notifications`

**Methods**
- `registerUser(User user)`
- `addConnection(User sender, User receiver)`
- `postJob(JobPosting job)`
- `sendMessage(User sender, User receiver, String content)`
- `sendNotification(Notification notification)`
- `searchUsers(String keyword)`
- `searchJobs(String keyword)`

---

### User

**Fields**
- `int id`
- `String name`
- `Profile profile`
- `List<Connection> connections`
- `List<Message> messages`
- `List<Notification> notifications`

**Methods**
- `sendConnectionRequest(User user)`
- `acceptConnection(Connection connection)`
- `sendMessage(User user, String content)`
- `addSkill(Skill skill)`
- `addEducation(Education education)`
- `addExperience(Experience experience)`

---

### Profile

**Fields**
- `List<Skill> skills`
- `List<Education> education`
- `List<Experience> experience`

---

### Connection

**Fields**
- `int id`
- `User user1`
- `User user2`
- `boolean isAccepted`

---

### JobPosting

**Fields**
- `int id`
- `String title`
- `String description`
- `User postedBy`

---

### Message

**Fields**
- `int id`
- `User sender`
- `User receiver`
- `String content`

---

### Notification

**Fields**
- `int id`
- `User recipient`
- `String message`
- `NotificationType type`

---

### NotificationType (Enum)

**Values**
- `CONNECTION_REQUEST`
- `JOB_MATCH`
- `MESSAGE`

---

### Skill

**Fields**
- `String name`

---

### Education

**Fields**
- `String institution`
- `String degree`
- `String fieldOfStudy`
- `int startYear`
- `int endYear`

---

### Experience

**Fields**
- `String company`
- `String title`
- `int startYear`
- `int endYear`

---

## Example Usage

LinkedInService service = new LinkedInService();

```java
User alice = new User(1, "Alice");
User bob = new User(2, "Bob");

service.registerUser(alice);
service.registerUser(bob);

alice.sendConnectionRequest(bob);
service.addConnection(alice, bob);

Profile profile = alice.getProfile();
profile.addSkill(new Skill("Java"));
profile.addEducation(new Education("MIT", "BSc", "Computer Science", 2010, 2014));
profile.addExperience(new Experience("Google", "Software Engineer", 2014, 2018));

JobPosting job = new JobPosting(1, "Backend Developer", "Work on scalable systems", alice);
service.postJob(job);

service.sendMessage(alice, bob, "Hi Bob, let's connect!");
```

---

### Demonstration

Refer to main.java for a sample implementation and system simulation.

---

Future Enhancements
	•	Skill Endorsements
Allow users to endorse skills listed on profiles.
	•	Recommendations
Support written recommendations between users.
	•	Company Pages
Enable companies to create and manage their own profiles and job postings.
