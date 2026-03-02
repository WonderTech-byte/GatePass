package data.repositories;

import data.model.GatePass;

import java.util.ArrayList;
import java.util.List;

public class GataPasses implements GatePassRepo {

    private List<GatePass> gatePasses = new ArrayList<>();

    @Override
    public List<GatePass> getAll() {
        return gatePasses;
    }

    @Override
    public GatePass findById(int id) {
        for(GatePass gatePass : gatePasses){
            if(gatePass.getGatePassId() == id) return gatePass;
        }return null;
    }

    @Override
    public GatePass save(GatePass gatePass) {
        gatePass.setGatePassId(this.gatePasses.size()+1);
        gatePasses.add(gatePass);
        return gatePass;
    }

    @Override
    public void delete(GatePass gatePass) {
        this.gatePasses.remove(gatePass);
    }

    @Override
    public void deleteById(int id) {
        GatePass gatePass = findById(id);
        this.gatePasses.remove(gatePass);
    }

    @Override
    public void deleteAll() {
        this.gatePasses.clear();
    }
}
