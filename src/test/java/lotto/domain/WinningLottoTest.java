package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class WinningLottoTest {
    @Test
    @DisplayName("보너스 번호가 당첨 번호에 포함되어 있으면 예외 발생")
    void 보너스번호_중복_예외() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("6개 일치 시 1등 반환")
    void 일등_테스트() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(winningLotto.match(userLotto)).isEqualTo(LottoRank.FIRST);
    }

    @Test
    @DisplayName("5개 + 보너스 일치 시 2등 반환")
    void 이등_테스트() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        assertThat(winningLotto.match(userLotto)).isEqualTo(LottoRank.SECOND);
    }
}
