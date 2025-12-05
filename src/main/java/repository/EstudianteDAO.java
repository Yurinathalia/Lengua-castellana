package main.java.repository;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import main.java.bd.Conexion;
import main.java.model.Estudiante;

public class EstudianteDAO {

    public int crear(Estudiante estudiante) throws SQLException {
        if (estudiante.getNombre() == null || estudiante.getNombre().trim().isEmpty())
            throw new SQLException("El nombre está vacio: ");
        if (estudiante.getEmail() == null || estudiante.getEmail().trim().isEmpty())
            throw new SQLException("El email está vacio");
        String check = "SELECT id FROM estudiante WHERE email = ?";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(check)) {
            preparedStatement.setString(1, estudiante.getEmail());
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next())
                throw new SQLException("El email ya está registrado");
        }

String sql = "INSERT INTO estudiante(nombre, email) VALUES(?,?)";
try(Connection connection Conexion.getConnection();
PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
    preparedStatement.setString(1, estudiante.getNombre());
    preparedStatement.setString(2, estudiante.getEmail());
    preparedStatement.executeUpdate();
    ResultSet resultSet = preparedStatement.getGeneratedKeys();

    if(resultSet.next()) return resultSet.getInt(1);
    return -1;
}

    }

    public List<Estudiante> listar() throws SQLException {
        String sql = "SELECT * FROM estudiante ORDER BY id";
        List<Estudiante> resuList = new ArrayList<>();
        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next())
                resultSet.add(new Estudiante(resultSet.getInt("id"), resultSet.getString("nombre"),
                        resultSet.getString("email")));
        }
        return resuList;
    }

    public Estudiante buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM estudiante WHERE id = ?";
        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next())
                    return new Estudiante(resultSet.getInt("id"), resultSet.getString("nombre"),
                            resultSet.getString("email"));
            }
        }
        return null;
    }

    public void actualizar(Estudiante estudiante) throws SQLException {
        if (estudiante.getNombre() == null || estudiante.getNombre().trim().isEmpty())
            throw new SQLException("El nombre está vacío");
        if (estudiante.getEmail() == null || estudiante.getEmail().trim().isEmpty())
            throw new SQLException("Email vacío");
        String check = "SELECT id FROM estudiante WHERE email = ? AND id <> ?";
        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(check)) {
            preparedStatement.setString(1, estudiante.getEmail());
            preparedStatement.setInt(2, estudiante.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next())
                throw new SQLException("Email ya registrado por otro estudiante");
        }
        String sql = "UPDATE estudiante SET nombre = ?, email = ? WHERE id = ?";
        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, estudiante.getNombre());
            preparedStatement.setString(2, estudiante.getEmail());
            preparedStatement.setInt(3, estudiante.getId());
            preparedStatement.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM estudiante WHERE id = ?";
        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }

}
