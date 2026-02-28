import io.ktor.server.application.*
import io.ktor.server.netty.EngineMain
import repository.AuthRepository
import repository.RunRepository
import routing.configureAuthRouting
import routing.configureRunRouting
import routing.configureSerialization

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    configureAuthRouting(repository = AuthRepository())
    configureRunRouting(repository = RunRepository())
}
