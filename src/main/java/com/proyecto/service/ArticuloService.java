package com.proyecto.service;

@Service
public class ArticuloService {

    @Autowired
    private ArticuloRepository repo;

    public void crearArticulo(Articulo articulo) {
        repo.save(articulo);
    }

    public List<Articulo> listar() {
        return repo.findAll();
    }

    public Articulo buscar(int id) {
        return repo.findById(id);
    }

    public void borrar(int id) {
        repo.delete(id);
    }
}
