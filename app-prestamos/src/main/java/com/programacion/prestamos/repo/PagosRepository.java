package com.programacion.prestamos.repo;

import com.programacion.prestamos.db.Pagos;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class PagosRepository implements PanacheRepositoryBase<Pagos,Integer> {

    public List<Pagos> findByPrestamoId(Integer prestamoId) {
        return list("prestamos.id", prestamoId);
    }

}
