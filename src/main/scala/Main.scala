import zio._
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.FileInputStream

object MapReduce extends ZIOAppDefault:
  def run = 
    for {
      count <- lines("awdwd")
      _ <- zio.Console.printLine(count)
    } yield()

  def lines(file: String): Task[Long] = ZIO.attempt {
    def countLines(br: BufferedReader): Long = br.lines().count()
    val bufferedReader = new BufferedReader(
      new InputStreamReader(new FileInputStream("./txtfiles/pg-being_ernest.txt")),
      2048
      )
    try countLines(bufferedReader)
    finally bufferedReader.close()
  }

