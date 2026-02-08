package subaraki.telepads.registry.mod_bus;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import subaraki.telepads.mod.Telepads;
import subaraki.telepads.registry.TelepadItems;

@EventBusSubscriber(modid = Telepads.MODID, bus = Bus.MOD)
public class RegisterCreativeTabs {

    @SubscribeEvent
    public static void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(TelepadItems.TELEPAD.get());
        } else if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(TelepadItems.TOGGLER.get());
            event.accept(TelepadItems.TRANSMITTER.get());
            event.accept(TelepadItems.CYCLE_ROD.get());
            event.accept(TelepadItems.PUBLIC_TOGGLE_ROD.get());
        } else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(TelepadItems.BEAD.get());
            event.accept(TelepadItems.NECKLACE.get());
        }
    }
}
