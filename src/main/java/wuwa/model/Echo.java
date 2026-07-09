package wuwa.model;

import java.util.ArrayList;
import java.util.List;

public class Echo {
    private final String name;
    private final int cost;
    private final SubStat mainStat;
    private final List<SubStat> subStats;

    public Echo(String name, int cost, SubStat mainStat){
        this.name = name;
        this.cost = cost;
        this.mainStat = mainStat;
        this.subStats = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    public SubStat getMainStat() {
        return mainStat;
    }

    public void addSubStat(SubStat s){
        subStats.add(s);
    }
    public List<SubStat> getSubStats(){
        return subStats;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(name).append("] Cost: ").append(cost).append("\n");
        sb.append("  主词条: ").append(mainStat).append("\n");
        sb.append("  副词条:\n");
        for (SubStat s : subStats) {
            sb.append("    - ").append(s).append("\n");
        }
        return sb.toString();
    }
}
