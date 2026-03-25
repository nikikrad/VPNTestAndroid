package com.example.vpntestandroid.domain.usecase

import com.example.vpntestandroid.domain.repository.CheckStatusRepository
import com.example.vpntestandroid.ui.vpn.Statuses
import javax.inject.Inject

class CheckStatusUseCaseImpl @Inject constructor(
    private val checkStatusRepository: CheckStatusRepository
): CheckStatusUseCase {
    override suspend fun invoke(): Statuses {
        return checkStatusRepository.checkStatus()
    }
}