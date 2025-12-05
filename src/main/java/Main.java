package main.java.Main;

import java.util.List;
import java.util.Scanner;

import main.java.model.Categoria;
import main.java.model.Curso;
import main.java.model.Estudiante;
import main.java.repository.CategoriaDAO;
import main.java.repository.CursoDAO;
import main.java.repository.EstudianteDAO;
import main.java.repository.MatriculaDAO;

public class Main {

    private static final Scanner Scanner = new Scanner(System.in);

    public static void main(String[] args) {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        CursoDAO cursoDAO = new CursoDAO();
        EstudianteDAO estudianteDAO = new EstudianteDAO();
        MatriculaDAO matriculaDAO = new MatriculaDAO();

        while (true) {
            try {
                System.out.println("--- Plataforma de estudios de Lengua Castellana ---");
                System.out.println("1. Crear categoría como por ejemplo: Gramática");
                System.out.println("2. Listar categorías");
                System.out.println("3. Consultar categoría por ID");
                System.out.println("4. Actualizar categoría");
                System.out.println("5. Eliminar categoría");
                System.out.println("6. Crear curso (ej: 'Ortografía básica')");
                System.out.println("7. Listar cursos");
                System.out.println("8. Consultar curso por ID");
                System.out.println("9. Actualizar curso");
                System.out.println("10. Eliminar curso");
                System.out.println("11. Crear estudiante");
                System.out.println("12. Listar estudiantes");
                System.out.println("13. Consultar estudiante por ID");
                System.out.println("14. Actualizar estudiante");
                System.out.println("15. Eliminar estudiante");
                System.out.println("16. Matricular estudiante en curso");
                System.out.println("17. Listar cursos de un estudiante");
                System.out.println("0. Salir");
                System.out.print("Elige opción: ");

                int opción = Integer.parseInt(Scanner.nextLine());
                if (opción == 0)
                    break;

                switch (opción) {
                    case 1 -> {
                        System.out.print("Nombre categoría: ");
                        String nombre = Scanner.nextLine().trim();
                        int id = categoriaDAO.crear(new categoria(nombre));
                        System.out.println("Creada con id: " + id);
                    }
                    case 2 -> categoriaDAO.listar().forEach(System.out::println);
                    case 3 -> {
                        System.out.print("ID categoría: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        System.out.println(categoriaDAO.buscarPorId(id));
                    }
                    case 4 -> {
                        System.out.print("ID categoría a actualizar: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        System.out.print("Nuevo nombre: ");
                        String nom = Scanner.nextLine();
                        Categoria c = new Categoria(id, nom);
                        categoriaDAO.actualizar(c);
                        System.out.println("Actualizada.");
                    }
                    case 5 -> {
                        System.out.print("ID categoría a eliminar: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        categoriaDAO.eliminar(id);
                        System.out.println("Eliminada.");
                    }
                    case 6 -> {
                        System.out.print("Título curso: ");
                        String t = Scanner.nextLine();
                        System.out.print("Descripción: ");
                        String d = Scanner.nextLine();
                        System.out.print("ID categoría: ");
                        int cid = Integer.parseInt(Scanner.nextLine());
                        int newid = cursoDAO.crear(new curso(t, d, cid));
                        System.out.println("Curso creado id: " + newid);
                    }
                    case 7 -> cursoDAO.listar().forEach(System.out::println);
                    case 8 -> {
                        System.out.print("ID curso: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        System.out.println(cursoDAO.buscarPorId(id));
                    }
                    case 9 -> {
                        System.out.print("ID curso a actualizar: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        System.out.print("Nuevo título: ");
                        String t = Scanner.nextLine();
                        System.out.print("Nueva descripción: ");
                        String d = Scanner.nextLine();
                        System.out.print("Nueva categoría ID: ");
                        int cid = Integer.parseInt(Scanner.nextLine());
                        Curso curso = new Curso(id, t, d, cid);
                        cursoDAO.actualizar(curso);
                        System.out.println("Actualizado.");
                    }
                    case 10 -> {
                        System.out.print("ID curso a eliminar: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        cursoDAO.eliminar(id);
                        System.out.println("Eliminado.");
                    }
                    case 11 -> {
                        System.out.print("Nombre estudiante: ");
                        String n = Scanner.nextLine();
                        System.out.print("Email: ");
                        String e = Scanner.nextLine();
                        int nid = estudianteDAO.crear(new estudiante(n, e));
                        System.out.println("Estudiante creado id: " + nid);
                    }
                    case 12 -> estudianteDAO.listar().forEach(System.out::println);
                    case 13 -> {
                        System.out.print("ID estudiante: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        System.out.println(estudianteDAO.buscarPorId(id));
                    }
                    case 14 -> {
                        System.out.print("ID estudiante a actualizar: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        System.out.print("Nuevo nombre: ");
                        String n = Scanner.nextLine();
                        System.out.print("Nuevo email: ");
                        String em = Scanner.nextLine();
                        Estudiante es = new Estudiante(id, n, em);
                        estudianteDAO.actualizar(es);
                        System.out.println("Actualizado.");
                    }
                    case 15 -> {
                        System.out.print("ID estudiante a eliminar: ");
                        int id = Integer.parseInt(Scanner.nextLine());
                        estudianteDAO.eliminar(id);
                        System.out.println("Eliminado.");
                    }
                    case 16 -> {
                        System.out.print("ID estudiante: ");
                        int eid = Integer.parseInt(Scanner.nextLine());
                        System.out.print("ID curso: ");
                        int cid = Integer.parseInt(Scanner.nextLine());
                        matriculaDAO.matricular(eid, cid);
                        System.out.println("Matriculado.");
                    }
                    case 17 -> {
                        System.out.print("ID estudiante: ");
                        int eid = Integer.parseInt(Scanner.nextLine());
                        List<Integer> cursos = matriculaDAO.cursosDeEstudiante(eid);
                        System.out.println("Cursos inscritos: " + cursos);
                    }
                    default -> System.out.println("Opción no válida.");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
        System.out.println("Que tenga un buen día.");
    }
}