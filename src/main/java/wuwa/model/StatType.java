package wuwa.model;


/*
*
* 词条类型
*/
public enum StatType {
    CRIT_RATE("暴击率", 10.5),
    CRIT_DMG("暴击伤害", 21),
    ATK_PERCENT("大攻击", 11.6),
    ATK_FLAT("小攻击", 50),
    HP_PERCENT("大生命", 11.6),
    HP_FLAT("小生命", 580),
    DEF_PERCENT("大防御", 18.2),
    DEF_FLAT("小防御", 70),
    ENERGY_REGEN("共鸣效率", 10.8),
    BASIC_ATK_BONUS("普攻伤害加成", 11.6),
    HEAVY_ATK_BONUS("重击伤害加成", 11.6),
    SKILL_BONUS("共鸣技能伤害加成", 11.6),
    LIBERATION_BONUS("共鸣解放伤害加成", 11.6);

    private final String displayName;
    private final double maxValue;

    StatType(String displayName, double maxValue){
        this.displayName = displayName;
        this.maxValue = maxValue;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getMaxValue() {
        return maxValue;
    }
}
