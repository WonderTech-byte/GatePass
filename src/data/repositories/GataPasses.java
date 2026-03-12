package data.repositories;

import data.model.GatePass;

import java.util.ArrayList;
import java.util.List;

public class GataPasses implements GatePassRepo {

    private static List<GatePass> gatePasses = new ArrayList<>();

    @Override
    public List<GatePass> getAll() {
        return gatePasses;
    }

    @Override
    public GatePass findById(int id) {
        for (GatePass gatePass : gatePasses) {
            if (gatePass.getGatePassId() == id) return gatePass;
        }
        return null;
    }

    @Override
    public GatePass save(GatePass gatePass) {
        gatePass.setGatePassId(gatePasses.size() + 1);
        gatePasses.add(gatePass);
        return gatePass;
    }

    @Override
    public void delete(GatePass gatePass) {
        gatePasses.remove(gatePass);
    }

    @Override
    public void deleteById(int id) {
        GatePass gatePass = findById(id);
        gatePasses.remove(gatePass);
    }

    @Override
    public void deleteAll() {
        gatePasses.clear();
    }

}


