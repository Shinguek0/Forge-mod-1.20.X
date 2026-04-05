package net.bino.binotutorialmod.item;

import net.bino.binotutorialmod.BinoTutorialMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, BinoTutorialMod.MOD_ID);

    public static final RegistryObject<Item> SILVER_INGOT =
            ITEMS.register("silver_ingot", () -> new Item(new Item.Properties()));

    //This is called in the mod class to register the item list
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
