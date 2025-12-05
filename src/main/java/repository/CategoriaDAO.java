package main.java.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import main.java.bd.Conexion;
import main.java.model.Categoria;

public class CategoriaDAO {

    public int crear(Categoria categoria) throws SQLException {
        if (categoria.getNombre() == null || categoria.getNombre().trim().isEmpty())
            throw new SQLException("El nombre de categoria está vacío");

        String check = "SELECT id FROM categoria WHERE nombre = ?";

        // Valida si existe una categoria
        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(check)) {

            preparedStatement.setString(1, categoria.getNombre());
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next())
                throw new SQLException("Ya existe la categoría con ese mismo nombre");
        }

        // se innserta la nueva categoría si no existe
        String sql = "INSERT INTO categoria(nombre) VALUES(?)";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, categoria.getNombre());
            return preparedStatement.executeUpdate();
        }
    }

public List<Categoria> listar() throws SQLException {
    String sql = "SELECT * FROM categoria ORDER BY id";
    List<Categoria> resuList new ArrayList<>();

    try(Connection connection = Conexion.getConnection();
    PreparedStatement preparedStatement = connection.prepareStatement(sql);
    ResultSet resultSet = preparedStatement.executeQuery()){
        while (resultSet.next()) resuList.add (new Categoria(resultSet.getInt("id"), resultSet.getString("nombre")));
         
            
        }
        return resuList;
}

    public Categoria buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM categoria WHERE id = ?";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next())
                    return new Categoria(resultSet.getInt(id), resultSet.getString("nombre"));
            }

        }
        return null;
    }

    public void actualizar(Categoria categoria) throws SQLException {
        if (categoria.getNombre() == null || categoria.getNombre().trim().isEmpty())
            throw new SQLException("El nombre está vacio");
        String sql = "UPDATE categoria SET nombre = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, categoria.getNombre());
            preparedStatement.setInt(2, categoria.getId());
            preparedStatement.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException{
        String sql = "DELETE FROM categoria WHERE id = ?";
    }

}