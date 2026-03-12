package services;

import data.model.GatePass;
import data.model.Resident;
import data.repositories.GataPasses;
import data.repositories.GatePassRepo;
import data.repositories.ResidentRepo;
import data.repositories.Residents;
import exceptions.GatePassException;
import exceptions.ResidentNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatePassServiceTest {

    GatePassRepo gatePassRepo;
    GatePassService gatePassService;
    ResidentRepo residentRepo;

    @BeforeEach
    void setUp() {
        gatePassRepo =  new GataPasses();
        gatePassService = new GatePassService();
        residentRepo = new Residents();
    }

    @Test
    public void test_that_gatePass_can_be_created(){
        assertEquals(0, gatePassRepo.getAll().size());
        Resident resident = new Resident();
        resident.setFullName("samuel");
        resident.setPhoneNumber("phoneNumber");
        resident.setHouseAddress("Lag");
        residentRepo.save(resident);

        gatePassService.saveGatePass(resident.getId(), 1,"visitation", 3);
        assertEquals(1, gatePassRepo.getAll().size());
    }

    @Test
    public void test_that_gatePass_throws_exception_if_resident_do_not_exist(){
        assertEquals(0, gatePassRepo.getAll().size());
        assertThrows(ResidentNotFoundException.class, ()->  gatePassService.saveGatePass(1, 1,"visitation", 3));
        assertEquals(0, gatePassRepo.getAll().size());
    }

    @Test
    public void test_that_gatePass_generate_Random_gate_pass_code(){
        assertEquals(0, gatePassRepo.getAll().size());
        Resident resident = new Resident();
        resident.setFullName("samuel");
        resident.setPhoneNumber("phoneNumber");
        resident.setHouseAddress("Lag");
        residentRepo.save(resident);

        GatePass passcode  = gatePassService.saveGatePass(resident.getId(), 1,"visitation", 3);
        assertTrue(gatePassService.validateGatePass(passcode.getGatePassCose()));
    }

    @Test
    public void test_that_gatepass_can_be_verified_expires_after_1min(){
        assertEquals(0, gatePassRepo.getAll().size());

        Resident resident = new Resident();
        resident.setFullName("samuel");
        resident.setPhoneNumber("phoneNumber");
        resident.setHouseAddress("Lag");
        residentRepo.save(resident);
        GatePass  passcode  = gatePassService.saveGatePass(resident.getId(), 1,"visitation", 1);
        assertFalse(gatePassService.isExpired(passcode.getGatePassCose()));
        try {
            Thread.sleep(120000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            assertTrue(gatePassService.isExpired(passcode.getGatePassCose()));
        }
    }

    @Test
    public void test_that_gatepass_expiration_time_can_be_extended(){
        assertEquals(0, gatePassRepo.getAll().size());

        Resident resident = new Resident();
        resident.setFullName("samuel");
        resident.setPhoneNumber("phoneNumber");
        resident.setHouseAddress("Lag");
        residentRepo.save(resident);
        GatePass  passcode  = gatePassService.saveGatePass(resident.getId(), 1,"visitation", 1);
        assertFalse(gatePassService.isExpired(passcode.getGatePassCose()));
        try {
            Thread.sleep(120000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            assertTrue(gatePassService.isExpired(passcode.getGatePassCose()));
            gatePassService.extendExpirationDateByMin(passcode, 2);
            assertTrue(gatePassService.isExpired(passcode.getGatePassCose()));
        }
        try {
            Thread.sleep(120000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            assertTrue(gatePassService.isExpired(passcode.getGatePassCose()));
        }
    }


    @Test
    public void test_that_gatePass_invalidated(){
        assertEquals(0, gatePassRepo.getAll().size());
        Resident resident = new Resident();
        resident.setFullName("samuel");
        resident.setPhoneNumber("phoneNumber");
        resident.setHouseAddress("Lag");
        residentRepo.save(resident);
        GatePass  passcode  = gatePassService.saveGatePass(resident.getId(), 1,"visitation", 6);
        assertFalse(gatePassService.isExpired(passcode.getGatePassCose()));
        assertTrue(gatePassService.validateGatePass(passcode.getGatePassCose()));
        gatePassService.invalidatePass(passcode);
        assertFalse(passcode.isValid());

    }
}