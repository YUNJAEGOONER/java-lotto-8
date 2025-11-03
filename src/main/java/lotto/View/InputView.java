package lotto.View;

import camp.nextstep.edu.missionutils.Console;
import lotto.exception.LottoException;

public class InputView {

    public int insertMoney(){
        while (true) {
            try {
                String input = Console.readLine();
                return validateMoney(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public String setWinningNumbers(){
        String winningNumbers = Console.readLine();
        validateNumbers(winningNumbers);
        return winningNumbers;
    }

    public int bonusNumber(){
        String bonusNumber = Console.readLine();
        return bonusNumbers(bonusNumber);
    }

    private int validateMoney(String input){
        try{
            int money = Integer.parseInt(input);
            if(money < 0){
                throw new IllegalArgumentException(LottoException.MONEY_NEGATIVE_NOT_ALLOWED);
            }
            if(money % 1000 != 0){
                throw new IllegalArgumentException(LottoException.MONEY_FORMAT);
            }
            return money;
        }
        catch (NumberFormatException e){
            throw new IllegalArgumentException(LottoException.MONEY_NUMBER_FORMAT);
        }
    }

    private void validateNumbers(String numbers){
        if (!numbers.matches("[0-9,]+")) {
            throw new IllegalArgumentException("[ERROR] 숫자와 구분자(,)만 포함해야 합니다.");
        }
    }

    private int bonusNumbers(String num){
        try{
            int bonusNumber = Integer.parseInt(num);
            if(bonusNumber < 0 || bonusNumber > 45){
                throw new IllegalArgumentException("[ERROR] 구입 금액 양수이어야 합니다.");
            }
            return bonusNumber;
        }
        catch (NumberFormatException e){
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자로 입력해야 합니다.");
        }

    }


}
