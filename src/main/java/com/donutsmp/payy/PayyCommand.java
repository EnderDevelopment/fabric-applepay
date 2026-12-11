package com.donutsmp.payy;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.Locale;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public final class PayyCommand {
    private static final double TAX_RATE = 0.02;
    private static final double MAX_AMOUNT = 1_000_000_000.0;

    private PayyCommand() {
    }

    public static void init() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(literal("payy")
                        .then(argument("player", StringArgumentType.string())
                                .then(argument("amount", StringArgumentType.string())
                                        .executes(context -> execute(
                                                context.getSource(),
                                                StringArgumentType.getString(context, "player"),
                                                StringArgumentType.getString(context, "amount")))))));
    }

    private static int execute(FabricClientCommandSource source, String player, String amountText) {
        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (NumberFormatException e) {
            source.sendError(Component.literal("Invalid amount: " + amountText));
            return 0;
        }
        if (amount <= 0) {
            source.sendError(Component.literal("Amount must be greater than 0."));
            return 0;
        }
        if (amount > MAX_AMOUNT) {
            source.sendError(Component.literal("Amount cannot exceed " + formatMoney(MAX_AMOUNT) + "."));
            return 0;
        }
        double tax = amount * TAX_RATE;
        double net = amount - tax;

        Minecraft client = Minecraft.getInstance();
        String senderName = client.getUser().getName();

        // Styled like a vanilla /give broadcast: [<sender> -> <target>] $amount [Tax 2%: $tax | Net: $net]
        MutableComponent line = Component.literal("")
                .append(Component.literal("[").withStyle(s -> s.withColor(0xAAAAAA)))
                .append(Component.literal(senderName).withStyle(s -> s.withColor(0x55FF55)))
                .append(Component.literal(" -> ").withStyle(s -> s.withColor(0xAAAAAA)))
                .append(Component.literal(player).withStyle(s -> s.withColor(0xFFAA00)))
                .append(Component.literal("] ").withStyle(s -> s.withColor(0xAAAAAA)))
                .append(Component.literal(formatMoney(amount)).withStyle(s -> s.withColor(0xFFFF55).withBold(true)))
                .append(Component.literal(" [Tax 2%: " + formatMoney(tax) + " | Net: " + formatMoney(net) + "]")
                        .withStyle(s -> s.withColor(0xAAAAAA)));

        source.sendFeedback(line);
        return Command.SINGLE_SUCCESS;
    }

    private static String formatMoney(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.format(Locale.US, "$%,.0f", value);
        }
        return String.format(Locale.US, "$%,.2f", value);
    }
}
