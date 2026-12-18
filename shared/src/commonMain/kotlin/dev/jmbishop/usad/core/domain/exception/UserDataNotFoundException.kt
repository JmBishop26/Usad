package dev.jmbishop.usad.core.domain.exception

class UserDataNotFoundException(
    message: String = "User data not yet initialized"
) : Exception(message)