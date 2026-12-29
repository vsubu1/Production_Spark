class Book(val title: String)
class Novel(title: String) extends Book(title)
class Printer[-A](format: A => String) { def print(a: A): Unit = println(format(a)) }

val bookPrinter: Printer[Book] = new Printer[Book](b => s"Book: ${b.title}")
val novelPrinter: Printer[Novel] = bookPrinter
novelPrinter.print(new Novel("Maple Tales"))
