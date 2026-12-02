// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 Flowpay

package com.flowpay.app.utils

/**
 * Parser transaction ids are stored as `<reference>_<epoch millis>` — the
 * timestamp keeps rows unique when a bank reuses a reference, and is
 * meaningless to the reader. Shown whole, the detail dialog displayed and
 * copied a reference that does not exist at the bank. Display and copy
 * surfaces share this helper so they cannot drift apart again. Ids without
 * the separator (`TXN…`) and ids whose reference part is blank are returned
 * unchanged.
 */
fun String.displayBankReference(): String = substringBeforeLast('_').ifBlank { this }
