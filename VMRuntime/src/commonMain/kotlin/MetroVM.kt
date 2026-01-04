package arch.metro

import dev.zacsweers.metro.AppScope
import kotlin.reflect.KClass

// btw, it'd be great to have @AssistedInjectMarker or something,
// so only one annotation could be used for VMs
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.BINARY)
annotation class MetroVM(
    val scope: KClass<*> = AppScope::class,
)
