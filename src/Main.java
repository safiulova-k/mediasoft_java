public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Лукерия");
        BankAccount acc2 = new BankAccount("Анна");

        System.out.println("-Проверка генерации номера счёта");
        System.out.println("Номер счета Лукерии: " + acc1.getNumber());
        System.out.println("Номер счета Анны: " + acc2.getNumber());


        System.out.println("\n-Проверка состояния счёта");
        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println("\n-Проверка проведения операций");

        if (acc1.deposit(2000)) {
            System.out.println("Лукерия пополнила счет на 2000 рублей. Баланс: " + acc1.getBalance());
        } else {
            System.out.println("Не удалось пополнить счет Лукерии.");
        }

        if (acc1.withdraw(1000)) {
            System.out.println("Лукерия сняла 1000 рублей со счёта. Баланс: " + acc1.getBalance());
        } else {
            System.out.println("Не удалось снять деньги со счёта Лукерии.");
        }

        if (acc1.transfer(acc2, 500)) {
            System.out.println("Лукерия перевела 500 рублей на счёт Анне.");
            System.out.println("Баланс Лукерии: " + acc1.getBalance());
            System.out.println("Баланс Анны: " + acc2.getBalance());
        } else {
            System.out.println("Не удалось осуществить перевод денег.");
        }

        if (acc1.withdraw(700)) {
            System.out.println("Лукерия сняла 700 рублей со счёта. Баланс: " + acc1.getBalance());
        } else {
            System.out.println("Не удалось снять 700 рублей со счёта Лукерии (недостаточно средств).");
        }


        System.out.println("\n-Проверки");

        boolean selfTransfer = acc1.transfer(acc1, 10);
        System.out.println("Перевод на самого себя: " + (selfTransfer ? "прошел" : "отклонен"));

        boolean nullTransfer = acc1.transfer(null, 100);
        System.out.println("Перевод на null: " + (nullTransfer ? "прошел" : "отклонен"));

        acc2.setBlocked(true);
        boolean blockedTransfer = acc1.transfer(acc2, 10);
        System.out.println("Перевод на заблокированный счет: " + (blockedTransfer ? "прошел" : "отклонен"));
        acc2.setBlocked(false);


        System.out.println("\n-Проверка состояния счёта");
        System.out.println(acc1);
        System.out.println(acc2);


        System.out.println("\n-Проверка equals()");
        System.out.println("Создаём счёт3 и счёт4 с именами как у счёт1, но номера счёта у всех будут индивидуальные.");
        BankAccount acc3 = new BankAccount("Лукерия");
        BankAccount acc4 = new BankAccount("Лукерия");

        System.out.println("Номер счета3: " + acc3.getNumber());
        System.out.println("Номер счета4: " + acc4.getNumber());

        System.out.println("Сравнение счёт1 с самим собой: " + acc1.equals(acc1)); // true
        System.out.println("Счет Лукерии (счёт1) равен счету Лукерии (счёт3)? " + acc1.equals(acc3)); // должно быть false, т.к номера счёта разные
        System.out.println("Счет Лукерии (счёт3) равен счету Лукерии (счёт4)? " + acc3.equals(acc4)); // должно быть false, т.к номера счёта разные

        System.out.println("hashCode счёт3 = " + acc3.hashCode());
        System.out.println("hashCode счёт4 = " + acc4.hashCode());
    }
}