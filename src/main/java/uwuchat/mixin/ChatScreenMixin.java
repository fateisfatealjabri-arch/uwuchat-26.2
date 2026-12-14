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

    @ModifyVariable(method = "sendCommand", at = @At("HEAD"), argsOnly = true)
    private String modifyOutgoingCommand(String command) {
        if (!UwuChatClient.enabled || command == null || command.isEmpty()) {
            return command;
        }

        // Handle /msg, /tell, and /w: keep the command and target player name untouched, uwuify only the message
        String[] parts = command.split(" ", 3);
        if (parts.length == 3) {
            String cmd = parts[0].toLowerCase();
            if (cmd.equals("msg") || cmd.equals("tell") || cmd.equals("w")) {
                return parts[0] + " " + parts[1] + " " + UwuConverter.uwuify(parts[2]);
            }
        }

        // Handle /r (reply): keep "r" untouched, uwuify the reply message
        String[] replyParts = command.split(" ", 2);
        if (replyParts.length == 2 && replyParts[0].equalsIgnoreCase("r")) {
            return replyParts[0] + " " + UwuConverter.uwuify(replyParts[1]);
        }

        return command;
    }
}
