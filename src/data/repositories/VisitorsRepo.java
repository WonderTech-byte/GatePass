package data.repositories;

import data.model.Resident;
import data.model.Visitor;

import java.util.List;

public interface VisitorsRepo {
    List<Visitor> findAll();
    Visitor findById(int id);
    Visitor save(Visitor visitor);
    void delete(Visitor visitor);
    void deleteById(int id);
    int numbersOfResidents();
    void deleteAll();
}
