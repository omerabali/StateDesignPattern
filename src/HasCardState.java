
public class HasCardState implements ATMState {

    private ATMMachine atmMachine;

    public HasCardState(ATMMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard() {
        System.out.println("Kart zaten takılı.");
    }

    @Override
    public void enterPin(int pin) {
        if (pin == 1234) {
            System.out.println("Şifre doğru girildi. Artık nakit çekme işlemi yapabilirsiniz.");
            atmMachine.setState(atmMachine.getHasCorrectPinState());
        }else {
            System.out.println("Geçersiz şifre. Lütfen tekrar deneyiniz.");
        }
    }

    @Override
    public void ejectCard() {
        System.out.println("Kart çıkarıldı.");
        atmMachine.setState(atmMachine.getNoCardState());
    }

    @Override
    public void withdrawCash(int amount) {
        System.out.println("İlk önce şifrenizi giriniz.");
    }
}
