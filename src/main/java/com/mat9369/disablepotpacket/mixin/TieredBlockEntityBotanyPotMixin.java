package com.mat9369.disablepotpacket.mixin;

import com.ultramega.botanypotstiers.block.TieredBlockEntityBotanyPot;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraftforge.common.extensions.IForgeBlockEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(TieredBlockEntityBotanyPot.class)
public abstract class TieredBlockEntityBotanyPotMixin implements IForgeBlockEntity {
    @Override
    public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt) {
    }
}