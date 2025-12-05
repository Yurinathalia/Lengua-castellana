package main.java.repository;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import main.java.bd.Conexion;
import main.java.model.Curso;

public class CursoDAO {

    public int crear(Curso curso) throws SQLException {
        if (curso.getTitulo() == null || curso.getTitulo().trim().isEmpty())
            throw new SQLException("Este título está vaio");

        String checkCat = "SELECT id FROM categoria WHERE id = ?";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(checkCat)) {
            preparedStatement.setInt(1, curso.getCategoriaId());
            ResultSet resultSet = preparedStatement.executeQuery();
            if (!resultSet.next())
                throw new SQLException("Categoría no existe");
        }

        String sql = "INSERT INTO curso(titulo, descripcion, categoria_id) VALUES(?,?,?)";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, curso.getTitulo());
            preparedStatement.setString(2, curso.getDescripcion());
            preparedStatement.setInt(3, curso.getCategoriaId());
            preparedStatement.executeUpdate();
            ResultSet resultSet = preparedStatement.getGeneratedKeys();

            if (resultSet.next())
                return resultSet.getInt(1);
            return -1;
        }

    }

    public List<Curso> listar() throws SQLException {
    String sql = "SELECT c.id, c.titulo, c.descripcion, c.categoria_id, cat.nombre as categoria " +
                 "FROM curso c JOIN categoria cat ON c.categoria_id = cat.id ORDER BY c.id";

    List<Curso> res = new ArrayList<>();

    try (Connection connection = Conexion.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql);
         ResultSet resultSet = preparedStatement.executeQuery()) {

        while (resultSet.next()) {
            Curso curso = new Curso(
                resultSet.getInt("id"),
                resultSet.getString("titulo"),
                resultSet.getString("descripcion"),
                resultSet.getInt("categoria_id")
            );

            res.add(curso);
        }
    }
    return res;
}


    //
    public Curso buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM curso WHERE id = ?";
        try(Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()) return new Curso(resultSet.getInt("id"), resultSet.getString("titulo"), resultSet.getString("descripcion"), resultSet.getInt("categoria_id"));
            }
        }
        return null;
    }

    public void actualizar(Curso curso) throws SQLException {
        if(curso.getTitulo()==null || curso.getTitulo().trim().isEmpty()) throw new SQLException("Título vacío");
        String sql = "UPDATE curso SET titulo = ?, descripcion = ?, categoria_id = ? WHERE id = ?";
        try(Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1, curso.getTitulo());
            preparedStatement.setString(2, curso.getDescripcion());
            preparedStatement.setInt(3, curso.getCategoriaId());
            preparedStatement.setInt(4, curso.getId());
            preparedStatement.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM curso WHERE id = ?";
        try(Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }

}
