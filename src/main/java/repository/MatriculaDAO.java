package main.java.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import main.java.bd.Conexion;

public class MatriculaDAO {

    public void matricular(int estudianteId, int cursoId) throws SQLException {
        // aqui se valida la existencia
        // son variables
        String chkEstudiante = "SELECT id FROM estudiante WHERE id = ?";
        String chkCurso = "SELECT id FROM curso WHERE id = ?";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement estNo = connection.prepareStatement(chkEstudiante);
                PreparedStatement curNo = connection.prepareStatement(chkCurso)) {

            estNo.setInt(1, estudianteId);

            try (ResultSet resultSet = estNo.executeQuery()) {
                if (!resultSet.next())
                    throw new SQLException("Este estudiante no existe");
            }
            curNo.setInt(1, cursoId);

            try (ResultSet resultSet = curNo.executeQuery()) {
                if (!resultSet.next())
                    throw new SQLException("El curso no existe");
            }
        }

        String sql = "INSERT INTO estudiantes_cursos(estudiante_id, curso_id) VALUES(?,?)";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, estudianteId);
            preparedStatement.setInt(2, cursoId);
            preparedStatement.executeUpdate();
        }
    }

    public List<Integer> cursosDeEstudiante(int estudianteId) throws SQLException {
        String sql = "SELECT curso_id FROM estudiantes_cursos WHERE estudiante_id = ?";
        List<Integer> res = new ArrayList<>();

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, estudianteId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next())
                    resultSet.add(resultSet.getInt("El id del curso es: "));
            }
        }
        return res;
    }

}
