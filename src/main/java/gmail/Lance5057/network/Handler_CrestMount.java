package gmail.Lance5057.network;

import net.minecraft.inventory.Container;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import gmail.Lance5057.containers.Container_CrestMount;

public class Handler_CrestMount implements IMessageHandler<Message_CrestMount, IMessage> {

    @Override
    public IMessage onMessage(Message_CrestMount message, MessageContext ctx) {
        Container open = ctx.getServerHandler().playerEntity.openContainer;
        if (open instanceof Container_CrestMount) {
            ((Container_CrestMount) open).crestMount.flip = message.flip;
        }
        return null;
    }
}
