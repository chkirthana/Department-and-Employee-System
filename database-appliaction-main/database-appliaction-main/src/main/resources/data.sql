-- Insert default departments using INSERT IGNORE to prevent duplicate key errors on restart
INSERT IGNORE INTO department (id, name, location) VALUES (1, 'Engineering', 'New York');
INSERT IGNORE INTO department (id, name, location) VALUES (2, 'Human Resources', 'London');
INSERT IGNORE INTO department (id, name, location) VALUES (3, 'Marketing', 'San Francisco');

-- Insert default employees
INSERT IGNORE INTO employee (id, name, salary, department_id) VALUES (1, 'Alice Smith', 95000.0, 1);
INSERT IGNORE INTO employee (id, name, salary, department_id) VALUES (2, 'Bob Johnson', 72000.0, 2);
