package mill.api.daemon.internal

import scala.reflect.{ClassTag, classTag}

trait ModuleAdapterApi {
//  def canAdaptTo[T: ClassTag]: Boolean
  def adaptTo[T: ClassTag]: Option[T] = {
    val rt: Class[_] = classTag[T].runtimeClass
    // In case we already implement the interface in question, use it directly
    if (rt.isAssignableFrom(this.getClass())) Some(this.asInstanceOf[T])
    else None
  }

}
