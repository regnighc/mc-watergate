package com.example.watergate.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class WatergateBlock extends Block {

    public WatergateBlock(Settings settings) {
        super(settings);
    }

    /**
     * Empty collision shape — entities (players, mobs) pass through freely.
     * Fluid flow is blocked separately: fluids check canReplace() on the block
     * state before flowing into a position. A plain Block returns false, so
     * water and lava stop at this block's face without any extra code.
     */
    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world,
                                        BlockPos pos, ShapeContext context) {
        return VoxelShapes.empty();
    }

    // Full-cube outline so the block is still selectable and shows a wireframe.
    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world,
                                      BlockPos pos, ShapeContext context) {
        return VoxelShapes.fullCube();
    }
}
