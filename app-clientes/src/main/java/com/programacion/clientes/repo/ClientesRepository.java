package com.programacion.clientes.repo;

import com.programacion.clientes.db.Clientes;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;

public class ClientesRepository implements PanacheRepositoryBase<Clientes,Integer> {
}
