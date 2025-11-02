package lotto;

public enum Rank {

    FIRST(6, false, 1_000),
    SECOND(5, true, 500),
    THIRD(5, false, 300),
    FOURTH(4, false, 200),
    FIFTH(3, false, 100),
    FAIL(-1, false, 0);

    private int count;
    private boolean hasBonus;
    private int price;

    Rank(int count, boolean hasBonus, int price) {
        this.count = count;
        this.hasBonus = hasBonus;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public static Rank toRank(int count, boolean hasBonus){
        for(Rank rank : Rank.values()){
            if(rank.count == count && rank.hasBonus == hasBonus){
                return rank;
            }
        }
        return FAIL;
    }

}
