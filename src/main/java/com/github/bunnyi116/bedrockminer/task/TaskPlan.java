package com.github.bunnyi116.bedrockminer.task;

import com.github.bunnyi116.bedrockminer.BedrockMiner;
import com.github.bunnyi116.bedrockminer.util.BlockUtils;
import com.github.bunnyi116.bedrockminer.util.PlayerUtils;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;


public class TaskPlan {
    public final Direction direction;
    public final TaskPlanItem piston;
    public final TaskPlanItem redstoneTorch;
    public final TaskPlanItem slimeBlock;
    public int level;

    public TaskPlan(Direction direction, TaskPlanItem piston, TaskPlanItem redstoneTorch, TaskPlanItem slimeBlock) {
        this.direction = direction;
        this.piston = piston;
        this.redstoneTorch = redstoneTorch;
        this.slimeBlock = slimeBlock;
        switch (direction) {
            case UP:
                this.level = 1;
                break;
            case DOWN:
                this.level = 2;
                break;
            case NORTH:
            case SOUTH:
            case WEST:
            case EAST:
                this.level = 4;
                break;
            default:
                throw new IllegalArgumentException();
        }
    }

    public boolean isWorldValid() {
        Level level = BedrockMiner.level;
        return level.isInWorldBounds(piston.pos)
                && level.isInWorldBounds(piston.pos.relative(piston.facing))
                && level.isInWorldBounds(redstoneTorch.pos)
                && level.isInWorldBounds(slimeBlock.pos);
    }

    public boolean canInteractWithBlockAt() {
        final var b1 = PlayerUtils.isWithinBlockInteractionRange(piston.pos, 0F);
        final var b2 = PlayerUtils.isWithinBlockInteractionRange(redstoneTorch.pos, 0F);
        if (b1 && b2) {
            final var b3 = PlayerUtils.isWithinBlockInteractionRange(slimeBlock.pos, 0F);
            if (b3 && BlockUtils.isReplaceable(BedrockMiner.level.getBlockState(slimeBlock.pos))) {
                return true;
            }
            return  Block.canSupportCenter(BedrockMiner.level, slimeBlock.pos, slimeBlock.facing);
        }
        return false;
    }
}