
package com.pretuu.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.LinkedHashMap;
import java.util.Map;

public class PretuuScreen extends Screen {

    private String selectedTab = "Combat";

    private final String[] tabs = {
        "Combat", "Anchor", "Crystal", "Mace",
        "Spear", "Visual", "Player", "Movement",
        "World", "Inventory", "Settings"
    };

    private final Map<String, Boolean> modules =
        new LinkedHashMap<>();

    public PretuuScreen(Text title) {
        super(title);

        modules.put("Combat HUD", false);
        modules.put("CPS Counter", false);
        modules.put("Attack Cooldown", false);
        modules.put("Hitbox Display", false);
        modules.put("Aim Trainer", false);
        modules.put("Totem Counter", false);
        modules.put("Armor Durability", false);
    }

    @Override
    public void render(DrawContext context, int mouseX,
                       int mouseY, float delta) {

        renderBackground(context, mouseX, mouseY, delta);

        int x = (width - 420) / 2;
        int y = (height - 250) / 2;

        context.fill(x, y, x + 420, y + 250, 0xFF101318);
        context.fill(x, y, x + 420, y + 3, 0xFF00D9FF);

        context.drawText(textRenderer, "PRETUU CLIENT",
            x + 15, y + 13, 0xFF00D9FF, false);

        context.drawText(textRenderer, "1.21.11 | FABRIC",
            x + 300, y + 13, 0xFF888888, false);

        context.fill(x + 10, y + 35, x + 110, y + 240,
            0xFF191E25);

        for (int i = 0; i < tabs.length; i++) {
            int ty = y + 43 + i * 17;
            boolean active = tabs[i].equals(selectedTab);

            if (active) {
                context.fill(x + 10, ty - 3,
                    x + 110, ty + 12, 0xFF26343C);
            }

            context.drawText(textRenderer, tabs[i],
                x + 20, ty,
                active ? 0xFF00D9FF : 0xFFBBBBBB, false);
        }

        context.drawText(textRenderer, selectedTab,
            x + 125, y + 43, 0xFF00D9FF, false);

        if (selectedTab.equals("Combat")) {
            int i = 0;

            for (Map.Entry<String, Boolean> entry :
                    modules.entrySet()) {

                int ry = y + 65 + i * 23;
                boolean enabled = entry.getValue();

                context.fill(x + 125, ry,
                    x + 400, ry + 19, 0xFF1B2028);

                context.drawText(textRenderer, entry.getKey(),
                    x + 135, ry + 6, 0xFFFFFFFF, false);

                String status = enabled ? "ON" : "OFF";
                int color = enabled ? 0xFF00E5A0 : 0xFF888888;

                context.drawText(textRenderer, status,
                    x + 370, ry + 6, color, false);

                i++;
            }
        } else {
            context.drawText(textRenderer,
                "Modules coming soon...",
                x + 125, y + 75, 0xFF999999, false);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY,
                                int button) {

        int x = (width - 420) / 2;
        int y = (height - 250) / 2;

        for (int i = 0; i < tabs.length; i++) {
            int ty = y + 43 + i * 17;

            if (mouseX >= x + 10 && mouseX <= x + 110
                && mouseY >= ty - 3 && mouseY <= ty + 12) {
                selectedTab = tabs[i];
                return true;
            }
        }

        if (selectedTab.equals("Combat")
            && mouseX >= x + 125 && mouseX <= x + 400) {

            int i = 0;

            for (String name : modules.keySet()) {
                int ry = y + 65 + i * 23;

                if (mouseY >= ry && mouseY <= ry + 19) {
                    modules.put(name, !modules.get(name));
                    return true;
                }

                i++;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
