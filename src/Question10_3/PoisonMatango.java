package src.Question10_3;

public class PoisonMatango extends Matango {
    private int poisonCount = 5;

    public PoisonMatango(char suffix) {
        super(suffix);
    }

    @Override
    public void attack(Hero h) {
        super.attack(h);
        if (poisonCount > 0) {
            int damage = Math.ceilDiv(h.hp, 5);
            System.out.println("さらに毒の胞子をばら撒いた！");
            System.out.println( damage + "ポイントのダメージ！");
            h.hp -= damage; // 毒のダメージ
            poisonCount--;
        }
    }
}
