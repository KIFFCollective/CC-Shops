package io.github.techtastic.ccshops;

import dan200.computercraft.api.peripheral.IPeripheral;
import io.github.techtastic.ccshops.peripheral.SimpleShopCommandPeripheral;
import io.github.techtastic.ccshops.peripheral.SimpleShopPeripheral;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.ICapabilityProvider;
import org.jetbrains.annotations.Nullable;
import wolforce.simpleshops.SimpleShopTileEntity;

public final class ShopPeripheralProvider implements ICapabilityProvider<BlockEntity, Direction, IPeripheral> {
    public static final ShopPeripheralProvider INSTANCE = new ShopPeripheralProvider();
    private static final ResourceLocation COMMAND_COMPUTER = ResourceLocation.fromNamespaceAndPath("computercraft", "computer_command");

    private ShopPeripheralProvider() {
    }

    @Nullable
    @Override
    public IPeripheral getCapability(BlockEntity be, @Nullable Direction side) {
        if (!(be instanceof SimpleShopTileEntity shop) || be.getLevel() == null) return null;
        // The shop only offers its write API to an adjacent command computer.
        return side != null && isCommandComputer(be.getLevel(), be, side)
                ? new SimpleShopCommandPeripheral(shop) : new SimpleShopPeripheral(shop);
    }

    private static boolean isCommandComputer(Level level, BlockEntity shop, Direction side) {
        BlockEntity neighbour = level.getBlockEntity(shop.getBlockPos().relative(side));
        return neighbour != null && COMMAND_COMPUTER.equals(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(neighbour.getType()));
    }
}
