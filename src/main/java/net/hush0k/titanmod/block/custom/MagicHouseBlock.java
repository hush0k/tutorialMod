package net.hush0k.titanmod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.ArrayList;
import java.util.List;

public class MagicHouseBlock extends Block {

    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    private final List<BlockPos> houseBlocks = new ArrayList<>();
    private BlockPos structureMin = null;
    private BlockPos structureMax = null;

    public MagicHouseBlock(Properties properties) {
        super(properties);
    }


    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(POWERED);
    }

    @Override
    protected void neighborChanged(BlockState pState, Level pLevel, BlockPos pPos, Block pNeighborBlock, BlockPos pNeighborPos, boolean pMovedByPiston) {

        if (!pLevel.isClientSide()) {
            boolean isPowered = pLevel.hasNeighborSignal(pPos);
            boolean wasPowered = pState.getValue(POWERED);

            if (isPowered && !wasPowered) {
                buildStructure(pLevel, pPos);
            } else if (!isPowered && wasPowered) {
                destroyStructure(pLevel);

                pLevel.setBlock(pPos, pState.setValue(POWERED, false), 2);

                pLevel.playSound(null, pPos, SoundEvents.BEACON_DEACTIVATE, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
        }

        super.neighborChanged(pState, pLevel, pPos, pNeighborBlock, pNeighborPos, pMovedByPiston);
    }

    @Override
    protected void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pMovedByPiston) {
        if(!pLevel.isClientSide() && pState.getValue(POWERED)) {
            destroyStructure(pLevel);
        }

        super.onRemove(pState, pLevel, pPos, pNewState, pMovedByPiston);
    }

    private void buildStructure(Level pLevel, BlockPos center) {
        if (!(pLevel instanceof ServerLevel serverLevel)) return;

        houseBlocks.clear();

        StructureTemplateManager templateManager = serverLevel.getStructureManager();

        ResourceLocation structureLocation = ResourceLocation.withDefaultNamespace("village/plains/houses/plains_medium_house_1");

        try {
            var templateOptional = templateManager.get(structureLocation);

            if (templateOptional.isEmpty()) {
                System.out.println("Can't find structure");
            }

            StructureTemplate template = templateOptional.get();

            StructurePlaceSettings settings = new StructurePlaceSettings()
                    .setIgnoreEntities(false);

            BlockPos buildPos = center.offset(5, 0, 5);

            template.placeInWorld(serverLevel, buildPos, buildPos, settings, serverLevel.random, 2);

            structureMin = buildPos;
            structureMax = buildPos.offset(template.getSize());

            System.out.println("SturtureMin " + structureMin);
            System.out.println("SturtureMax " + structureMax);

            spawnEffect(serverLevel, buildPos, template.getSize());



        } catch (Exception e){
            System.out.println("Can't find structure");
            e.printStackTrace();
        }
    }

    private void destroyStructure(Level pLevel) {
        if (structureMin == null || structureMax == null) return;

        for (int x = structureMin.getX(); x <= structureMax.getX(); x++) {
            for (int y = structureMin.getY(); y <= structureMax.getY(); y++) {
                for (int z = structureMin.getZ(); z <= structureMax.getZ(); z++) {
                    BlockPos pos = new BlockPos(x, y, z);

                    if(!pLevel.getBlockState(pos).isAir() && !pLevel.getBlockState(pos).is(this)) {
                        pLevel.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);

                        if(pLevel instanceof ServerLevel serverLevel && Math.random() < 0.05) {
                            serverLevel.sendParticles(
                                    ParticleTypes.POOF,
                                    pos.getX(),
                                    pos.getY(),
                                    pos.getZ(),
                                    2,
                                    0.3, 0.3, 0.3,
                                    0.2
                            );
                        }
                    }
                }
            }
        }


    }

    private void spawnEffect(ServerLevel pLevel, BlockPos start, net.minecraft.core.Vec3i size){
        for (int i = 0; i < 200; i++){
            double x = start.getX() + Math.random() * size.getX();
            double y = start.getY() + Math.random() * size.getY();
            double z = start.getZ() + Math.random() * size.getZ();

            pLevel.sendParticles(
                    ParticleTypes.END_ROD,
                    x, y, z,
                    1,
                    0, 0.2, 0,
                    1
            );
        }

        for (int i = 0; i < 50; i++){
            double x = start.getX() + Math.random() * size.getX();
            double y = start.getY() + Math.random() * size.getY();
            double z = start.getZ() + Math.random() * size.getZ();

            pLevel.sendParticles(
                    ParticleTypes.ENCHANT,
                    x, y, z,
                    1,
                    0.5, 0.2, 0.5,
                    0.2
            );
        }




    }
}
