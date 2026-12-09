-- List the product id, product name, unit price and category name of all products.
-- Order by category name and within that, by product name.
SELECT ProductId, ProductName, UnitPrice, p.CategoryId, CategoryName
FROM northwind.Products AS p
JOIN northwind.Categories AS c
ON p.CategoryId = c.CategoryId
ORDER BY CategoryName, ProductName;

-- List the product id, product name, unit price and supplier name of all products
-- that cost more than $75. Order by product name.
SELECT ProductId, ProductName, UnitPrice, p.SupplierId, CompanyName
FROM northwind.Products AS p
JOIN northwind.Suppliers AS s
ON p.SupplierId = s.SupplierId
WHERE UnitPrice >= 75
ORDER BY ProductName;

-- List the product id, product name, unit price, category name, and supplier name
-- of every product. Order by product name.
SELECT ProductId, ProductName, UnitPrice, p.CategoryId, CategoryName, p.SupplierId, CompanyName
FROM northwind.Products AS p
JOIN northwind.Categories AS c
ON p.CategoryId = c.CategoryId
JOIN northwind.Suppliers AS s
ON p.SupplierId = s.SupplierId
ORDER BY ProductName;


-- What is the product name(s) and categories of the most expensive products?
-- HINT: Find the max price in a subquery and then use that in your more complex
-- query that joins products with categories.
SELECT ProductId, ProductName, UnitPrice, p.CategoryId, CategoryName
FROM northwind.Products AS p
JOIN northwind.Categories AS c
ON p.CategoryId = c.CategoryId
WHERE UnitPrice = (
	SELECT MAX(UnitPrice)
	FROM northwind.products
);

-- List the order id, ship name, ship address, and shipping company name of every
-- order that shipped to Germany.
SELECT OrderID, ShipAddress, ShipVia, CompanyName
FROM northwind.orders AS o
JOIN northwind.shippers AS s
ON o.ShipVia = s.ShipperID
WHERE ShipCountry = 'Germany';

-- List the order id, order date, ship name, ship address of all orders that ordered
-- "Sasquatch Ale
SELECT o.OrderID, OrderDate, ShipName, ShipAddress
FROM northwind.orders AS o
JOIN northwind.`order details` AS od
ON o.OrderID = od.OrderID
JOIN northwind.products AS p
ON od.ProductID = p.ProductID
WHERE p.ProductName = 'Sasquatch Ale';