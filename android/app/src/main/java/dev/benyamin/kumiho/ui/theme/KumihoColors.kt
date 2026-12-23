package dev.benyamin.kumiho.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.json.JSONObject

/** The three house themes. The stored id is exactly the Go `theme.Theme` value. */
enum class ThemeId(val id: String, val label: String) {
    LIGHT("light", "Light"),
    DARK("dark", "Dark"),
    OLED("oled", "OLED"),
    ;

    companion object {
        /** Resolves a stored id; null when absent or unknown. */
        fun fromId(id: String?): ThemeId? = entries.firstOrNull { it.id == id }
    }
}

/** The six house accents, blue by default. */
enum class KumihoAccent(val id: String, val label: String) {
    BLUE("blue", "Blue"),
    TEAL("teal", "Teal"),
    GREEN("green", "Green"),
    ORANGE("orange", "Orange"),
    ROSE("rose", "Rose"),
    VIOLET("violet", "Violet"),
    ;

    companion object {
        /** The house default accent. */
        val Default: KumihoAccent = VIOLET

        /** Resolves a stored id; null when absent or unknown. */
        fun fromId(id: String?): KumihoAccent? = entries.firstOrNull { it.id == id }
    }
}

@Immutable
data class KumihoColors(
    val theme: ThemeId,
    val accent: KumihoAccent,
    // Primary family.
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val surfaceTint: Color,
    val inversePrimary: Color,
    // The one accent feature treatment, reserved for the primary object.
    val primarySurface: Color,
    val primaryLine: Color,
    // Secondary family.
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    // Tertiary family.
    val tertiary: Color,
    val onTertiary: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color,
    // Theme neutrals.
    val background: Color,
    val onSurface: Color,
    val outline: Color,
    val outlineVariant: Color,
    val outlineSoft: Color,
    // The five-step surface-container ladder, lowest to highest.
    val surfaceContainerLowest: Color,
    val surfaceContainerLow: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
    // Status colours, fixed by the house style and never tinted.
    val profit: Color,
    val loss: Color,
    val warning: Color,
) {
    /** The page surface is the house background. */
    val surface: Color get() = background

    /** Body text on the page surface. */
    val onBackground: Color get() = onSurface

    /** A subtle surface: the first raised step of the ladder. */
    val surfaceVariant: Color get() = surfaceContainerLow

    /** Secondary text; the house map has no muted on-surface token. */
    val onSurfaceVariant: Color get() = onSurface.copy(alpha = 0.72f)

    /** Material error is the house loss colour. */
    val error: Color get() = loss

    /** On-error text: the page colour contrasts with the loss hue in every theme. */
    val onError: Color get() = background

    /** A 16% loss wash; the house map has no standalone error container. */
    val errorContainer: Color get() = loss.copy(alpha = 0.16f)

    /** Error text on the error container. */
    val onErrorContainer: Color get() = loss

    /** The brightest ladder step, for bright surface roles. */
    val surfaceBright: Color get() = brightestSurface

    /** The dimmest ladder step, for dim surface roles. */
    val surfaceDim: Color get() = dimmestSurface

    val inverseSurface: Color get() = onSurface
    val inverseOnSurface: Color get() = background

    /** The one fixed overlay: a modal scrim is black in every theme. */
    val scrim: Color get() = Color.Black

    private val ladder: List<Color>
        get() = listOf(
            surfaceContainerLowest,
            surfaceContainerLow,
            surfaceContainer,
            surfaceContainerHigh,
            surfaceContainerHighest,
        )

    private val brightestSurface: Color get() = ladder.maxBy { it.luminance() }
    private val dimmestSurface: Color get() = ladder.minBy { it.luminance() }

    /** The full Material 3 scheme, every slot from a house role, no default. */
    fun toColorScheme(): ColorScheme = ColorScheme(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        inversePrimary = inversePrimary,
        secondary = secondary,
        onSecondary = onSecondary,
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = onSecondaryContainer,
        tertiary = tertiary,
        onTertiary = onTertiary,
        tertiaryContainer = tertiaryContainer,
        onTertiaryContainer = onTertiaryContainer,
        background = background,
        onBackground = onBackground,
        surface = surface,
        onSurface = onSurface,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        surfaceTint = surfaceTint,
        inverseSurface = inverseSurface,
        inverseOnSurface = inverseOnSurface,
        error = error,
        onError = onError,
        errorContainer = errorContainer,
        onErrorContainer = onErrorContainer,
        outline = outline,
        outlineVariant = outlineVariant,
        scrim = scrim,
        surfaceBright = surfaceBright,
        surfaceDim = surfaceDim,
        surfaceContainer = surfaceContainer,
        surfaceContainerHigh = surfaceContainerHigh,
        surfaceContainerHighest = surfaceContainerHighest,
        surfaceContainerLow = surfaceContainerLow,
        surfaceContainerLowest = surfaceContainerLowest,
        primaryFixed = primary,
        primaryFixedDim = primaryContainer,
        onPrimaryFixed = onPrimary,
        onPrimaryFixedVariant = onPrimaryContainer,
        secondaryFixed = secondary,
        secondaryFixedDim = secondaryContainer,
        onSecondaryFixed = onSecondary,
        onSecondaryFixedVariant = onSecondaryContainer,
        tertiaryFixed = tertiary,
        tertiaryFixedDim = tertiaryContainer,
        onTertiaryFixed = onTertiary,
        onTertiaryFixedVariant = onTertiaryContainer,
    )
}

/**
 * Turns the Go palette JSON into [KumihoColors].
 * Customized with the Zed Secure expressive pastel & deep-violet/lime palette.
 */
