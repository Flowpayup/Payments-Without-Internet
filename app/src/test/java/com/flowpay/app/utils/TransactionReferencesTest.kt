// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 Flowpay

package com.flowpay.app.utils

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Pins the suffix-stripping rule the detail dialog was missing: a stored
 * `bankRef` is `<reference>_<epoch millis>`, and anything shown or copied
 * must be the reference alone, since the suffixed form does not exist at
 * the bank.
 */
class TransactionReferencesTest {

    @Test
    fun `strips the uniqueness suffix from a stored bank reference`() {
        assertEquals("512233440091", "512233440091_1785952502285".displayBankReference())
    }

    @Test
    fun `returns generated ids without a separator unchanged`() {
        assertEquals("TXN1785952502285", "TXN1785952502285".displayBankReference())
    }

    @Test
    fun `keeps an id whose reference part is blank`() {
        assertEquals("_1785952502285", "_1785952502285".displayBankReference())
    }

    @Test
    fun `strips only the last suffix from a reference that itself contains underscores`() {
        assertEquals("UTR_ABC123", "UTR_ABC123_1785952502285".displayBankReference())
    }
}
