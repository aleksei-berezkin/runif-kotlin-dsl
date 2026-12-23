package runif

import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.script
import jetbrains.buildServer.configs.kotlin.pipelines.*

object JobFailed05 : Pipeline({
    id("JobFailed05")
    name = "05-job-failed"

    repositories {
        repository(DslContext.settingsRoot)
        repository(Root2, enabledByDefault = false)
    }

    job {
        id("Job1")
        name = "Job 1"
        allowReuse = false

        repositories {
            repository(DslContext.settingsRoot)
            repository(Root2)
        }

        steps {
            script {
                scriptContent = "echo 'Hi branch'"
                executionMode = BuildStep.ExecutionMode.RUN_ONLY_ON_FAILURE // job-failed
            }
        }
    }
})
