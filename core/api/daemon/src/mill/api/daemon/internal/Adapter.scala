package mill.api.daemon.internal

trait Adapter[T] {
  def get: T
}

object Adapter {
  def apply[T](module: ModuleApi, adapted: T): Adapter[T] = new AdapterImpl(module, adapted)

  private[internal] class AdapterImpl[T](module: ModuleApi, adapted: T) extends Adapter[T] {
    override def get: T = adapted
  }
}
