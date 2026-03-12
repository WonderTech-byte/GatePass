package services;

import data.model.GatePass;
import data.model.Resident;
import data.repositories.GataPasses;
import data.repositories.GatePassRepo;
import data.repositories.ResidentRepo;
import data.repositories.Residents;
import exceptions.GatePassException;
import exceptions.ResidentNotFoundException;

import java.time.LocalDateTime;
import java.util.UUID;

public class GatePassService {
    GatePassRepo gatePassRepo = new GataPasses();
    ResidentRepo residentRepo = new Residents();

    public GatePass saveGatePass(int residentId, int visitorId,String purposeOfVisitation, int duration) {
        validateResident(residentId);
        GatePass gatePass = new GatePass();
        gatePass.setResidentId(residentId);
        gatePass.setVisitorId(visitorId);
        gatePass.setPurposeOfVisitation(purposeOfVisitation);
        gatePass.setDuration(duration);
        gatePass.setExpirationDate(gatePass.getCreatedAt().plusMinutes(duration));
        gatePass.setGatePassCose(UUID.randomUUID().toString());
        gatePassRepo.save(gatePass);
        return gatePass;
    }

    public void validateResident(int residentId){
        Resident resident = residentRepo.findById(residentId);
        if(resident == null) throw new ResidentNotFoundException("resident do not exist");
    }

    public boolean validateGatePass(String gatePassCose){
        for(GatePass pass: gatePassRepo.getAll()){
            if(pass.getGatePassCose().equals(gatePassCose)) return true;
        }
        throw new GatePassException("pass does not exist");
    }

    public boolean isExpired(String passcode){
        validateGatePass(passcode);
        for(GatePass pass: gatePassRepo.getAll()){
            if (isValid(passcode, pass) && !pass.isValid()) return true;
        }return false;
    }


    private static boolean isValid(String passcode, GatePass pass) {
        if(pass.getGatePassCose().equals(passcode) && pass.isValid()){
           if(LocalDateTime.now().isAfter(pass.getExpirationDate())){
               pass.setValid(false);
               return true;
           }
        }
        return false;
    }

    public void extendExpirationDateByMin(GatePass passcode, int time) {
        passcode.setExpirationDate(LocalDateTime.now().minusMinutes(time));
        if(!passcode.isValid())passcode.setValid(true);
    }

    public void invalidatePass(GatePass passcode) {
        passcode.setValid(false);
    }
}
