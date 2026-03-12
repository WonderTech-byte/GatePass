package data.repositories;

import data.model.Resident;

import java.util.ArrayList;
import java.util.List;

public class Residents implements ResidentRepo {

    private int numbersOfResidents = 0;
    private  static List<Resident> residents = new ArrayList<>();


    @Override
    public List<Resident> findAll() {
        return this.residents;
    }

    @Override
    public Resident findById(int id) {
        for (Resident resident : this.residents) {
            if (resident.getId() == id) {
                return resident;
            }
        }
        return null;
    }

    @Override
    public Resident save(Resident resident) {
        resident.setId(this.residents.size()+1);
        residents.add(resident);
        this.numbersOfResidents++;
        return resident;
    }

    @Override
    public void delete(Resident resident) {
        residents.remove(resident);
    }

    @Override
    public void deleteById(int id) {
        this.residents.removeIf(resident -> resident.getId() == id);
    }

    @Override
    public int numbersOfResidents() {
        return this.numbersOfResidents;
    }

    @Override
    public void deleteAll() {
        residents.clear();
    }
}
