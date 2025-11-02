package lotto.View;

import java.util.List;
import java.util.Map;
import lotto.Lotto;
import lotto.Rank;

public class OutputView {

    public void printMyLottery(List<Lotto> lottoList){
        System.out.printf("\n%d개를 구매했습니다.\n", lottoList.size());
        for(Lotto lotto : lottoList){
            List<Integer> numList = lotto.getNumbers();
            System.out.println(numList);
        }
    }

    public void printMyRank(Map<Rank, Integer> rankList){
        for(Rank rank : Rank.values()){
            Integer count = rankList.get(rank);
            if(count == null){
                count = 0;
            }
            if(!rank.equals(Rank.FAIL)){
                System.out.println(rank.toString() + " : " + count);
            }
        }
    }

    public void printInsertMoney(){
        System.out.println("구입 금액을 입력해 주세요.");
    }

    public void printInsertLottoNumbers(){
        System.out.println("당첨 번호를 입력해 주세요.");
    }

}
