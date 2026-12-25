package gmail.Lance5057.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import io.netty.buffer.ByteBuf;

public class Message_CrestMount implements IMessage {

    public boolean[] flip = new boolean[4];

    public Message_CrestMount() {}

    public Message_CrestMount(boolean[] flip) {
        this.flip = flip;
        // System.arraycopy(flip, 0, this.flip, 0, flip.length);

    }

    @Override
    public void fromBytes(ByteBuf buf) {
        for (int i = 0; i < flip.length; i++) {
            this.flip[i] = buf.readBoolean();
        }
    }

    @Override
    public void toBytes(ByteBuf buf) {
        for (int i = 0; i < flip.length; i++) {
            buf.writeBoolean(flip[i]);
        }
    }
}
