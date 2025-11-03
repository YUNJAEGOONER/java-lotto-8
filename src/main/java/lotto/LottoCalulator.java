package lotto;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.View.OutputView;

public class LottoCalulator {

    private final Map<Rank, Integer> result;

    private final int money;

    public LottoCalulator(Map<Rank, Integer> result, int money) {
        this.result = result;
        this.money = money;
    }

    public String calculate(){
        int sum = getSum(0);
        double revenue = getRevenue(sum);
        return roundRevenue(revenue);
    }

    private int getSum(int sum){
        for(Rank rank : result.keySet()){
            sum += (rank.getPrice() * result.get(rank));
        }
        return sum;
    }

    private double getRevenue(int price){
        return (double) (price) / money * 100;
    }


    private String roundRevenue(double revenue){
        return String.format("%.1f", revenue);
    }


}
