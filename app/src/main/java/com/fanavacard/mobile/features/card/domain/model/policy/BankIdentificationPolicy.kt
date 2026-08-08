package com.fanavacard.mobile.features.card.domain.model.policy

/**
 * How many leading PAN digits DetectBankRepository is looked up with.
 *
 * Hardcoded to one length for now (your call). The mapping this feeds
 * (which digits -> which bank) is the part that actually changes over time,
 * and that already lives behind DetectBankRepository/DetectBankDao — this
 * constant only decides how many digits to hand it. If you ever need banks
 * identifiable by a shorter prefix, this is the one place to change.
 */
object BankIdentificationPolicy {
    const val PAN_PREFIX_LENGTH = 6
}
