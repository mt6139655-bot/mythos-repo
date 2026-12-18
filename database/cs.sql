CREATE DATABASE IF NOT EXISTS Mythos;
USE Mythos;
SHOW TABLES;
USE Mythos;

UPDATE user
SET role = 'ADMIN'
WHERE email = 'ttt@gmail.com';

SELECT
    DATABASE() AS current_database,
    @@hostname AS server_name,
    @@port AS server_port;

SELECT id, email, role
FROM Mythos.user
WHERE email = 'ttt@gmail.com';