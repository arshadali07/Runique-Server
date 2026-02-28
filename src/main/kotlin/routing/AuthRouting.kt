package routing

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import model.client.auth.login.LoginRequestDto
import model.client.auth.register.RegisterRequestDto
import repository.AuthRepository

fun Application.configureAuthRouting(
    repository: AuthRepository
) {
    routing {
        //Authentications
        post(path = "/register") {
            val request = call.receive<RegisterRequestDto>()
            val isUserRegistered = repository.registerUser(request = request)
            if (isUserRegistered) {
                call.respond(HttpStatusCode.OK)
            } else {
                call.respond(HttpStatusCode.BadRequest)
            }
        }

        post(path = "/login") {
            val request = call.receive<LoginRequestDto>()
            val loginResponse = repository.loginUser(request = request)

            println(loginResponse)
            call.respond(
                status = HttpStatusCode.OK,
                message = loginResponse
            )
        }
    }
}