package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class LottoGeneratorTest {
    @DisplayName("로또 번호 6개가 생성되고 중복이 없어야 한다.")
    @RepeatedTest(5)
    void 로또_번호_생성_테스트() {
        Lotto lotto = LottoGenerator.generate();
        assertThat(lotto.getNumbers()).hasSize(6);
        assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
    }

    @DisplayName("로또 번호는 1~45 사이의 값이어야 한다.")
    @Test
    void 로또_번호_범위_테스트() {
        Lotto lotto = LottoGenerator.generate();
        assertThat(lotto.getNumbers()).allMatch(num -> num >= 1 && num <= 45);
    }
}
