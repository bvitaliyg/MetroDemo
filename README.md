- `VMCompiler` - KSP processor
- `VMRuntime` - basic annitations and runtime
- `VMSample` - the actual example.

Only Jvm target exists, which is enought for demo.

`ManuallyGeneratedFactory` is a example of copy-pasted (from generated code) factory, that works fine when added to project source files.
You can uncomment it (and comment KSP processor in `build.gradle.kts`) to check the behaviour.

The entrypoint is main function in `VMSample` (`jvmMain`).
