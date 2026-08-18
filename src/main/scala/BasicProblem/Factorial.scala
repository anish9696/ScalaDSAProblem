package BasicProblem

object Factorial extends App{
  def factorial(n: BigInt): BigInt ={
    if (n == 0) return 1
    else n* factorial(n-1)
  }
  println(factorial(5))
}
