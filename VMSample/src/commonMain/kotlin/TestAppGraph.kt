import arch.metro.MetroVMFactory
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Multibinds
import dev.zacsweers.metro.Provider
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.createGraphFactory
import kotlin.reflect.KClass

@DependencyGraph(AppScope::class)
interface TestAppGraph {

    @Multibinds(allowEmpty = true)
    val screenModelFactories: Map<KClass<out MetroVMFactory>, Provider<MetroVMFactory>>

    @DependencyGraph.Factory
    interface Factory {
        fun create(
            @Provides nonAssistedDependency: NonAssistedDependency,
        ): TestAppGraph
    }

}

fun createTestAppGraph(nonAssistedDependency: NonAssistedDependency) : TestAppGraph {
    val appGraph = createGraphFactory<TestAppGraph.Factory>()
        .create(nonAssistedDependency)

    val factories = appGraph.screenModelFactories
    require(factories.isNotEmpty()) {
        "No factories were registered"
    }
    return appGraph
}