package mill.script.asm

import java.nio.file.Path

trait AsmWorker {

  def findMainArgsMethods(classesDir: Path): Array[String]

  def generateSyntheticClasses(classesDir: Path, mainMethods: Array[String]): Unit

}
