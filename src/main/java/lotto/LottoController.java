package lotto;

import java.util.List;
import java.util.Map;
import lotto.View.InputView;
import lotto.View.OutputView;
import lotto.domain.LottoGame;
import lotto.domain.LottoWallet;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void playLottery(){
        int money = insertMoney();
        //int money = 12000;
        LottoWallet lottoWallet = buyLotto(money);
        LottoGame lottoGame = setWinningNumbers();
        Map<Rank, Integer> result = getResult(lottoGame, lottoWallet);
        calculateRevenue(result, money);
    }

    private int insertMoney(){
        outputView.printInsertMoney();
        return inputView.insertMoney();
    }

    private LottoWallet buyLotto(int price){
        LottoWallet lottoWallet = new LottoWallet(price);
        outputView.printMyLottery(lottoWallet.getMyLottery());
        return lottoWallet;
    }

    private LottoGame setWinningNumbers(){
        outputView.printInsertLottoNumbers();
        String winningNumbers = inputView.setWinningNumbers();
        //TODO: parse Winning Numbers
        int bonusNumbers = inputView.bonusNumber();
        LottoGame lottoGame = new LottoGame(List.of(1,2,3,4,5,6), 7);
        return lottoGame;
    }

    private Map<Rank, Integer> getResult(LottoGame lottoGame, LottoWallet lottoWallet){
        Map<Rank, Integer> result = lottoGame.getRank(lottoWallet);
        outputView.printMyRank(result);
        return result;
    }

    private void calculateRevenue(Map<Rank, Integer> result, int money){
        LottoCalulator lottoCalulator = new LottoCalulator(result, money);
        String revenue = lottoCalulator.calculate();
        outputView.printRevenue(revenue);
    }


}
