CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       first_name VARCHAR(255),
                       last_name VARCHAR(255),
                       role VARCHAR(50) NOT NULL
);

CREATE TABLE listings (
                          id BIGSERIAL PRIMARY KEY,
                          title VARCHAR(255),
                          description TEXT,
                          price DOUBLE PRECISION,
                          type VARCHAR(50),
                          status VARCHAR(50),
                          city VARCHAR(255),
                          owner_id BIGINT,
                          FOREIGN KEY (owner_id) REFERENCES users(id)
);

CREATE TABLE requests (
                          id BIGSERIAL PRIMARY KEY,
                          type VARCHAR(50),
                          status VARCHAR(50),
                          message TEXT,
                          user_id BIGINT,
                          listing_id BIGINT,
                          FOREIGN KEY (user_id) REFERENCES users(id),
                          FOREIGN KEY (listing_id) REFERENCES listings(id)
);

CREATE TABLE deals (
                       id BIGSERIAL PRIMARY KEY,
                       status VARCHAR(50),
                       request_id BIGINT UNIQUE,
                       listing_id BIGINT,
                       FOREIGN KEY (request_id) REFERENCES requests(id),
                       FOREIGN KEY (listing_id) REFERENCES listings(id)
);

CREATE TABLE payments (
                          id BIGSERIAL PRIMARY KEY,
                          amount DOUBLE PRECISION,
                          status VARCHAR(50),
                          deal_id BIGINT UNIQUE,
                          FOREIGN KEY (deal_id) REFERENCES deals(id)
);