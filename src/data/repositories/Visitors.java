package data.repositories;


import data.model.Resident;
import data.model.Visitor;

import java.util.ArrayList;
import java.util.List;

public class Visitors implements VisitorsRepo {
    private List<Visitor> visitors = new ArrayList<>();


    @Override
    public List<Visitor> findAll() {
        return this.visitors;
    }

    @Override
    public Visitor findById(int id) {
        for (Visitor visitor : this.visitors) {
            if (visitor.getId() == id) {
                return visitor;
            }
        }
        return null;
    }

    @Override
    public Visitor save(Visitor visitor) {
        visitor.setId(this.visitors.size()+1);
        visitors.add(visitor);
        return visitor;
    }

    @Override
    public void delete(Visitor visitor) {
        visitors.remove(visitor);
    }

    @Override
    public void deleteById(int id) {
        this.visitors.removeIf(resident -> resident.getId() == id);
    }

    @Override
    public int numbersOfResidents() {
        return this.visitors.size();
    }

    @Override
    public void deleteAll() {
        visitors.clear();
    }
}
