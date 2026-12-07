package principal;

import dao.CategoriaMovimientoDAO;
import java.util.List;
import modelo.CategoriaMovimiento;

public class Main {

    public static void main(String[] args) {
        CategoriaMovimientoDAO dao = new CategoriaMovimientoDAO();

        // 1. Insertar (CREATE)
        CategoriaMovimiento nueva = new CategoriaMovimiento(
                "Fertilizantes orgánicos",
                "Egreso",
                "Compra de abonos y fertilizantes para cultivos",
                "Activo"
        );
        System.out.println("Insertado: " + dao.insertarCategoria(nueva));

        // 2. Consultar (READ)
        List<CategoriaMovimiento> categorias = dao.listarCategorias();
        System.out.println("--- Lista de categorías ---");
        for (CategoriaMovimiento c : categorias) {
            System.out.println(c);
        }

        // 3. Actualizar (UPDATE)
        if (!categorias.isEmpty()) {
            CategoriaMovimiento primera = categorias.get(0);
            primera.setDescripcion("Categoría actualizada desde módulo JDBC Agrofin");
            System.out.println("Actualizado: " + dao.actualizarCategoria(primera));
        }

        // 4. Eliminar (DELETE)
        if (!categorias.isEmpty()) {
            int ultimoId = categorias.get(categorias.size() - 1).getIdCategoria();
            System.out.println("Eliminado ID " + ultimoId + ": " + dao.eliminarCategoria(ultimoId));
        }
    }
}