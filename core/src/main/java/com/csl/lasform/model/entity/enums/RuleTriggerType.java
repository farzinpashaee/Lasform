package com.csl.lasform.model.entity.enums;

/** What a {@link com.csl.lasform.model.entity.Rule} fires on — a single device, every device in a
 *  category, or every device carrying a given free-text tag. */
public enum RuleTriggerType {
    DEVICE,
    CATEGORY,
    TAG
}
