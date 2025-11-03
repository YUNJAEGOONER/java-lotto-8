package lotto;

import java.util.List;
import java.util.Map;
import lotto.View.InputView;
import lotto.View.OutputView;
import lotto.domain.LottoGame;
import lotto.domain.LottoWallet;
import lotto.exception.LottoException;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void playLottery(){
        int money = insertMoney();
        LottoWallet lottoWallet = buyLotto(money);
        List<Integer> winningNumber = setWinningNumbers();
        int bonusNumber = setBonusNumber(winningNumber);
        LottoGame lottoGame = new LottoGame(winningNumber, bonusNumber);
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

    private List<Integer> setWinningNumbers(){
        while (true){
            try{
                outputView.printLottoNumbersInfo();
                String winningNumbers = inputView.setWinningNumbers();
                return InputParser.parseNumbers(winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int setBonusNumber(List<Integer> numbers){
        outputView.printBonusNumbersInfo();
        while (true){
            try {
                int bonusNumber = inputView.setBonusNumber();
                checkDuplicateNumber(numbers, bonusNumber);
                return bonusNumber;
            }
            catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    private void checkDuplicateNumber(List<Integer> numbers, int bonusNumber){
        if(numbers.contains(bonusNumber)){
            throw new IllegalArgumentException(LottoException.BONUS_NUMBER_DUPLICATE);
        }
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
