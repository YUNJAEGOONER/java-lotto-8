package lotto;

import lotto.View.InputView;
import lotto.View.OutputView;
import lotto.controller.LottoController;

public class Application {
    public static void main(String[] args) {

        OutputView outputView = new OutputView();
        InputView inputView = new InputView();
        LottoController lottoController = new LottoController(inputView, outputView);
        lottoController.playLottery();

    }
}
