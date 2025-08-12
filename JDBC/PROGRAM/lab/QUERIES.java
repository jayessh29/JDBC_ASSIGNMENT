package lab;

//Write SQL queries for: 
//Inserting a record into a table. 
//Updating specific fields of a record. 
//Selecting records based on certain conditions. 
//Deleting specific records. 


Insert a record


INSERT INTO employees (name, salary) VALUES ('Michael Scott', 90000);


Update specific fields


UPDATE employees SET salary = 95000 WHERE name = 'Michael Scott';


Select with condition


SELECT * FROM employees WHERE salary > 50000;


Delete specific record


DELETE FROM employees WHERE name = 'Michael Scott';