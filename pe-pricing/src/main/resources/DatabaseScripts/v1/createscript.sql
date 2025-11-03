CREATE TABLE price (
    -- The 'id' column, matching JPA @Id and @GeneratedValue(strategy = GenerationType.AUTO)
    -- 'BIGSERIAL' is the PostgreSQL idiomatic way to create an auto-incrementing BIGINT primary key.
    id BIGSERIAL PRIMARY KEY,
    
  
    name VARCHAR(255) NOT NULL,
    
  
    price DOUBLE PRECISION NOT NULL
);