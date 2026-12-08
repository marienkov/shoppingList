package com.marvol.shoppinglist.platform.share

class FakeShareSheet : ShareSheet {
    private val _sharedPayloads = mutableListOf<SharePayload>()
    val sharedPayloads: List<SharePayload> get() = _sharedPayloads.toList()

    val lastSharedPayload: SharePayload? get() = _sharedPayloads.lastOrNull()

    override fun share(payload: SharePayload) {
        _sharedPayloads.add(payload)
    }

    fun clear() {
        _sharedPayloads.clear()
    }
}
