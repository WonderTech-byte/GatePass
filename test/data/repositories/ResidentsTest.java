package data.repositories;


import data.model.Resident;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

class ResidentsTest {

    ResidentRepo residents;

    @BeforeEach
    void setUp() {
        residents =  new Residents();
    }

    @Test
    public void test_repository_initial_state() {
        assertEquals(0, residents.findAll().size());
    }

    @Test
    public void test_save_returns_resident() {
        assertEquals(0, residents.findAll().size());
        Resident resident = new Resident();
        Resident saveResident =  residents.save(resident);
        assertEquals(resident.getId(), saveResident.getId());
    }

    @Test
    public void test_size_of_repo_after_saving_resident(){
        assertEquals(0, residents.findAll().size());
        Resident resident = new Resident();
        residents.save(resident);
        assertEquals(1, residents.numbersOfResidents());
    }

    @Test
    public void test_find_by_id_returns_resident() {
        assertEquals(0, residents.findAll().size());
        Resident resident = new Resident();
        resident.setFullName("Resident");
        residents.save(resident);
        assertEquals("Resident", residents.findById(1).getFullName());

    }

    @Test
    public void test_retrieve_by_id_returns_resident() {
        assertEquals(0, residents.findAll().size());
        Resident resident = new Resident();
        residents.save(resident);
        Resident savedResident = new  Resident();
        residents.save(savedResident);
        savedResident.setFullName("savedResident");
        assertEquals(savedResident, residents.findById(savedResident.getId()));
    }

    @Test
    public void test_delete_by_id_deletes_resident() {
        assertEquals(0, residents.findAll().size());
        Resident resident = new Resident();
        residents.save(resident);
        assertEquals(resident, residents.findById(1));
        residents.delete(resident);
        assertEquals(null, residents.findById(1));
    }

    @Test
    public void test_delete_by_id_deletes_all_residents() {
        assertEquals(0, residents.findAll().size());
        Resident resident = new Resident();
        residents.save(resident);
        Resident savedResident = new  Resident();
        residents.save(savedResident);
        assertEquals(2, residents.findAll().size());
        residents.deleteAll();
        assertEquals(0, residents.findAll().size());
    }

    @Test
    public void test_delete_by_id(){
        assertEquals(0, residents.findAll().size());
        Resident resident = new Resident();
        residents.save(resident);
        assertEquals(1, residents.findAll().size());
        residents.deleteById(1);
        assertEquals(0, residents.findAll().size());
    }


}