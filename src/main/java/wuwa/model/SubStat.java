package wuwa.model;

public class SubStat {
    private final StatType type;
    private final double value;

    public SubStat(StatType type, double value){
        this.type = type;
        this.value = value;
    }

    public StatType getType() {
        return type;
    }

    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        String result = type.getDisplayName() + ": " + value;
        if(type.getMaxValue() < 50){
            result += "%";
        }
        return result;
    }
}
