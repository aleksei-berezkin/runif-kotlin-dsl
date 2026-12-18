package runif

import jetbrains.buildServer.configs.kotlin.vcs.GitVcsRoot

object Root2 : GitVcsRoot({
    name = "Root2"
    url = "https://github.com/octocat/Hello-World"
    branch = "refs/heads/master"
})
