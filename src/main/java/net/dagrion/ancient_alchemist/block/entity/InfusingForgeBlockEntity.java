package net.dagrion.ancient_alchemist.block.entity;

import net.dagrion.ancient_alchemist.item.ModItems;
import net.dagrion.ancient_alchemist.recipe.custom.InfusionForgeRecipe;
import net.dagrion.ancient_alchemist.recipe.custom.InfusionForgeRecipeInput;
import net.dagrion.ancient_alchemist.recipe.ModRecipes;
import net.dagrion.ancient_alchemist.screen.custom.InfusionForgeMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class InfusingForgeBlockEntity extends BlockEntity implements MenuProvider {
    public final ItemStackHandler itemHandler = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (!level.isClientSide()) {
                level.sendBlockUpdated(
                        getBlockPos(),
                        getBlockState(),
                        getBlockState(),
                        3
                );
            }
        }
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return switch (slot) {
                case INPUT_VIAL -> true;
                // stack.getItem() instanceof VialItem (to lock the input to certain items)
                case INPUT_SLOT -> true;
                case OUTPUT_SLOT -> true;
                default -> false;
            };
        }
    };

    private static final int INPUT_VIAL = 0;
    private static final int INPUT_SLOT = 1;
    public static final int OUTPUT_SLOT = 2;

    protected final ContainerData data;
    private static final int DEFAULT_CRAFTING_TIME = 100;
    private int progress = 0;
    private int maxProgress = DEFAULT_CRAFTING_TIME;

    public InfusingForgeBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.INFUSING_FORGE_BE.get(), pos, blockState);
        data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch (i) {
                    case 0 -> InfusingForgeBlockEntity.this.progress;
                    case 1 -> InfusingForgeBlockEntity.this.maxProgress;
                    default -> 0;
                };
            }
            @Override
            public void set(int i, int value) {
                switch (i) {
                    case 0 -> InfusingForgeBlockEntity.this.progress = value;
                    case 1 -> InfusingForgeBlockEntity.this.maxProgress = value;
                }

            }
            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.ancient_alchemist.infusing_forge");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new InfusionForgeMenu(i, inventory, this, this.data);
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    protected void saveAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {
        pTag.put("inventory", itemHandler.serializeNBT(pRegistries));
        pTag.putInt("infusing_forge.progress", progress);
        pTag.putInt("infusing_forge.max_progress", maxProgress);
        super.saveAdditional(pTag, pRegistries);
    }

    @Override
    protected void loadAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {
        super.loadAdditional(pTag, pRegistries);
        itemHandler.deserializeNBT(pRegistries, pTag.getCompound("inventory"));
        progress = pTag.getInt("infusing_forge.progress");
        maxProgress = pTag.getInt("infusing_forge.max_progress");
    }



    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        if (hasRecipe()) {
            Optional<RecipeHolder<InfusionForgeRecipe>> recipe = getCurrentRecipe();
            if (recipe.isPresent()) {
                maxProgress = recipe.get().value().craftingTime();
                increaseCraftingProgress();
                setChanged(level, blockPos, blockState);
                if (hasCraftingFinished()) {
                    craftItem();
                    resetProgress();
                }
            }
        } else {
            resetProgress();
        }
    }

    private void craftItem() {
        Optional<RecipeHolder<InfusionForgeRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) {
            return;
        }
        ItemStack output = recipe.get().value().output().copy();
        // Sécurité : ne craft pas si la sortie est pleine
        if (!canInsertItemIntoOutputSlot(output)
                || !canInsertAmountIntoOutputSlot(output.getCount())) {
            return;
        }
        itemHandler.extractItem(INPUT_VIAL, 1, false);
        itemHandler.extractItem(INPUT_SLOT, 1, false);
        itemHandler.insertItem(
                OUTPUT_SLOT,
                output,
                false
        );
        itemHandler.insertItem(
                INPUT_VIAL,
                new ItemStack(ModItems.EMPTY_VIAL.get()),
                false
        );
    }

    private void resetProgress() {
        progress = 0;
        maxProgress = DEFAULT_CRAFTING_TIME;
    }

    private boolean hasCraftingFinished() {
        return this.progress >= this.maxProgress;
    }

    private void increaseCraftingProgress() {
        progress++;
    }

    private boolean hasRecipe() {
        Optional<RecipeHolder<InfusionForgeRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) {
            return false;
        }
        ItemStack output = recipe.get().value().output();
        return canInsertAmountIntoOutputSlot(output.getCount())
                && canInsertItemIntoOutputSlot(output);
    }
    private Optional<RecipeHolder<InfusionForgeRecipe>> getCurrentRecipe() {
        return this.level.getRecipeManager().getRecipeFor(
                ModRecipes.INFUSION_FORGE_TYPE.get(),
                new InfusionForgeRecipeInput(
                        itemHandler.getStackInSlot(INPUT_VIAL),
                        itemHandler.getStackInSlot(INPUT_SLOT)
                ),
                level
        );
    }

    private boolean canInsertItemIntoOutputSlot(ItemStack output) {
        ItemStack currentOutput = itemHandler.getStackInSlot(OUTPUT_SLOT);
        return currentOutput.isEmpty()
                || currentOutput.is(output.getItem());
    }

    private boolean canInsertAmountIntoOutputSlot(int count) {
        ItemStack currentOutput = itemHandler.getStackInSlot(OUTPUT_SLOT);
        int maxCount = currentOutput.isEmpty()
                ? 64
                : currentOutput.getMaxStackSize();
        int currentCount = currentOutput.getCount();
        return maxCount >= currentCount + count;
    }



    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
        return saveWithoutMetadata(pRegistries);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

}
