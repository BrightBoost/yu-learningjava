-- 1. Add a new supplier.
INSERT INTO suppliers (CompanyName, ContactName, Country)
VALUES ('Dutch baking pro', 'Maaike', 'Netherlands');

-- 2. Add a new product provided by that supplier
INSERT INTO products (
    ProductName,
    SupplierID,
    CategoryID,
    QuantityPerUnit,
    UnitPrice,
    UnitsInStock,
    UnitsOnOrder,
    ReorderLevel,
    Discontinued
)
VALUES (
    'Developer Coffee',
    @supplier_id,
    1,
    '10 bags x 500 g',
    20.00,
    50,
    0,
    10,
    0
);
-- 3. List all products and their suppliers.
-- 4. Raise the price of your new product by 15%.
-- 5. List the products and prices of all products from that supplier.
-- 6. Delete the new product.
-- 7. Delete the new supplier.
-- 8. List all products.
-- 9. List all suppliers.