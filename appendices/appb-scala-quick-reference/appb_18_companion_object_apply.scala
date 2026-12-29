class Isbn(val value: String)

object Isbn {
  def apply(raw: String): Isbn = new Isbn(raw.replace("-", ""))
}

println(Isbn("978-1-23-456789-7").value)
