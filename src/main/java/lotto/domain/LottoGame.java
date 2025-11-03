package lotto.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lotto.Rank;

public class LottoGame {

    private List<Integer> winningNumbers;

    private Integer bonusNumber;

    public LottoGame(List<Integer> winningNumbers, Integer bonusNumber){
        validateWinningNumbers(winningNumbers);
        this.winningNumbers = winningNumbers;
        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public Map<Rank, Integer> getRank(LottoWallet lottoWallet){
        Map<Rank, Integer> rankCounter = new HashMap<>();
        List<Lotto> lottoList = lottoWallet.getMyLottery();
        for(Lotto lotto : lottoList){
            Rank rank = getRank(lotto.getNumbers());
            if(rankCounter.get(rank) == null){
                rankCounter.put(rank, 0);
            }
            int count = rankCounter.get(rank);
            rankCounter.put(rank, count + 1);
        }
        return rankCounter;
    }

    private Rank getRank(List<Integer> myNumber){
        int count = countMatchedNumber(myNumber);
        boolean hasBonus = hasBonusNumber(myNumber);
        return Rank.toRank(count, hasBonus);
    }

    private int countMatchedNumber(List<Integer> myNumber){
        List<Integer> myLottoNumbers = new ArrayList<>(myNumber);
        myLottoNumbers.retainAll(winningNumbers);
        return myLottoNumbers.size();
    }

    private boolean hasBonusNumber(List<Integer> myNumber){
        return myNumber.contains(bonusNumber);
    }

    private void validateBonusNumber(int number){
        for(Integer winningNumber : winningNumbers){
            if(winningNumber == number){
                throw new IllegalArgumentException("[ERROR] 보너스 번호는 로또 당첨 번호와 중복되어서는 안됩니다.");
            }
        }
    }

    private void validateWinningNumbers(List<Integer> winningNumbers){
        validateSize(winningNumbers);
        validateDuplicate(winningNumbers);
        validateRange(winningNumbers);
    }

    private void validateSize(List<Integer> winningNumbers) {
        if (winningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicate(List<Integer> winningNumbers){
        Set<Integer> numSets = new HashSet<>(winningNumbers);
        if(numSets.size() != 6){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복 되어서 안됩니다.");
        }
    }

    private void validateRange(List<Integer> winningNumbers){
        for(Integer number : winningNumbers){
            if(number < 0 || number > 45){
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1 ~ 45 사이의 숫자이어야 합니다.");
            }
        }
    }

}
