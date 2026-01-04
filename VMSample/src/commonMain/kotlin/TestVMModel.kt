import arch.metro.MetroVM
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedInject

@MetroVM
class TestVMModel @AssistedInject constructor(
    @Assisted id: String,
    nonAssistedDependency: NonAssistedDependency,
)