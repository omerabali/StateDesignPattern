public interface ATMState {
    void insertCard(); // kart  takılma
    void enterPin(int pin); // şifre girme
    void ejectCard(); // kart çıkarılma
    void withdrawCash(int amount); //para çekme
}