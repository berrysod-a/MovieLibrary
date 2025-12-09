# Movie Library – SEP Project

This project is a simple Movie Library management application developed as part of SEP. 
The aim of this project was to learn full-stack development using **Spring Boot**, basic CRUD operations, and linking them with a simple web interface.



##  Project Goal
To allow users to:
- Add new movies
- View movie list
- View details of each movie




##  What I Learned
- Basics of development using Java Eclipse, Postman, SQL.
- How controllers, repositories, and models work together
- Setting up HTML views with templates
  



## Challenges Faced
- System configuration & database connection errors  
- Linking frontend to backend logic  

> Even though the full functionality isn't complete, the project reflects the core learning outcomes.



## Project Structure

MovieLibrary/
├─ src/
│  ├─ main/
│  │  ├─ java/
│  │  │  └─ com/ty/MovieLibrary/
│  │  │     ├─ Movie.java              
│  │  │     ├─ MovieController.java    
│  │  │     ├─ MovieRepository.java    
│  │  │     ├─ User.java                
│  │  │     ├─ UserRepository.java     
│  │  │     ├─ AuthController.java      
│  │  │     └─ MovieLibraryApiApplication.java 
│  │  └─ resources/
│  │     ├─ templates/
│  │     │  ├─ home.html                
│  │     │  ├─ add-movie.html       
│  │     │  └─ movie-details.html       
│  │     └─ application.properties      
│
├─ README.md
├─ .gitignore
└─ pom.xml                              
