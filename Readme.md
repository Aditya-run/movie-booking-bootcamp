# Day 1 - Movie Booking Backend

## Steps:
1. Run: `docker-compose up -d`
2. Check: `docker ps` (movie_mysql running?)
3. Open IntelliJ → Open `backend` folder
4. Add dependencies in `pom.xml`: Spring Web, Spring Data JPA, MySQL Driver, Lombok
5. Create `Movie` entity
6. Create `MovieRepository`
7. Create `MovieController`
8. Run `MovieBookingApplication`
9. Test: http://localhost:8080/api/movies