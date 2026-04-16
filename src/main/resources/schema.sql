DROP TABLE IF EXISTS evaluations;
DROP TABLE IF EXISTS bids;
DROP TABLE IF EXISTS tenders;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id INT PRIMARY KEY AUTO_INCREMENT,
                       username VARCHAR(255) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       firstname VARCHAR(255) NOT NULL,
                       lastname VARCHAR(255) NOT NULL,
                       phone VARCHAR(255) NOT NULL,
                       email VARCHAR(255) UNIQUE,
                       role VARCHAR(100)
);

CREATE TABLE tenders (
                         id INT PRIMARY KEY AUTO_INCREMENT,
                         title VARCHAR(255) NOT NULL,
                         description TEXT,
                         deadline TIMESTAMP,
                         status VARCHAR(50),
                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         created_by INT
);

CREATE TABLE bids (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      tender_id INT,
                      vendor_id INT,
                      amount VARCHAR(50),
                      proposal TEXT,
                      status VARCHAR(50)
);

CREATE TABLE evaluations (
                             id INT PRIMARY KEY AUTO_INCREMENT,
                             bid_id INT UNIQUE,
                             score INT,
                             remarks VARCHAR(255)
);

-- Tender → User
ALTER TABLE tenders
    ADD CONSTRAINT fk_tender_user
        FOREIGN KEY (created_by) REFERENCES users(id);

-- Bid → Tender
ALTER TABLE bids
    ADD CONSTRAINT fk_tender_bid
        FOREIGN KEY (tender_id) REFERENCES tenders(id);

-- Bid → User (Vendor)
ALTER TABLE bids
    ADD CONSTRAINT fk_tender_vendor
        FOREIGN KEY (vendor_id) REFERENCES users(id);

-- Evaluation → Bid (one-to-one)
ALTER TABLE evaluations
    ADD CONSTRAINT fk_bid
        FOREIGN KEY (bid_id) REFERENCES bids(id);