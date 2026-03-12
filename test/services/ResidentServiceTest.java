package services;

import data.model.Resident;
import data.repositories.ResidentRepo;
import data.repositories.Residents;
import dtos.requests.ResidentDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResidentServiceTest {

    ResidentService residentService;
    ResidentRepo  residentRepo;

    @BeforeEach
    void setUp() {
        residentService = new ResidentService();
        residentRepo = new Residents();
    }

    @Test
    void save() {
       assertEquals(0, residentRepo.findAll().size());
       ResidentDTO residentDTO =  new ResidentDTO("sam", "phoneNumber", "Address");
       residentService.save(residentDTO);
       assertEquals(1, residentRepo.findAll().size());
    }
}