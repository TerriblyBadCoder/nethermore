package net.atired.nethermore.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ScaffoldingBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CableBlock extends Block {
    protected static final VoxelShape Y_AXIS_AABB = Block.box(6, 0.0, 6, 10, 16.0, 10);
    public CableBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Y_AXIS_AABB;
    }

    protected VoxelShape getShape(BlockState state, BlockGetter p_154347_, BlockPos p_154348_, CollisionContext p_154349_) {
        return Y_AXIS_AABB;
    }

}
