package com.proyecto.controller;

@RestController
@RequestMapping("/articulos")
public class ArticuloController {

    @Autowired
    private ArticuloService service;

    @PostMapping
    public void crear(@RequestBody Articulo articulo) {
        service.crearArticulo(articulo);
    }

    @GetMapping
    public List<Articulo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Articulo obtener(@PathVariable int id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable int id) {
        service.borrar(id);
    }
}
