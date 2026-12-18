import jetbrains.buildServer.configs.kotlin.*
import runif.*

version = "2026.1"

project {
    vcsRoot(Root2)
    pipeline(Status01)
    pipeline(StatusAndBranch01a)
    pipeline(Branch02)
    pipeline(ServiceMsg03)
    pipeline(Test04)
    pipeline(JobFailed05)
    pipeline(StepId10)
}
