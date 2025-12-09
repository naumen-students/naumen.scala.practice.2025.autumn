object Main extends App {
  val template = (greeting: String, name: String) =>
    s"$greeting, Скала! Это $name"

  val greetings = List("Привет", "Hola", "Guten tag")
  val names = List("Алехин Дима")

  def reverseName(name: String): String = name.reverse

  def printGreetingsFor(name: String): Unit =
    greetings.foreach(g => println(template(g, name)))

  names.foreach(printGreetingsFor)

  names.map(reverseName).foreach(printGreetingsFor)
  }


