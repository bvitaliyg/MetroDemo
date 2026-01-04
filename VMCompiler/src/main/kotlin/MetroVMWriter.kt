import arch.metro.MetroVM
import arch.metro.MetroVMFactory
import arch.metro.MetroVMFactoryKey
import com.google.devtools.ksp.processing.Dependencies
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.google.devtools.ksp.symbol.KSType
import com.google.devtools.ksp.symbol.Modifier
import com.squareup.kotlinpoet.AnnotationSpec
import com.squareup.kotlinpoet.ClassName
import com.squareup.kotlinpoet.FileSpec
import com.squareup.kotlinpoet.FunSpec
import com.squareup.kotlinpoet.KModifier
import com.squareup.kotlinpoet.TypeSpec
import com.squareup.kotlinpoet.asTypeName
import com.squareup.kotlinpoet.ksp.toClassName
import com.squareup.kotlinpoet.ksp.toTypeName
import com.squareup.kotlinpoet.ksp.writeTo
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Origin

class MetroVMWriter(
    private val sourceClass: KSClassDeclaration,
    private val annotatedClasses: List<KSClassDeclaration>,
) {

    fun generateOutput(env: SymbolProcessorEnvironment) {
        val generatedClassName = sourceClass.toClassName().peerClass(sourceClass.simpleName.asString() + "Factory")
        FileSpec
            .builder(generatedClassName)
            .addType(generateRootClass(generatedClassName))
            .build()
            .writeTo(
                codeGenerator = env.codeGenerator,
                dependencies = Dependencies(
                    aggregating = true,
                    sources = annotatedClasses.mapNotNull(KSClassDeclaration::containingFile).toTypedArray(),
                )
            )
    }

    private fun generateRootClass(generatedClassName: ClassName): TypeSpec {
        val annotation = sourceClass.annotations.first { it.annotationType.toTypeName() == MetroVMTypeName }
        val scopeType = annotation.arguments.first { it.name!!.asString() == "scope" }.value as KSType


        val primaryConstructor = sourceClass.primaryConstructor ?: error("No primary constructor found for class ${sourceClass.qualifiedName}")

        return TypeSpec
            .funInterfaceBuilder(generatedClassName)
            .addModifiers(
                if (Modifier.INTERNAL in sourceClass.modifiers) {
                    setOf(KModifier.INTERNAL)
                } else {
                    emptySet()
                }
            )
            .addAnnotation(AssistedFactory::class)
            .addAnnotation(
                AnnotationSpec
                    .builder(MetroVMFactoryKey::class)
                    .addMember("%T::class", generatedClassName)
                    .build()
            )
            .addAnnotation(
                AnnotationSpec
                    .builder(ContributesIntoMap::class)
                    .addMember("scope = %T::class", scopeType.toTypeName())
                    .build()
            )
            .addAnnotation(
                AnnotationSpec
                    .builder(Origin::class)
                    .addMember("%T::class", sourceClass.toClassName())
                    .build()
            )
            .addSuperinterface(
                MetroVMFactory::class
            )
            .addFunction(
                FunSpec.builder("create")
                    .apply {
                        primaryConstructor
                            .parameters
                            .filter { it.annotations.any { it.annotationType.toTypeName() == MetroAssistedTypeName } }
                            .forEach { assisted ->
                                addParameter(
                                    name = assisted.name!!.asString(),
                                    type = assisted.type.toTypeName(),
                                )
                            }
                    }
                    .addModifiers(KModifier.ABSTRACT)
                    .returns(sourceClass.toClassName())
                    .build()
            )
            .build()
    }

    private companion object {
        val MetroVMTypeName = MetroVM::class.asTypeName()
        val MetroAssistedTypeName = Assisted::class.asTypeName()
    }

}