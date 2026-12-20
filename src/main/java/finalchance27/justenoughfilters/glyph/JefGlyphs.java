package finalchance27.justenoughfilters.glyph;

import com.hollingsworth.arsnouveau.api.registry.GlyphRegistry;

/**
 * Registers every glyph this addon adds to Ars Nouveau.
 * Must be called from the mod constructor: Ars creates the glyph items when the item registry event fires.
 */
public final class JefGlyphs {

    private JefGlyphs() {
    }

    public static void registerAll() {
        GlyphRegistry.registerSpell(EffectTestPing.INSTANCE);
    }
}
