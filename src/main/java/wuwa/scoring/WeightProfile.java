package wuwa.scoring;


import wuwa.model.StatType;
import wuwa.model.SubStat;

import java.util.List;

enum BaseTemplate { ATTACK, HP, DEFENSE }
enum DamageType { BASIC, HEAVY, SKILL, LIBERATION }

public class WeightProfile {
    private final BaseTemplate base;
    private final DamageType damage;

    public WeightProfile(BaseTemplate base, DamageType damage){
        this.base = base;
        this.damage = damage;
    }

    //判断某个词条类型是否有效
    public boolean isEffective(StatType type){
        switch (type){
            case CRIT_RATE:
            case CRIT_DMG:
            case ENERGY_REGEN:
                return true;
            case ATK_FLAT:
            case ATK_PERCENT:
                return this.base == BaseTemplate.ATTACK;
            case HP_PERCENT:
            case HP_FLAT:
                return this.base == BaseTemplate.HP;
            case DEF_FLAT:
            case DEF_PERCENT:
                return this.base == BaseTemplate.DEFENSE;
            case BASIC_ATK_BONUS:
                return this.damage == DamageType.BASIC;
            case HEAVY_ATK_BONUS:
                return this.damage == DamageType.HEAVY;
            case SKILL_BONUS:
                return this.damage == DamageType.SKILL;
            case LIBERATION_BONUS:
                return this.damage == DamageType.LIBERATION;

            default:
                return false;
        }
    }


    //数有效词条数
    public int countEffective(List<SubStat> subs){
        int count = 0;
        for(SubStat sub : subs){
            if(isEffective(sub.getType())){
                count++;
            }
        }
        return count;
    }
}
