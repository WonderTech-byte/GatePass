package services;

import data.model.Resident;
import data.repositories.ResidentRepo;
import data.repositories.Residents;
import dtos.requests.ResidentDTO;

public class ResidentService {
    private  static ResidentRepo residentRepo = new Residents();

    public String save(ResidentDTO residentDTO) {
        Resident resident = new  Resident();
        resident.setFullName(residentDTO.name());
        resident.setPhoneNumber(residentDTO.phoneNumber());
        resident.setHouseAddress(residentDTO.Address());
        residentRepo.save(resident);
        System.out.println(residentDTO);
        return residentDTO.toString();
    }


}
