CREATE TABLE tb_foods(
    id UUID PRIMARY KEY,
    name TEXT NOT NULL,
    img_url TEXT NOT NULL,
    description TEXT NOT NULL,
    category TEXT NOT NULL,
    price DECIMAL(15, 2)
);