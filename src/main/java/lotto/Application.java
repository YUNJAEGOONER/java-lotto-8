package lotto;

import java.util.ArrayList;
import java.util.List;
import lotto.View.InputView;
import lotto.View.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        OutputView outputView = new OutputView();
        InputView inputView = new InputView();
        LottoController lottoController = new LottoController(inputView, outputView);
        lottoController.playLottery();

    }
}
