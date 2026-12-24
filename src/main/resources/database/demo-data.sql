INSERT INTO product_category (nome)
SELECT 'Farmaco' WHERE NOT EXISTS (
    SELECT 1 FROM product_category WHERE nome = 'Farmaco'
);
INSERT INTO product_category (nome)
SELECT 'Vino' WHERE NOT EXISTS (
    SELECT 1 FROM product_category WHERE nome = 'Vino'
);