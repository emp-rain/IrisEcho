package wuwa;

import wuwa.model.Echo;
import wuwa.model.StatType;
import wuwa.model.SubStat;
import wuwa.scoring.EchoScorer;

public class Main {
    public static void main(String[] args) {
        // 旧声骸：无妄者（当前佩戴的）
        Echo oldEcho = new Echo("无妄者", 4, new SubStat(StatType.CRIT_RATE, 22.0));
        oldEcho.addSubStat(new SubStat(StatType.CRIT_DMG, 15.0));
        oldEcho.addSubStat(new SubStat(StatType.ATK_PERCENT, 8.6));
        oldEcho.addSubStat(new SubStat(StatType.ATK_FLAT, 40));
        oldEcho.addSubStat(new SubStat(StatType.ENERGY_REGEN, 9.2));

        // 新声骸：大哥（刚强化出来的）
        Echo newEcho = new Echo("大哥", 3, new SubStat(StatType.ATK_PERCENT, 30.0));
        newEcho.addSubStat(new SubStat(StatType.CRIT_RATE, 6.3));
        newEcho.addSubStat(new SubStat(StatType.HP_PERCENT, 7.0));
        newEcho.addSubStat(new SubStat(StatType.DEF_FLAT, 50));

        // 对比
        System.out.println(EchoScorer.compare(oldEcho, newEcho));
    }
}
