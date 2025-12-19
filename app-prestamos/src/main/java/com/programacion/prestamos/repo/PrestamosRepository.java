package com.programacion.prestamos.repo;

import com.programacion.prestamos.db.Prestamos;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class PrestamosRepository implements PanacheRepositoryBase<Prestamos,Integer> {

    public List<Prestamos> findByClienteId(Long clienteId) {
        return list("clienteId", clienteId);
    }
}
