public class NoCardState implements ATMState {

    ATMMachine atmMachine;

    public NoCardState(ATMMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard() {
        System.out.println("Kartınız takıldı. Lütfen kart şifrenizi giriniz: ");
        atmMachine.setState(atmMachine.getHasCardState());
    }

    @Override
    public void enterPin(int pin) {
        System.out.println("Kartınız takılı değil. Lütfen kartınızı takın. ");
    }

    @Override
    public void ejectCard() {
        System.out.println("Çıkarılacak bir kart yok.");
    }

    @Override
    public void withdrawCash(int amount) {
        System.out.println("Lütfen önce bir kart yerleştriniz. ");
    }
}