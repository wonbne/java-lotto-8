package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class LottoResultTest {
    @Test
    @DisplayName("여러 로또 당첨 결과 통계 확인")
    void 여러로또_결과통계() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoResult result = new LottoResult();

        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6)); // 1등
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 2등
        Lotto lotto3 = new Lotto(List.of(1, 2, 3, 4, 5, 8)); // 3등

        result.addLotto(lotto1, winningLotto);
        result.addLotto(lotto2, winningLotto);
        result.addLotto(lotto3, winningLotto);

        Map<LottoRank, Integer> map = result.getResultMap();
        assertThat(map.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(map.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(map.get(LottoRank.THIRD)).isEqualTo(1);

        assertThat(result.calculateYield(3000)).isGreaterThan(0);
    }
}
