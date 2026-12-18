multiloader {
    setMREnvironment(mrEnvs.serverOnlyClientOptional)
    setCFEnvironment(cfEnvs.both)

    configureLoaders {
        addOptionalDependency("enhanced-world-creation")
        addDependency(
            dependency = getSimpleConfigLibDep(),
            isPublishDepEnabled = true
        )
        if (isFabric) {
            addDependency(
                dependency = getFabricApiDep(),
                isPublishDepEnabled = true
            )
            addDependency(
                dependency = getModMenuDep(),
                isPublishDepEnabled = true
            )
        }
    }
}
