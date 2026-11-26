package com.college.adamantite.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;

// Блок динамита. Один класс на оба вида: отличаются только силой взрыва и огнём.
public class DynamiteBlock extends Block {

    private final float power;   // сила взрыва
    private final boolean fire;  // поджигать ли блоки вокруг

    public DynamiteBlock(float power, boolean fire) {
        super(AbstractBlock.Properties.create(Material.TNT)
                .zeroHardnessAndResistance()
                .sound(SoundType.PLANT));
        this.power = power;
        this.fire = fire;
    }

    // Нажатие ПКМ по блоку: если в руке огниво - поджигаем
    @Override
    public ActionResultType onBlockActivated(BlockState state, World world, BlockPos pos,
                                             PlayerEntity player, Hand hand, BlockRayTraceResult hit) {
        ItemStack stack = player.getHeldItem(hand);
        if (stack.getItem() == Items.FLINT_AND_STEEL) {
            ignite(world, pos);
            return ActionResultType.SUCCESS;
        }
        return ActionResultType.PASS;
    }

    // Рядом что-то изменилось: если на блок пришёл сигнал редстоуна - поджигаем
    @Override
    public void neighborChanged(BlockState state, World world, BlockPos pos,
                                Block block, BlockPos fromPos, boolean isMoving) {
        if (world.isBlockPowered(pos)) {
            ignite(world, pos);
        }
    }

    // Поджиг: звук шипения и взрыв через 60 тиков (3 секунды)
    private void ignite(World world, BlockPos pos) {
        if (!world.isRemote) { // только на сервере
            world.playSound(null, pos, SoundEvents.ENTITY_TNT_PRIMED, SoundCategory.BLOCKS, 1.0F, 1.0F);
            world.getPendingBlockTicks().scheduleTick(pos, this, 60);
        }
    }

    // Вызывается, когда прошли 3 секунды: убираем блок и взрываем
    @Override
    public void tick(BlockState state, ServerWorld world, BlockPos pos, Random rand) {
        world.removeBlock(pos, false);
        world.createExplosion(null,
                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                power, fire, Explosion.Mode.BREAK);
    }
}
