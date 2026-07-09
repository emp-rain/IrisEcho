package wuwa.scoring;

import wuwa.model.Echo;
import wuwa.model.StatType;
import wuwa.model.SubStat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EchoScorer {

    /**
     * 计算单个声骸的得分。
     * 每个副词条：数值 / 该词条最大值 → 质量分（0~1）
     * 总分 = 所有副词条质量分求和（不含主词条）
     */
    public static double score(Echo echo) {
        double total = 0;
        for (SubStat s : echo.getSubStats()) {
            total += s.getValue() / s.getType().getMaxValue();
        }
        return total;
    }

    /**
     * 对比两个声骸，返回可读的对比结果。
     */
    public static String compare(Echo oldEcho, Echo newEcho) {
        double oldScore = score(oldEcho);
        double newScore = score(newEcho);
        double diff = newScore - oldScore;

        StringBuilder sb = new StringBuilder();
        sb.append("\n========== 对比结果 ==========\n");
        sb.append(String.format("旧声骸 [%s] 得分: %.2f\n", oldEcho.getName(), oldScore));
        sb.append(String.format("新声骸 [%s] 得分: %.2f\n", newEcho.getName(), newScore));
        sb.append(String.format("分差: %+.2f\n", diff));

        if (diff > 0) {
            sb.append("结论: ✅ 有提升\n");
        } else if (diff < 0) {
            sb.append("结论: ❌ 负提升\n");
        } else {
            sb.append("结论: ══ 持平\n");
        }

        // 逐词条对比
        sb.append("\n--- 词条变化 ---\n");
        Map<StatType, Double> oldMap = toMap(oldEcho.getSubStats());
        Map<StatType, Double> newMap = toMap(newEcho.getSubStats());

        // 新旧都有的词条：看数值变化
        for (StatType type : StatType.values()) {
            Double oldVal = oldMap.get(type);
            Double newVal = newMap.get(type);

            if (oldVal != null && newVal != null) {
                double change = newVal - oldVal;
                if (Math.abs(change) > 0.01) {  // 有变化才显示
                    String arrow = change > 0 ? "↑" : "↓";
                    sb.append(String.format("  %s: %s %.1f → %.1f (%+.1f)\n",
                            type.getDisplayName(), arrow, oldVal, newVal, change));
                }
            } else if (oldVal == null && newVal != null) {
                sb.append(String.format("  %s: 🆕 新增 %.1f\n",
                        type.getDisplayName(), newVal));
            } else if (oldVal != null && newVal == null) {
                sb.append(String.format("  %s: ❌ 丢失 %.1f\n",
                        type.getDisplayName(), oldVal));
            }
        }

        return sb.toString();
    }

    /**
     * 把副词条列表转成 Map，方便查找对比。
     */
    private static Map<StatType, Double> toMap(List<SubStat> list) {
        Map<StatType, Double> map = new HashMap<>();
        for (SubStat s : list) {
            map.put(s.getType(), s.getValue());
        }
        return map;
    }
}
