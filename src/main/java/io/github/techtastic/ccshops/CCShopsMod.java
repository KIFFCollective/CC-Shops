package io.github.techtastic.ccshops;

import dan200.computercraft.api.ComputerCraftAPI;
import dan200.computercraft.api.component.ComputerComponents;
import dan200.computercraft.api.peripheral.PeripheralCapability;
import io.github.techtastic.ccshops.turtle.ShopAPI;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@Mod(CCShopsMod.MOD_ID)
public class CCShopsMod {
    public static final String MOD_ID = "ccshops";
    public static final String SIMPLE_SHOPS_ID = "simpleshops";

    public CCShopsMod(IEventBus modBus) {
        modBus.addListener(CCShopsMod::registerCapabilities);

        // The turtle-only `shop` API. The factory runs for every computer; only turtles get the API.
        ComputerCraftAPI.registerAPIFactory(computer -> {
            var turtle = computer.getComponent(ComputerComponents.TURTLE);
            return turtle == null ? null : new ShopAPI(turtle, computer.getLabel());
        });
    }

    /** Attach the `shop` peripheral to every block entity type registered by simpleshops. */
    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        for (BlockEntityType<?> type : BuiltInRegistries.BLOCK_ENTITY_TYPE) {
            var key = BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type);
            if (!SIMPLE_SHOPS_ID.equals(key.getNamespace())) continue;
            event.registerBlockEntity(PeripheralCapability.get(), type, ShopPeripheralProvider.INSTANCE);
        }
    }
}
