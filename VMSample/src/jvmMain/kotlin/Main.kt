
fun main() {
    val graph = createTestAppGraph(NonAssistedDependency())
    println("Graph was created successfully: screenModelFactories are not empty - ${graph.screenModelFactories}")
}