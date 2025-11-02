package lotto.View;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public int insertMoney(){
        String input = Console.readLine();
        return validateMoney(input);
    }

    private int validateMoney(String input){
        try{
            int money = Integer.parseInt(input);

            if(money < 0){
                throw new IllegalArgumentException("[ERROR] 구입 금액 양수이어야 합니다.");
            }

            if(money % 1000 != 0){
                throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위이어야 합니다.");
            }

            return money;

        }
        catch (NumberFormatException e){
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자로 입력해야 합니다.");
        }
    }


}
