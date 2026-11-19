package com.esmpfun.betterend.setup

/**
 * One setting in the `/betterend setup` tour. Both renderers read the same catalog; the text
 * lives in messages.yml under `setup.steps.<id>.title` and `.desc`.
 */
sealed class SetupStep {
    abstract val id: String
    abstract val configPath: String

    val titleKey: String get() = "setup.steps.$id.title"
    val descKey: String get() = "setup.steps.$id.desc"

    /** A true/false setting: Turn on, Turn off, or skip. */
    class Toggle(
        override val id: String,
        override val configPath: String,
        val default: Boolean,
    ) : SetupStep()

    /** A pick-one setting. Skip keeps the current value. */
    class Choice(
        override val id: String,
        override val configPath: String,
        val options: List<ChoiceOption>,
        /** Turns a stored value that matches no option into the "Currently: ..." text. */
        val formatCurrent: ((Any?) -> String)? = null,
    ) : SetupStep() {
        fun optionFor(value: Any?): ChoiceOption? =
            options.firstOrNull { it.value.toString().equals(value?.toString(), ignoreCase = true) }
    }
}

/** One option of a [SetupStep.Choice]; [optionId] is what `/betterend setup set <step> <optionId>` names. */
data class ChoiceOption(
    val optionId: String,
    val labelKey: String,
    val value: Any,
)
