package mill.api.daemon.internal

import mill.api.daemon.internal.bsp.BspJavaModuleApi
import mill.api.daemon.internal.eclipse.GenEclipseInternalApi
import mill.api.daemon.internal.idea.{GenIdeaInternalApi, GenIdeaModuleApi}
import mill.api.daemon.internal.{EvaluatorApi, ModuleApi, TaskApi, UnresolvedPathApi}

import scala.reflect.{ClassTag, classTag}
import scala.annotation.nowarn

trait JavaModuleApi extends ModuleApi with GenIdeaModuleApi with ModuleAdapterApi {

  def moduleDepsChecked: Seq[JavaModuleApi] = Nil

  def recursiveModuleDeps: Seq[JavaModuleApi]

  def compileModuleDepsChecked: Seq[JavaModuleApi]

  def transitiveModuleCompileModuleDeps: Seq[JavaModuleApi]

  def javacOptions: TaskApi[Seq[String]]
  def mandatoryJavacOptions: TaskApi[Seq[String]]

  // BSP Tasks that sometimes need to be customized

  private[mill] def bspBuildTargetCompile(
      needsToMergeResourcesIntoCompileDest: Boolean
  ): TaskApi[java.nio.file.Path]

  private[mill] def bspCompileClassesPath(needsToMergeResourcesIntoCompileDest: Boolean)
      : TaskApi[UnresolvedPathApi[?]]

  private[mill] def bspCompileClasspath(
      needsToMergeResourcesIntoCompileDest: Boolean
  ): TaskApi[EvaluatorApi => Seq[String]]

  /**
   * Internal access to some BSP helper tasks
   */
  @deprecated
  private[mill] def bspJavaModule: () => BspJavaModuleApi

  /**
   * Internal access to some GenIdea helper tasks
   */
  @deprecated
  private[mill] def genIdeaInternal: () => GenIdeaInternalApi = null

  /**
   *  Internal access to some GenEclipse helper tasks. These are used when constructing the necessary information to
   *  create a resolved module. This in turn will be used later for creating the actual Eclipse JDT project files!
   */
  @deprecated
  private[mill] def genEclipseInternal: () => GenEclipseInternalApi = null

//  def canAdaptTo[T: ClassTag]: Boolean =
//    try {
//      adaptTo[T]
//      true
//    } catch {
//      case NonFatal(_) => false
//    }

  def adaptTo[T: ClassTag]: Option[T] = {
    val rt = classTag[T].runtimeClass
    // In case we already implement the interface in question, use it directly
    if (this.getClass() == rt) Some(this.asInstanceOf[T])
    else if (rt == classOf[BspJavaModuleApi])
      Some(bspJavaModule().asInstanceOf[T]: @nowarn("cat=deprecation"))
    else if (rt == classOf[GenIdeaInternalApi])
      Some(genIdeaInternal().asInstanceOf[T]: @nowarn("cat=deprecation"))
    else if (rt == classOf[GenEclipseInternalApi])
      Some(genEclipseInternal().asInstanceOf[T]: @nowarn("cat=deprecation"))
    else None
  }
}

object JavaModuleApi
