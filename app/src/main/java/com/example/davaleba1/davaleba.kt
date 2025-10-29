open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("დეპოზიტი წარმატებით განხორციელდა: +$amount ₾")
        } else {
            println("დეპოზიტის თანხა არასწორია")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("გამოტანა წარმატებით განხორციელდა: -$amount ₾")
        } else {
            println("ოპერაცია ვერ შესრულდა. ბალანსი არასაკმარისია ან თანხა არასწორია.")
        }
    }

    fun printInfo() {
        println("ანგარიში: $accountNumber | მფლობელი: $ownerName | ბალანსი: $balance ₾")
    }
}

class SavingsAccount(accountNumber: String, ownerName: String) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("შეცდომა: შემნახველი ანგარიშიდან გამოტანის ლიმიტი 500 ₾-ია ერთ ტრანზაქციაზე.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    private val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("დარიცხულია საკომისიო $transactionFee ₾")
        } else {
            println("ოპერაცია ვერ შესრულდა — არასაკმარისი ბალანსი.")
        }
    }
}

fun main() {
    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    } 
}
