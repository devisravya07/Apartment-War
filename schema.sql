-- Optional: tables are auto-created at startup. Run this only if you want to create them manually.
CREATE DATABASE IF NOT EXISTS aptdb CHARACTER SET utf8mb4;
USE aptdb;

CREATE TABLE IF NOT EXISTS residents (
  resident_id  VARCHAR(20) PRIMARY KEY,
  name         VARCHAR(100) NOT NULL,
  apartment_no VARCHAR(20)  NOT NULL,
  phone        VARCHAR(15)  NOT NULL,
  email        VARCHAR(100) NOT NULL UNIQUE,
  password     VARCHAR(50)  NOT NULL,
  role         VARCHAR(10)  DEFAULT 'RESIDENT'
);

CREATE TABLE IF NOT EXISTS requests (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  resident_id VARCHAR(20)   NOT NULL,
  category    VARCHAR(40)   NOT NULL,
  description VARCHAR(1000) NOT NULL,
  priority    VARCHAR(10)   NOT NULL,
  status      VARCHAR(20)   DEFAULT 'Pending',
  submit_date DATE          NOT NULL,
  remarks     VARCHAR(1000),
  FOREIGN KEY (resident_id) REFERENCES residents(resident_id)
);

INSERT IGNORE INTO residents (resident_id, name, apartment_no, phone, email, password, role)
VALUES ('MGR001', 'Manager', 'OFFICE', '9999999999', 'manager@apt.com', 'manager123', 'MANAGER');
