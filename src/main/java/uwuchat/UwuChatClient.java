package uwuchat;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

public class UwuChatClient implements ClientModInitializer {
    public static boolean enabled = true;

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("uwu")
                .executes(context -> {
                    enabled = !enabled;
                    String state = enabled ? "§dON uwu" : "§7OFF";
                    context.getSource().sendFeedback(Component.literal("§f[UwU Chat] " + state));
                    return 1;
                })
            );
        });
    }
}
