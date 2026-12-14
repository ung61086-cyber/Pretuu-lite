
package com.pretuu.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public final class PretuuHud {

    private PretuuHud() {}

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.player;

        if (player == null || client.world == null) return;

        int x = 8;
        int y = 8;
        int color = 0xFFFFFFFF;

        if (ModuleState.isEnabled("FPS") ||
                ModuleState.isEnabled("FPS HUD")) {
            draw(context, "FPS: " + client.getCurrentFps(), x, y, color);
            y += 12;
        }

        if (ModuleState.isEnabled("Coordinates") ||
                ModuleState.isEnabled("Coordinates HUD")) {
            draw(context, String.format("XYZ: %.1f / %.1f / %.1f",
                    player.getX(), player.getY(), player.getZ()), x, y, color);
            y += 12;
        }

        if (ModuleState.isEnabled("Speed") ||
                ModuleState.isEnabled("Speed HUD")) {
            double speed = player.getVelocity().horizontalLength() * 20.0;
            draw(context, String.format("Speed: %.2f blocks/s",
                    speed), x, y, color);
            y += 12;
        }

        if (ModuleState.isEnabled("Armor HUD")) {
            int pieces = 0;

            if (!player.getEquippedStack(EquipmentSlot.HEAD).isEmpty()) pieces++;
            if (!player.getEquippedStack(EquipmentSlot.CHEST).isEmpty()) pieces++;
            if (!player.getEquippedStack(EquipmentSlot.LEGS).isEmpty()) pieces++;
            if (!player.getEquippedStack(EquipmentSlot.FEET).isEmpty()) pieces++;

            draw(context, "Armor: " + pieces + "/4", x, y, color);
            y += 12;
        }

        if (ModuleState.isEnabled("Durability HUD")) {
            ItemStack stack = player.getMainHandStack();

            if (!stack.isEmpty() && stack.isDamageable()) {
                int remaining = stack.getMaxDamage() - stack.getDamage();
                draw(context, "Durability: " + remaining, x, y, color);
                y += 12;
            }
        }

        if (ModuleState.isEnabled("Keystrokes")) {
            draw(context, "W: " + key(client.options.forwardKey)
                    + "  A: " + key(client.options.leftKey)
                    + "  S: " + key(client.options.backKey)
                    + "  D: " + key(client.options.rightKey),
                    x, y, color);
        }
    }

    private static String key(net.minecraft.client.option.KeyBinding binding) {
        return binding.isPressed() ? "[ON]" : "[  ]";
    }

    private static void draw(DrawContext context, String text,
                             int x, int y, int color) {
        context.drawText(
                MinecraftClient.getInstance().textRenderer,
                text, x, y, color, true
        );
    }
}
