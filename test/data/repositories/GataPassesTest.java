package data.repositories;

import data.model.GatePass;
import data.model.Resident;
import data.model.Visitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class GataPassesTest {

    GatePassRepo gatePassRepo;
    Resident resident;
    Visitor  visitor;

    @BeforeEach
    void setUp() {
        gatePassRepo = new GataPasses();
         resident = new Resident();
         visitor= new Visitor();

    }

    @Test
    public void test_that_gatePass_can_be_saved(){
        assertEquals(0, gatePassRepo.getAll().size());
        GatePass gatePass = new GatePass();
        gatePass.setResidentId(resident.getId());
        gatePass.setVisitorId(visitor.getId());
        gatePass.setExpirationDate(LocalDateTime.now().plusHours(5));

        GatePass pass = gatePassRepo.save(gatePass);
        assertEquals(pass,gatePass);

    }


    @Test
    public void test_that_gatepass_list_increase_when_gatePass_is_saved(){
        assertEquals(0, gatePassRepo.getAll().size());
        GatePass gatePass = new GatePass();
        gatePass.setResidentId(resident.getId());
        gatePass.setVisitorId(visitor.getId());
        gatePass.setExpirationDate(LocalDateTime.now().plusHours(5));

        assertEquals(resident.getId(), gatePass.getResidentId());
        gatePassRepo.save(gatePass);

        assertEquals(1, gatePassRepo.getAll().size());
    }

    @Test
    public void test_that_gatepass_can_be_retrieved_by_id(){

        assertEquals(0, gatePassRepo.getAll().size());
        GatePass gatePass = new GatePass();
        visitor.setFullName("Gbogo");
        visitor.setPurposeOfComing("for holiday");
        gatePass.setResidentId(resident.getId());
        gatePass.setVisitorId(visitor.getId());
        gatePass.setExpirationDate(LocalDateTime.now().plusHours(5));

        GatePass pass = gatePassRepo.save(gatePass);

        assertEquals(pass, gatePassRepo.findById(1));
    }



    @Test
    public void test_that_gatepass_can_be_retrieved_by_gatePass_id_for_multiple_gatePasses(){
        assertEquals(0, gatePassRepo.getAll().size());
        GatePass gatePass = new GatePass();
        gatePassRepo.save(gatePass);
        GatePass gatePass2 = new GatePass();
        gatePassRepo.save(gatePass2);

        assertEquals(2, gatePassRepo.getAll().size());
        assertEquals(gatePass, gatePassRepo.findById(1));
        assertEquals(gatePass2, gatePassRepo.findById(2));

    }

    @Test
    public void test_that_gatepass_can_be_deleted(){
        assertEquals(0, gatePassRepo.getAll().size());
        GatePass gatePass = new GatePass();
        gatePassRepo.save(gatePass);
        GatePass gatePass2 = new GatePass();
        gatePassRepo.save(gatePass2);

        assertEquals(2, gatePassRepo.getAll().size());
        assertEquals(gatePass, gatePassRepo.findById(1));
        assertEquals(gatePass2, gatePassRepo.findById(2));

        gatePassRepo.delete(gatePass);
        assertEquals(1, gatePassRepo.getAll().size());
        assertNull(gatePassRepo.findById(1));
    }

    @Test
    public void test_that_gatePasses_can_be_deleted_by_id(){

        assertEquals(0, gatePassRepo.getAll().size());
        GatePass gatePass = new GatePass();
        gatePassRepo.save(gatePass);
        GatePass gatePass2 = new GatePass();
        gatePassRepo.save(gatePass2);

        assertEquals(2, gatePassRepo.getAll().size());
        assertEquals(gatePass, gatePassRepo.findById(1));
        assertEquals(gatePass2, gatePassRepo.findById(2));

        gatePassRepo.deleteById(2);
        assertEquals(1, gatePassRepo.getAll().size());
        assertNull(gatePassRepo.findById(2));
    }

    @Test
    public void test_that_all_gatePasses_can_be_deleted_using_delete_all(){
        assertEquals(0, gatePassRepo.getAll().size());
        GatePass gatePass = new GatePass();
        gatePassRepo.save(gatePass);
        GatePass gatePass2 = new GatePass();
        gatePassRepo.save(gatePass2);

        assertEquals(2, gatePassRepo.getAll().size());
        assertEquals(gatePass, gatePassRepo.findById(1));
        assertEquals(gatePass2, gatePassRepo.findById(2));

        gatePassRepo.deleteAll();
        assertEquals(0, gatePassRepo.getAll().size());
    }




}