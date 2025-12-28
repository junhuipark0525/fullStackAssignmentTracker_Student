CREATE TABLE login (
	id INT AUTO_INCREMENT PRIMARY KEY,
    firstName varchar(30),
    lastName varchar(100),
    gradeLevel ENUM ('9', '10', '11', '12') NOT NULL,
	class1 ENUM('Cloud', 'Embedded', 'CSA', 'CSP', 'IST'),
    class2 ENUM('Cloud', 'Embedded', 'CSA', 'CSP', 'IST'),
    doubleHitter boolean,
    studentId int UNIQUE,
    password varchar(100)
);

CREATE TABLE assignment (
	id INT AUTO_INCREMENT PRIMARY KEY,
    studentId int,
	assignmentName varchar(150),
    assignmentDetail LONGTEXT,
    assignmentGrade int,
    weight ENUM('Major', 'Minor', 'Practice'),
    class ENUM('Cloud', 'Embedded', 'CSA', 'CSP', 'IST'),
    dueDate DATETIME
);

CREATE TABLE grades (
    studentId INT,
    assignmentId INT,
    grade DECIMAL(5,2),
    PRIMARY KEY (studentId, assignmentId),
    FOREIGN KEY (studentId) REFERENCES login(studentId),
    FOREIGN KEY (assignmentId) REFERENCES assignment(id)
);



SELECT * FROM login;
SELECT * FROM assignment;
SELECT * FROM grades;

USE smfStudent;

SELECT assignmentName, assignmentGrade, assignmentDetail, weight, dueDate FROM assignment;

SELECT 
	assignment.assignmentName, 
	assignment.assignmentGrade, 
	assignment.assignmentDetail, 
	assignment.weight, assignment.class, 
	assignment.dueDate, 
	DATEDIFF(assignment.dueDate, NOW()) AS daysRemaining,
    CASE 
		WHEN assignment.assignmentGrade IS NOT NULL THEN 'Completed'
		WHEN assignment.dueDate < NOW() THEN 'Overdue'
        WHEN DATEDIFF(assignment.dueDate, NOW()) <= 3 THEN 'Due Soon'
        ELSE 'Upcoming'
	END AS status
FROM assignment WHERE studentId = ?;

INSERT INTO login (firstName, lastName, gradeLevel, class1, class2, doubleHitter, studentId, password) VALUES ('Junhui', 'Park', '11', 'CSA', 'CSP', True, 203389097, '203389097');
INSERT INTO login (firstName, lastName, gradeLevel, class1, doubleHitter, studentId, password) VALUES ('Susmita', 'Dhar', '11', 'CSA', False, 123456789, '123456789');



INSERT INTO assignment (assignmentName, assignmentDetail, weight, class, duedate) VALUES ('CSA Master Project Proposal', 'Submit a PDF of your proposal', 'Major', 'CSA', '2025-05-13 23:59:59');
INSERT INTO assignment (assignmentName, assignmentDetail, weight, class, duedate) VALUES ('CSP Master Project Proposal', 'Submit a PDF of your proposal', 'Major', 'CSP', '2025-05-13 23:59:59');
INSERT INTO assignment (assignmentName, assignmentDetail, weight, class, duedate) VALUES ('CSA Master Project Presentation', 'Present your master project', 'Minor', 'CSA', '2025-05-15 23:59:59');
INSERT INTO assignment (assignmentName, assignmentDetail, weight, class, duedate) VALUES ('CSP my birthday', 'I will be turning...', 'Practice', 'CSA', '2025-05-25 23:59:59');



-- Junhui Park gets 98 on assignment 1
INSERT INTO grades (studentId, assignmentId, grade) VALUES (203389097, 1, 98.0);
INSERT INTO grades (studentId, assignmentId, grade) VALUES (203389097, 3, 100.0);
INSERT INTO grades (studentId, assignmentId, grade) VALUES (203389097, 4, 96.0);


-- Susmita gets 85 on the same assignment
INSERT INTO grades (studentId, assignmentId, grade) VALUES (123456789, 1, 85.0);
INSERT INTO grades (studentId, assignmentId, grade) VALUES (123456789, 2, 85.0);
INSERT INTO grades (studentId, assignmentId, grade) VALUES (123456789, 3, 100.0);


DROP TABLE assignment;
DROP TABLE login;

