package runif

import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.script
import jetbrains.buildServer.configs.kotlin.pipelines.*

object StepId10 : Pipeline({
    id("StepId10")
    name = "10-step-id"

    repositories {
        repository(DslContext.settingsRoot)
    }

    job {
        id("Job1")
        name = "Job 1"
        allowReuse = false

        steps {
            script {
                name = "Deploy"
                id = "deploy"
                scriptContent = "exit 1"
            }
            script {
                name = "On deploy failure"
                executionMode = BuildStep.ExecutionMode.RUN_ON_FAILURE // steps-successful-or-failed
                conditions {
                    equals("teamcity.build.step.status.deploy", "failure")
                }
                scriptContent = "echo deploy failed"
            }
            script {
                name = "On deploy success"
                executionMode = BuildStep.ExecutionMode.RUN_ON_FAILURE // steps-successful-or-failed
                conditions {
                    equals("teamcity.build.step.status.deploy", "success")
                }
                scriptContent = "echo deploy succeeded"
            }
            script {
                name = "No id"
                scriptContent = "echo no id"
            }
        }
    }
})
