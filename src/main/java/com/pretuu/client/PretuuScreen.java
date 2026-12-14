
package com.pretuu.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class PretuuScreen extends Screen {

    private String selectedTab = "Combat";

    private final String[] tabs = {
        "Combat", "Anchor", "Crystal", "Mace",
        "Spear", "Visual", "Player", "Movement",
        "World", "Inventory", "Settings"
    };

    public PretuuScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
    }

    @Override
    public void render(DrawContext context, int mouseX,
                       int mouseY, float delta) {

        renderBackground(context, mouseX, mouseY, delta);

        int x = (width - 420) / 2;
        int y = (height - 250) / 2;

        context.fill(x, y, x + 420, y + 250, 0xFF101318);
        context.fill(x, y, x + 420, y + 3, 0xFF00D9FF);

        context.drawText(textRenderer,
            "PRETUU CLIENT", x + 15, y + 13, 0xFF00D9FF, false);

        context.drawText(textRenderer,
            "1.21.11 | FABRIC", x + 300, y + 13,
            0xFF888888, false);

        context.fill(x + 10, y + 35, x + 110, y + 240,
            0xFF191E25);

        for (int i = 0; i < tabs.length; i++) {
            int ty = y + 43 + i * 17;
            int color = tabs[i].equals(selectedTab)
                ? 0xFF00D9FF : 0xFFBBBBBB;

            if (tabs[i].equals(selectedTab)) {
                context.fill(x + 10, ty - 3, x + 110,
                    ty + 12, 0xFF26343C);
            }

            context.drawText(textRenderer, tabs[i],
                x + 20, ty, color, false);
        }

        context.drawText(textRenderer,
            selectedTab, x + 125, y + 45,
            0xFF00D9FF, false);

        context.drawText(textRenderer,
            "PRETUU is ready.", x + 125, y + 70,
            0xFFFFFFFF, false);

        context.drawText(textRenderer,
            "UI Prototype - Modules coming next",
            x + 125, y + 90, 0xFF888888, false);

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

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
