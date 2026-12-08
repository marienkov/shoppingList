package com.marvol.shoppinglist.platform.share

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FakeShareSheetTest {

    @Test
    fun shareRecordsPayloadCorrectly() {
        val fakeShareSheet = FakeShareSheet()
        assertNull(fakeShareSheet.lastSharedPayload)
        assertTrue(fakeShareSheet.sharedPayloads.isEmpty())

        val payload = SharePayload(
            filePath = "/path/to/list.html",
            title = "Shopping List",
            message = "Check out my shopping list!"
        )

        fakeShareSheet.share(payload)

        assertEquals(1, fakeShareSheet.sharedPayloads.size)
        assertEquals(payload, fakeShareSheet.lastSharedPayload)
        assertEquals("/path/to/list.html", fakeShareSheet.lastSharedPayload?.filePath)
        assertEquals("text/html", fakeShareSheet.lastSharedPayload?.mimeType)
    }

    @Test
    fun clearResetsSharedPayloads() {
        val fakeShareSheet = FakeShareSheet()
        val payload = SharePayload(
            filePath = "/path/to/list.html",
            title = "Shopping List",
            message = "Check out my shopping list!"
        )

        fakeShareSheet.share(payload)
        assertEquals(1, fakeShareSheet.sharedPayloads.size)

        fakeShareSheet.clear()
        assertTrue(fakeShareSheet.sharedPayloads.isEmpty())
        assertNull(fakeShareSheet.lastSharedPayload)
    }
}
