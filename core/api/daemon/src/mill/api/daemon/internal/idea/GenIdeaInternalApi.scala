package mill.api.daemon.internal.idea

import mill.api.daemon.internal.{PathRefApi, TaskApi}
import mill.api.daemon.internal.ModuleApi

trait GenIdeaInternalApi extends ModuleApi {

  private[mill] def genIdeaResolvedModule(
      ideaConfigVersion: Int,
      segments: mill.api.daemon.Segments
  ): TaskApi[ResolvedModule]

  private[mill] def ideaCompileOutput: TaskApi[PathRefApi]

}
