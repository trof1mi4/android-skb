package com.example.myapplication.cache

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FilterBadgeCache @Inject constructor() {

    private var _hasBadge: Boolean = false

    var hasBadge: Boolean
        get() = _hasBadge
        set(value) { _hasBadge = value }
}