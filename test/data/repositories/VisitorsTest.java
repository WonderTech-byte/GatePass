package data.repositories;

import data.model.Resident;
import data.model.Visitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

class VisitorsTest {

    VisitorsRepo visitorsRepo;

    @BeforeEach
    void setUp() {
        visitorsRepo =  new Visitors();
    }

    @Test
    public void test_repository_initial_state() {
        assertEquals(0, visitorsRepo.findAll().size());
    }

    @Test
    public void test_save_returns_visitor() {
        assertEquals(0, visitorsRepo.findAll().size());
        Visitor visitor = new Visitor();
        Visitor visitor1 =  visitorsRepo.save(visitor);
        assertEquals(visitor1.getId(), visitor.getId());
    }

    @Test
    public void test_size_of_repo_after_saving_visitor(){
        assertEquals(0, visitorsRepo.findAll().size());
        Visitor visitor = new Visitor();
        visitorsRepo.save(visitor);
        assertEquals(1, visitorsRepo.numbersOfResidents());
    }

    @Test
    public void test_find_by_id_returns_visitor() {
        assertEquals(0, visitorsRepo.findAll().size());
        Visitor visitor = new Visitor();
        visitor.setFullName("visitor");
        visitorsRepo.save(visitor);
        assertEquals("visitor", visitorsRepo.findById(1).getFullName());

    }

    @Test
    public void test_retrieve_by_id_returns_visitor() {
        assertEquals(0, visitorsRepo.findAll().size());
        Visitor visitor1 = new  Visitor();
        visitorsRepo.save(visitor1);
        assertEquals(visitor1, visitorsRepo.findById(visitor1.getId()));
    }

    @Test
    public void test_delete_by_id_deletes_visitor() {
        assertEquals(0, visitorsRepo.findAll().size());
        Visitor visitor = new Visitor();
        visitorsRepo.save(visitor);
        assertEquals(visitor, visitorsRepo.findById(1));
        visitorsRepo.delete(visitor);
        assertEquals(null, visitorsRepo.findById(1));
    }

    @Test
    public void test_delete_by_id_deletes_all_visitors() {
        assertEquals(0, visitorsRepo.findAll().size());
        Visitor visitor = new Visitor();
        visitorsRepo.save(visitor);
        Visitor visitor1 = new Visitor();
        visitorsRepo.save(visitor1);
        assertEquals(2, visitorsRepo.findAll().size());
        visitorsRepo.deleteAll();
        assertEquals(0, visitorsRepo.findAll().size());
    }

    @Test
    public void test_delete_by_id(){
        assertEquals(0, visitorsRepo.findAll().size());
        Visitor visitor = new Visitor();
        visitorsRepo.save(visitor);
        assertEquals(1, visitorsRepo.findAll().size());
        visitorsRepo.deleteById(1);
        assertEquals(0, visitorsRepo.findAll().size());
    }


}