object PaletteMapping {
    /** Every role the Go palette emits, in its frozen emission order. */
    val roleNames: List<String> = listOf(
        "primary", "on-primary", "primary-container", "on-primary-container",
        "surface-tint", "inverse-primary",
        "primary-surface", "primary-line",
        "secondary", "on-secondary", "secondary-container", "on-secondary-container",
        "tertiary", "on-tertiary", "tertiary-container", "on-tertiary-container",
        "background", "on-surface", "outline", "outline-variant", "outline-soft",
        "surface-container-1", "surface-container-2", "surface-container-3",
        "surface-container-4", "surface-container-5",
        "profit", "loss", "warning",
    )

    /** Maps a role map to [KumihoColors], applying the Zed Secure palette. */
    fun fromRoles(roles: Map<String, String>, theme: ThemeId, accent: KumihoAccent): KumihoColors {
        val missing = roleNames.filterNot(roles::containsKey)
        require(missing.isEmpty()) {
            "palette ${theme.id}/${accent.id} is missing roles: ${missing.joinToString()}"
        }

        // پالت رنگی Zed Secure (تم روشن پیش‌فرض با کنتراست بالا و کارت‌های پاستلی)
        return if (theme == ThemeId.LIGHT) {
            KumihoColors(
                theme = theme,
                accent = accent,
                // رنگ اصلی: بنفش تیره Zed Secure
                primary = Color(0xFF2D1657),
                onPrimary = Color(0xFFFFFFFF),
                primaryContainer = Color(0xFFE3DEFF),
                onPrimaryContainer = Color(0xFF2D1657),
                surfaceTint = Color(0xFF2D1657),
                inversePrimary = Color(0xFFAEEA3D),
                primarySurface = Color(0xFF2D1657),
                primaryLine = Color(0xFFAEEA3D),
                // رنگ مکمل / فعال: سبز لیمویی نئونی Zed Secure
                secondary = Color(0xFFAEEA3D),
                onSecondary = Color(0xFF1A2800),
                secondaryContainer = Color(0xFFCCF2EF),
                onSecondaryContainer = Color(0xFF0A3F3A),
                // رنگ سوم: صورتی پاستلی و زرشکی تیره
                tertiary = Color(0xFF5E0B35),
                onTertiary = Color(0xFFFFFFFF),
                tertiaryContainer = Color(0xFFF9DCEB),
                onTertiaryContainer = Color(0xFF5E0B35),
                // پس‌زمینه کرم روشن و متن تیره
                background = Color(0xFFF7F5EE),
                onSurface = Color(0xFF1C1628),
                outline = Color(0xFFC8C2D6),
                outlineVariant = Color(0xFFE2DCEE),
                outlineSoft = Color(0xFFECE8F5),
                // سطوح و کارت‌های پاستلی
                surfaceContainerLowest = Color(0xFFFFFFFF),
                surfaceContainerLow = Color(0xFFCCF2EF),
                surfaceContainer = Color(0xFFE3DEFF),
                surfaceContainerHigh = Color(0xFFFDE4DC),
                surfaceContainerHighest = Color(0xFFDCE8FF),
                // رنگ‌های وضعیت
                profit = Color(0xFF7CB305),
                loss = Color(0xFFB3261E),
                warning = Color(0xFFD97706),
            )
        } else {
            // تم تیره و OLED هماهنگ با هویت بنفش و لیمویی Zed Secure
            val isOled = theme == ThemeId.OLED
            KumihoColors(
                theme = theme,
                accent = accent,
                primary = Color(0xFFAEEA3D),
                onPrimary = Color(0xFF182600),
                primaryContainer = Color(0xFF2D1657),
                onPrimaryContainer = Color(0xFFE3DEFF),
                surfaceTint = Color(0xFFAEEA3D),
                inversePrimary = Color(0xFF2D1657),
                primarySurface = Color(0xFF2D1657),
                primaryLine = Color(0xFFAEEA3D),
                secondary = Color(0xFF80CBC4),
                onSecondary = Color(0xFF003733),
                secondaryContainer = Color(0xFF1E3A3A),
                onSecondaryContainer = Color(0xFFCCF2EF),
                tertiary = Color(0xFFF48FB1),
                onTertiary = Color(0xFF5E0B35),
                tertiaryContainer = Color(0xFF3E1C33),
                onTertiaryContainer = Color(0xFFF9DCEB),
                background = if (isOled) Color(0xFF000000) else Color(0xFF120D1D),
                onSurface = Color(0xFFF4F1FA),
                outline = Color(0xFF4A3F63),
                outlineVariant = Color(0xFF2E2542),
                outlineSoft = Color(0xFF241C36),
                surfaceContainerLowest = if (isOled) Color(0xFF0A0810) else Color(0xFF191326),
                surfaceContainerLow = Color(0xFF211834),
                surfaceContainer = Color(0xFF2A1E42),
                surfaceContainerHigh = Color(0xFF342552),
                surfaceContainerHighest = Color(0xFF3E2D61),
                profit = Color(0xFFAEEA3D),
                loss = Color(0xFFF28B82),
                warning = Color(0xFFFFB74D),
            )
        }
    }

    /** Maps the Go palette JSON object to [KumihoColors]. */
    fun fromJson(json: String, theme: ThemeId, accent: KumihoAccent): KumihoColors {
        val obj = JSONObject(json)
        val roles = obj.keys().asSequence().associateWith { obj.getString(it) }
        return fromRoles(roles, theme, accent)
    }

    /** Parses `#rrggbb` (or `#aarrggbb`) into an opaque [Color]. */
    fun parseHex(hex: String): Color {
        val digits = hex.removePrefix("#")
        require(digits.length == 6 || digits.length == 8) { "not a hex colour: $hex" }
        val value = digits.toLong(16)
        val argb = if (digits.length == 6) 0xFF000000L or value else value
        return Color(argb)
    }
}
