package gmail.Lance5057.proxy;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.Optional;
import tconstruct.client.FlexibleToolRenderer;
import xonin.backhand.Backhand;
import xonin.backhand.api.core.BackhandUtils;
import xonin.backhand.compat.IOffhandRenderOptOut;

@Optional.Interface(iface = "xonin.backhand.compat.IOffhandRenderOptOut", modid = Backhand.MODID)
public class ShieldToolRenderer extends FlexibleToolRenderer implements IOffhandRenderOptOut {

    private static final boolean BACKHAND_LOADED = Loader.isModLoaded(Backhand.MODID);

    @Override
    public void renderItem(ItemRenderType type, ItemStack item, Object... data) {
        if (type == ItemRenderType.EQUIPPED_FIRST_PERSON && BACKHAND_LOADED && isOffhand()) {
            return;
        }
        super.renderItem(type, item, data);
    }

    @Optional.Method(modid = Backhand.MODID)
    private static boolean isOffhand() {
        return BackhandUtils.isUsingOffhand(Minecraft.getMinecraft().thePlayer);
    }
}
