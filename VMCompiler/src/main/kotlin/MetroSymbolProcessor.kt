import arch.metro.MetroVM
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.symbol.ClassKind
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.google.devtools.ksp.validate

class MetroSymbolProcessor(private val env: SymbolProcessorEnvironment) : SymbolProcessor {

    override fun process(resolver: Resolver): List<KSAnnotated> {
        val annotatedClasses = resolver
            .getSymbolsWithAnnotation(MetroVM::class.qualifiedName!!)
            .filterIsInstance<KSClassDeclaration>()
            .filter { it.classKind == ClassKind.CLASS }
            .filter(KSAnnotated::validate)
            .toList()

        annotatedClasses
            .forEach { MetroVMWriter(it, annotatedClasses).generateOutput(env) }

        return resolver
            .getSymbolsWithAnnotation(MetroVM::class.qualifiedName!!)
            .filterNot(KSAnnotated::validate)
            .toList()
    }

}