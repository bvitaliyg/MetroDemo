//// for testing, uncomment this file and
//// disable VMCompiler KSP in build.gradle.kts
//
//import arch.metro.MetroVMFactory
//import arch.metro.MetroVMFactoryKey
//import dev.zacsweers.metro.AppScope
//import dev.zacsweers.metro.AssistedFactory
//import dev.zacsweers.metro.ContributesIntoMap
//import dev.zacsweers.metro.Origin
//import kotlin.String
//
//@AssistedFactory
//@MetroVMFactoryKey(TestVMModelFactory::class)
//@ContributesIntoMap(scope = AppScope::class)
//@Origin(TestVMModel::class)
//public fun interface TestVMModelFactory : MetroVMFactory {
//    public fun create(id: String): TestVMModel
//}
