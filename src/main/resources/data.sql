INSERT INTO movie (movie_title, screen_name, start_time)
VALUES ('Java Wars', 'スクリーン1', '2026-06-20 10:00');

INSERT INTO movie (movie_title, screen_name, start_time)
VALUES ('React Story', 'スクリーン2', '2026-06-20 13:00');

INSERT INTO movie (movie_title, screen_name, start_time)
VALUES ('Spring Boot Adventure', 'スクリーン1', '2026-06-20 16:00');

INSERT INTO seat (row_name, seat_number) VALUES ('A', 1);
INSERT INTO seat (row_name, seat_number) VALUES ('A', 2);
INSERT INTO seat (row_name, seat_number) VALUES ('A', 3);
INSERT INTO seat (row_name, seat_number) VALUES ('A', 4);
INSERT INTO seat (row_name, seat_number) VALUES ('A', 5);
INSERT INTO seat (row_name, seat_number) VALUES ('A', 6);
INSERT INTO seat (row_name, seat_number) VALUES ('B', 1);
INSERT INTO seat (row_name, seat_number) VALUES ('B', 2);
INSERT INTO seat (row_name, seat_number) VALUES ('B', 3);
INSERT INTO seat (row_name, seat_number) VALUES ('B', 4);
INSERT INTO seat (row_name, seat_number) VALUES ('B', 5);
INSERT INTO seat (row_name, seat_number) VALUES ('B', 6);
INSERT INTO seat (row_name, seat_number) VALUES ('C', 1);
INSERT INTO seat (row_name, seat_number) VALUES ('C', 2);
INSERT INTO seat (row_name, seat_number) VALUES ('C', 3);
INSERT INTO seat (row_name, seat_number) VALUES ('C', 4);
INSERT INTO seat (row_name, seat_number) VALUES ('C', 5);
INSERT INTO seat (row_name, seat_number) VALUES ('C', 6);
INSERT INTO seat (row_name, seat_number) VALUES ('D', 1);
INSERT INTO seat (row_name, seat_number) VALUES ('D', 2);
INSERT INTO seat (row_name, seat_number) VALUES ('D', 3);
INSERT INTO seat (row_name, seat_number) VALUES ('D', 4);
INSERT INTO seat (row_name, seat_number) VALUES ('D', 5);
INSERT INTO seat (row_name, seat_number) VALUES ('D', 6);
INSERT INTO seat (row_name, seat_number) VALUES ('E', 1);
INSERT INTO seat (row_name, seat_number) VALUES ('E', 2);
INSERT INTO seat (row_name, seat_number) VALUES ('E', 3);
INSERT INTO seat (row_name, seat_number) VALUES ('E', 4);
INSERT INTO seat (row_name, seat_number) VALUES ('E', 5);
INSERT INTO seat (row_name, seat_number) VALUES ('E', 6);

INSERT INTO reservation (movie_id, seat_id, customer_name, reserved_at)
VALUES (1, 3, '佐藤', '2026-06-10 09:00');

INSERT INTO reservation (movie_id, seat_id, customer_name, reserved_at)
VALUES (1, 8, '山田', '2026-06-10 09:10');

INSERT INTO reservation (movie_id, seat_id, customer_name, reserved_at)
VALUES (2, 1, '鈴木', '2026-06-10 09:20');
