
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class StudentDAO implements  AutoCloseable{

    private Connection connection;

    // Constructor: connect to database
    public StudentDAO() throws SQLException {

        String url = "jdbc:sqlite:students.db";

        connection = DriverManager.getConnection(url);

        createTable();
    }

    // Create table
    private void createTable() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS students (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    age INTEGER
                )
                """;

        try(PreparedStatement statement =
                connection.prepareStatement(sql)){

        statement.executeUpdate();
    }
        }

    // CREATE: Insert student
    public void addStudent(Student student) throws SQLException {

        String sql =
                "INSERT INTO students (name, age) VALUES (?, ?)";

       try ( PreparedStatement statement =
                connection.prepareStatement(sql)){

        statement.setString(1, student.getName());
        statement.setInt(2, student.getAge());

        statement.executeUpdate();

        System.out.println("Student added!");
    }
    }
    // READ: Get all students
    public List<Student> getAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

     try (   PreparedStatement statement =
                connection.prepareStatement(sql);

        ResultSet result = statement.executeQuery()){

        while (result.next()) {

            int id = result.getInt("id");
            String name = result.getString("name");
            int age = result.getInt("age");

            Student student = new Student(id, name, age);

            students.add(student);
        }
     }

        return students;
    }

    // UPDATE: Change student age
    public void updateStudent(int id, int newAge)
            throws SQLException {

        String sql =
                "UPDATE students SET age = ? WHERE id = ?";

     try (   PreparedStatement statement =
                connection.prepareStatement(sql)){

        statement.setInt(1, newAge);
        statement.setInt(2, id);

        int rows = statement.executeUpdate();
        if (rows > 0) {
            System.out.println("Student updated!");
        } else {
            System.out.println("Student not found!");
        }
      
        
    }}

    // DELETE: Remove student
    public void deleteStudent(int id) throws SQLException {

        String sql = "DELETE FROM students WHERE id = ?";

    try (PreparedStatement statement =
                connection.prepareStatement(sql)){

        statement.setInt(1, id);

        int rows = statement.executeUpdate();
        if (rows > 0) {
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found!");
        }
    }
    }
    // Close connection
    @Override 
    public void close() throws SQLException {
        connection.close();
    }
}
