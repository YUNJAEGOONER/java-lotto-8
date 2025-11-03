package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        checkDuplicate(numbers);
    }

    private void checkDuplicate(List<Integer> numbers){
        Set<Integer> numSets = new HashSet<>(numbers);
        if(numSets.size() != 6){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복 되어서 안됩니다.");
        }
    }

    // TODO: 추가 기능 구현
    public List<Integer> getNumbers() {
        return List.copyOf(numbers);
    }
}
