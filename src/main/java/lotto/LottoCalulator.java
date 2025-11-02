package lotto;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.View.OutputView;

public class LottoCalulator {

    public static void calculate(Map<Rank, Integer> result, int round){
        int sum = 0;
        for(Rank rank : result.keySet()){
            sum += (rank.getPrice() * result.get(rank));
        }
        System.out.println(sum);
    }

}
