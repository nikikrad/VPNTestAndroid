package com.example.vpntestandroid.app.mapper

interface Mapper<FROM, TO> {
    operator fun invoke(from: FROM): TO
}