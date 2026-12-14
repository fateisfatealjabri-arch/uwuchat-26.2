package uwuchat.mixin;

import uwuchat.UwuChatClient;
import uwuchat.UwuConverter;
import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ClientPacketListener.class)
public class ChatScreenMixin {
    @ModifyVariable(method = "sendChat", at = @At("HEAD"), argsOnly = true)
    private String modifyOutgoingChat(String message) {
        if (UwuChatClient.enabled && !message.startsWith("/")) {
            return UwuConverter.uwuify(message);
        }
        return message;
    }
}
