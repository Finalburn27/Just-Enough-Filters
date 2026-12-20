package finalchance27.justenoughfilters.glyph;

import com.hollingsworth.arsnouveau.api.spell.AbstractAugment;
import com.hollingsworth.arsnouveau.api.spell.AbstractEffect;
import com.hollingsworth.arsnouveau.api.spell.SpellContext;
import com.hollingsworth.arsnouveau.api.spell.SpellResolver;
import com.hollingsworth.arsnouveau.api.spell.SpellStats;
import finalchance27.justenoughfilters.Justenoughfilters;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

/**
 * Throwaway effect used to confirm that this addon's glyphs register and show up in Ars Nouveau.
 * It shows a message above the hotbar naming whatever it hit. Remove it once real glyphs exist.
 */
public class EffectTestPing extends AbstractEffect {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(Justenoughfilters.MODID, "glyph_test_ping");
    public static final EffectTestPing INSTANCE = new EffectTestPing();

    public EffectTestPing() {
        super(ID, "Test Ping");
    }

    @Override
    protected int getDefaultManaCost() {
        return 1;
    }

    @Override
    protected @NotNull Set<AbstractAugment> getCompatibleAugments() {
        return Set.of();
    }

    @Override
    public void onResolveEntity(EntityHitResult rayTraceResult, Level world, @NotNull LivingEntity shooter, SpellStats spellStats, SpellContext spellContext, SpellResolver resolver) {
        ping(shooter, Component.literal("Test Ping hit entity: ").append(rayTraceResult.getEntity().getName()));
    }

    @Override
    public void onResolveBlock(BlockHitResult rayTraceResult, Level world, @NotNull LivingEntity shooter, SpellStats spellStats, SpellContext spellContext, SpellResolver resolver) {
        ping(shooter, Component.literal("Test Ping hit block at " + rayTraceResult.getBlockPos().toShortString()));
    }

    private static void ping(LivingEntity shooter, Component message) {
        if (shooter instanceof Player player) {
            player.displayClientMessage(message, true);
        }
    }

    @Override
    public String getBookDescription() {
        return "Test glyph. Shows a message above the hotbar naming whatever the spell hits.";
    }
}
