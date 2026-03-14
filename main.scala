// Scala 3 方法缩进语法示例
@main
def main(): Unit =
  // Scala 3 缩进语法 - 方法定义

  // 多行方法
  def greet(name: String): String =
    val prefix = "Hello"
    s"$prefix, $name!"

  println(greet("Alice"))

  // 缩进方法体
  def calculate(a: Int, b: Int): Int =
    val sum = a + b
    val doubled = sum * 2
    val finalValue = doubled - 1
    finalValue

  println(s"calculate(3, 4): ${calculate(3, 4)}")

  // 多行 lambda
  val result = List(1, 2, 3).map { n =>
    val doubled = n * 2
    val padded = doubled + 1
    padded
  }
  println(s"多行 lambda: $result")

  // 多行 if
  def describe(n: Int): String =
    if n > 0 then
      "positive"
    else if n < 0 then
      "negative"
    else
      "zero"

  println(s"describe(5): ${describe(5)}")
  println(s"describe(-3): ${describe(-3)}")
  println(s"describe(0): ${describe(0)}")

  // 多行 try
  def safeDivide(a: Int, b: Int): String =
    try
      val result = a / b
      s"Result: $result"
    catch
      case e: ArithmeticException => "Cannot divide by zero"
    finally
      println("Division operation attempted")

  println(safeDivide(10, 2))
  println(safeDivide(10, 0))

  // 多行 for
  def processList(list: List[Int]): List[Int] =
    for
      n <- list
      if n > 0
      doubled = n * 2
      if doubled > 5
    yield doubled

  println(s"processList: ${processList(List(1, 2, 3, 4, 5))}")

  // 多行 match
  def categorize(n: Int): String = n match
  case 1 => "one"
  case 2 => "two"
  case _ => "other"

  println(s"categorize(1): ${categorize(1)}")
  println(s"categorize(10): ${categorize(10)}")
