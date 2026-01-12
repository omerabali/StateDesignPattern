public class HasCorrectPinState implements ATMState {

    private ATMMachine atmMachine;

    public HasCorrectPinState(ATMMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard() {
        System.out.println("Kart zaten takılı.");
    }

    @Override
    public void ejectCard() {
        System.out.println("Kart çıkartıldı.");
        atmMachine.setState(atmMachine.getNoCardState());
    }

    @Override
    public void enterPin(int pin) {
        System.out.println("Şifre zaten girildi.");
    }

    @Override
    public void withdrawCash(int amount) {

        if (amount <= atmMachine.getCash()) {
            System.out.println("Çekilecek nakit miktarı: " + amount);
            atmMachine.setCash(atmMachine.getCash() - amount);
            System.out.println("Hesabınıza kalan bakiye: " + atmMachine.getCash());

            if (atmMachine.getCash() <= 0) {
                System.out.println("Hesabınızda yeteri kadar bakiye yoktur. .");
                atmMachine.setState(atmMachine.getNoCardState());
            }
        }
    }
}