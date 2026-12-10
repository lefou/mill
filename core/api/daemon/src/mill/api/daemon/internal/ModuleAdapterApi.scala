package mill.api.daemon.internal

import scala.reflect.{ClassTag, classTag}

trait ModuleAdapterApi {

  /**
   * If possible, adapt this module to the given type.
   *
   * In pattern matches, you can also use [[ModuleAdapter]] as an extractor.
   *
   * @tparam T The adapted type
   * @return `Some(module)` if the module can be adapted, `None` otherwise.
   */
  def adaptTo[T: ClassTag]: Option[T] = {
    val rt: Class[_] = classTag[T].runtimeClass
    // In case we already implement the interface in question, use it directly
    if (rt.isAssignableFrom(this.getClass())) Some(this.asInstanceOf[T])
    else None
  }

}

object ModuleAdapter {
  def unapply[T <: ModuleAdapterApi: ClassTag](module: T): Option[T] = module.adaptTo[T]
}
