CREATE TABLE movie (
    movie_id INT AUTO_INCREMENT PRIMARY KEY,
    movie_title VARCHAR(100) NOT NULL,
    screen_name VARCHAR(100) NOT NULL,
    start_time VARCHAR(20) NOT NULL
);

CREATE TABLE seat (
    seat_id INT AUTO_INCREMENT PRIMARY KEY,
    row_name VARCHAR(10) NOT NULL,
    seat_number INT NOT NULL
);

CREATE TABLE reservation (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    movie_id INT NOT NULL,
    seat_id INT NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    reserved_at VARCHAR(20) NOT NULL
);
