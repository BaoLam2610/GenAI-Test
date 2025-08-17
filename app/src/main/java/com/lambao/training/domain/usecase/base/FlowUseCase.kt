package com.lambao.training.domain.usecase.base

import kotlinx.coroutines.flow.Flow

/**
 * Base FlowUseCase for streaming data or continuous updates
 * Following Clean Architecture principles
 */
abstract class FlowUseCase<in P, out R> {

    /**
     * Execute the use case and return a Flow
     */
    abstract operator fun invoke(params: P): Flow<R>
}

/**
 * FlowUseCase without parameters
 */
abstract class NoParamsFlowUseCase<out R> {

    /**
     * Execute the use case without parameters and return a Flow
     */
    abstract operator fun invoke(): Flow<R>
}
