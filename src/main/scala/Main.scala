import zio._
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.FileInputStream

object MapReduce extends ZIOAppDefault:
  def run = 
    for {
      firstLine <- lines("pg-being_ernest.txt")
      _ <- zio.Console.printLine(firstLine)
    } yield()

  def lines(file: String): Task[String] = ZIO.attempt {
    def getLines(br: BufferedReader): String  = br.readLine()
    val bufferedReader = new BufferedReader(
      new InputStreamReader(new FileInputStream(s"./txtfiles/$file")),
      2048
      )
    try getLines(bufferedReader)
    finally bufferedReader.close()
  }

