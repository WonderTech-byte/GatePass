package data.repositories;

import data.model.Resident;

import java.util.List;

public interface ResidentRepo {

    List<Resident> findAll();
    Resident findById(int id);
    Resident save(Resident resident);
    void delete(Resident resident);
    void deleteById(int id);
    int numbersOfResidents();
    void deleteAll();
}
