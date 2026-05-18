package edu.gyu.mfa.rungekutta;

import edu.gyu.mfa.emu.EMU;
import edu.gyu.mfa.info.Argument;
import flanagan.integration.DerivnFunction;
import java.util.List;
import java.util.Map;

public class FlanaganDerivn extends AbstractDerivn implements DerivnFunction {

    private List<Double> hTimePointList;
    public Map<Integer, List<EMU>> interReactionSizeEMUsMap;

    public FlanaganDerivn(BaseDerivn _baseDerivn) {
        super(_baseDerivn);
    }

    @Override
    public double[] derivn(double t, double[] x) {
        hTimePointList.add(t);
        if(Argument.isAdaptive && hTimePointList.size() > 300000000) {
            throw new RuntimeException("too much time points");
        }
        return super.baseDerivn(t, x);
    }

    public void sethTimePointList(List<Double> hTimePointList) {
        this.hTimePointList = hTimePointList;
    }

    public void setInterReactionSizeEMUsMap(Map<Integer, List<EMU>> interReactionSizeEMUsMap) {
        this.interReactionSizeEMUsMap = interReactionSizeEMUsMap;
    }

}
