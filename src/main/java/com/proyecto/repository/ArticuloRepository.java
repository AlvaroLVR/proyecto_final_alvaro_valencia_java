package com.proyecto.repository;

@Repository
public class ArticuloRepository {
    private List<Articulo> articulos = new ArrayList<>();

    public List<Articulo> findAll() {
        return articulos;
    }

    public void save(Articulo articulo) {
        articulos.add(articulo);
    }

    public Articulo findById(int id) {
        return articulos.stream()
            .filter(a -> a.getId() == id)
            .findFirst()
            .orElse(null);
    }

    public void delete(int id) {
        articulos.removeIf(a -> a.getId() == id);
    }
}
