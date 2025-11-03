package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<LottoRank, Integer> resultMap = new EnumMap<>(LottoRank.class);
    private int totalPrize = 0;

    public LottoResult() {
        for (LottoRank rank : LottoRank.values()) {
            resultMap.put(rank, 0);
        }
    }

    public void addLotto(Lotto userLotto, WinningLotto winningLotto) {
        LottoRank rank = winningLotto.match(userLotto);
        resultMap.put(rank, resultMap.get(rank) + 1);
        totalPrize += rank.getPrize();
    }

    public Map<LottoRank, Integer> getResultMap() {
        return resultMap;
    }

    public double calculateYield(int totalCost) {
        if (totalCost == 0) return 0;
        return Math.round((totalPrize / (double) totalCost) * 1000) / 10.0;
    }
}
