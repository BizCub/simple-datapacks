multiloader {
    setMREnvironment(mrEnvs.serverOnlyClientOptional)
    setCFEnvironment(cfEnvs.both)

    configureLoaders {
        addOptionalDependency("enhanced-world-creation")
        addDependency(
            dependency = getSimpleConfigLibDep("3.0"),
            isPublishDepEnabled = true
        )
        if (isFabric) {
            addDependency(
                dependency = "net.fabricmc.fabric-api:fabric-api:${getDep("fabric-api")}"
            )
            addDependency(
                dependency = "com.terraformersmc:modmenu:${getDep("modmenu")}",
                repository = "maven.terraformersmc.com/releases",
                isPublishDepEnabled = true
            )
        }
    }
}
