package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        int amount = readPurchaseAmount();  // 예외 처리 반복

        List<Lotto> purchasedLottos = new ArrayList<>();
        for (int i = 0; i < amount / 1000; i++) {
            purchasedLottos.add(LottoGenerator.generate());
        }

        outputView.printPurchasedLottos(purchasedLottos);

        WinningLotto winningLotto = readWinningLotto();  // 예외 처리 반복

        LottoResult lottoResult = new LottoResult();
        for (Lotto lotto : purchasedLottos) {
            lottoResult.addLotto(lotto, winningLotto);
        }

        outputView.printResult(lottoResult.getResultMap(), lottoResult.calculateYield(amount));
    }

    private int readPurchaseAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto readWinningLotto() {
        while (true) {
            try {
                System.out.println("\n당첨 번호를 입력해 주세요.");
                List<Integer> winningNumbers = inputView.readWinningNumbers();

                System.out.println("\n보너스 번호를 입력해 주세요.");
                int bonusNumber = inputView.readBonusNumber();

                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
