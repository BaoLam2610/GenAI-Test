package com.lambao.training.domain.usecase.base

/**
 * Base UseCase for simple one-time execution
 * Following Clean Architecture principles
 */
abstract class UseCase<in P, out R> {

    /**
     * Execute the use case
     */
    abstract suspend operator fun invoke(params: P): R
}

/**
 * UseCase without parameters
 */
abstract class NoParamsUseCase<out R> {

    /**
     * Execute the use case without parameters
     */
    abstract suspend operator fun invoke(): R
}
