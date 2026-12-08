package mill.api.daemon.internal

import scala.reflect.ClassTag

trait ModuleAdapterApi {
//  def canAdaptTo[T: ClassTag]: Boolean
  def adaptTo[T: ClassTag]: Option[T]
}
