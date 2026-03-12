package data.repositories;

import data.model.GatePass;

import java.util.List;

public interface GatePassRepo {

    List<GatePass> getAll();

    GatePass findById(int id);

    GatePass save(GatePass gatePass);

    void delete(GatePass gatePass);

    void deleteById(int id);

    void deleteAll();


}