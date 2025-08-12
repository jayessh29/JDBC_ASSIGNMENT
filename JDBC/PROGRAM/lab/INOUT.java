// Create a stored procedure in MySQL with IN and OUT parameters. 

package lab;

CREATE TABLE employees (
	    id INT PRIMARY KEY AUTO_INCREMENT,
	    fname VARCHAR(50),
	    lname VARCHAR(50),
	    salary DOUBLE
	);

	INSERT INTO employees (fname, lname, salary) 
	VALUES 
	('John', 'Doe', 50000),
	('Jane', 'Smith', 60000);
	Now create the stored procedure:

	sql
	Copy
	Edit
	DELIMITER //
	CREATE PROCEDURE getEmployeeFullName(
	    IN emp_id INT,
	    OUT full_name VARCHAR(100)
	)
	BEGIN
	    SELECT CONCAT(fname, ' ', lname) INTO full_name
	    FROM employees
	    WHERE id = emp_id;
	END //
	DELIMITER ;