
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
object Anish extends  App {
  println("Hello, World!")
  def factorial(n: BigInt): BigInt = {
    if (n == 0) 1
    else n* factorial(n - 1)
  }

}


