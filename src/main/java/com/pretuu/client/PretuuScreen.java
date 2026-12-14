
package com.pretuu.client;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.*;

public class PretuuScreen extends Screen {

    private static final int BG = 0xF00A0D12;
    private static final int PANEL = 0xFF111820;
    private static final int PANEL2 = 0xFF17232D;
    private static final int CYAN = 0xFF00D9FF;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int GRAY = 0xFF8999A8;
    private static final int GREEN = 0xFF36E6A0;
    private static final int RED = 0xFFFF5964;

    private final Map<String, List<String>> modules =
            new LinkedHashMap<>();

    private String selected = "Combat";
    private String bottomTab = "Settings";

    private TextFieldWidget search;

    private int scroll = 0;
    private final int rowHeight = 25;

    private int listTop = 108;
    private int listBottom;
    private int listLeft = 158;
    private int listRight;

    public PretuuScreen(Text title) {
        super(title);
        loadModules();
    }

    private void add(String category, String... names) {
        modules.put(category, Arrays.asList(names));

        for (String name : names) {
            ModuleState.setEnabled(name, false);
        }
    }

    private void loadModules() {
        add("Combat",
                "Aim Assist", "Anchor Exploder", "Anchor Macro",
                "Anchor Pearl Catch", "Anchor Placer", "Anti Action",
                "Auto Drain", "Auto Elytra", "Auto Hit Crystal",
                "Auto Obby Crystal", "Auto Safe Cart", "Auto Shield",
                "Auto Shield Breaker", "Auto Totem", "Auto Trap",
                "Backtrack", "Block Helper", "Bow Spam", "Cart Aura",
                "Cart Pearl Catch", "Cobweb Placer", "Double Anchor",
                "Ghost Place", "Hit Fix", "Hit Flick", "Hit Web",
                "Hitboxes", "Instant Crossbow", "Instant Shield",
                "Keep Sprint", "Key Lava", "Kill Aura", "No Miss Delay",
                "Pearl Follow", "Piercing", "Predict Double Hand",
                "Safe Anchor", "Silent Aim", "Swap Hit", "Totem Hit",
                "Triggerbot", "Xbow Cart"
        );

        add("Anchor",
                "Anchor HUD", "Anchor Timer", "Anchor Status",
                "Anchor Safe", "Anchor Delay", "Anchor Placer Reminder",
                "Anchor Exploder Reminder", "Anchor Pearl Catch Practice",
                "Double Anchor Reminder"
        );

        add("Crystal",
                "Crystal HUD", "Crystal Range Display",
                "Crystal Delay", "Auto Hit Crystal Practice",
                "Auto Obby Crystal Practice",
                "Crystal Placement Reminder",
                "Crystal Counter", "Crystal Cooldown"
        );

        add("Mace",
                "Auto Mace", "Auto Pearl Catch", "Auto Re Mace",
                "Breach Swap", "Diagonal Pearl Catch",
                "Elytra Wind Charge", "Fast Pearl Catch",
                "Key Wind Charge", "Mace Pot", "Mace Prediction",
                "Pearl Wind Charge", "Shield Drain",
                "Short Wind Charge", "Wind Charge Aura"
        );

        add("Misc",
                "Air Stuck", "Anti Ghost Block", "AntiTrap",
                "Attribute Mine", "Auto Clicker", "Auto Combat Refill",
                "Auto Deafen", "Auto Eat", "Auto Loot", "Auto Pickaxe",
                "Auto Pot", "Auto Reconnect", "Auto Tool",
                "Block Bruteforcer", "Block Notifier", "Cart Refill",
                "Cart Stealer", "Chat", "Chest Stealer", "Criticals",
                "Enemy Faker", "Fast EXP", "Fast Place", "Friends",
                "Hotbar Memory", "Key Pearl", "Multi Use",
                "No Break Delay", "Optimizer", "Performance",
                "Potion Refill", "Reach", "Right Clicker",
                "Screenshot", "Self Destruct", "Sound Controller",
                "Stream Proof", "Teams"
        );

        add("Movement",
                "Auto Jump Reset", "Auto MLG", "Auto Short Pearl",
                "Combo Tap", "Fake Lag", "Fast Bridge", "Freecam",
                "GUI Walk", "No Jump Delay", "Null Movement",
                "Parkour", "Scaffold", "Short Pearl", "Speed Telly",
                "Sprint", "Velocity"
        );

        add("Spear",
                "Extended Reach", "Instant Lunge",
                "Spear Damage Indicator", "Spear Mace Double Tap"
        );

        add("Visual",
                "1.8 Animations", "3D Skin Layers", "Ambience",
                "Anti Resource Pack", "Aspect Ratio", "Block ESP",
                "Block Overlay", "Cape Library", "Cobweb Tweaks",
                "Crosshair", "Crosshair Addons", "Custom End Crystals",
                "Custom FOV", "Damage Tint", "Death Animation",
                "Enchant Glint", "Entity Hitboxes", "ESP",
                "Free Look", "Hide Armor", "Hide Inventory Model",
                "Item Physics", "Item Tags", "Logout Spot",
                "Low Health Warning", "Motion Blur", "Motion Pearl",
                "Name Tags", "No Bounce", "Nostalgia", "Ore Simulation",
                "Particles", "Pop Chams", "Render Optimizer", "Renders",
                "Shield Renderer", "Sky Shaders", "Storage ESP",
                "TierTagger", "Totem Animation", "Tracers",
                "Trajectories", "Transparent Players", "Two DESP",
                "View Clip", "View Model", "Waypoints", "XRay"
        );

        add("HUD",
                "Armor HUD", "Coordinates HUD", "CPS Counter",
                "FPS HUD", "Keystrokes", "Ping HUD", "Potion HUD",
                "Target HUD", "Totem Counter", "Durability HUD",
                "Combat HUD", "Crystal HUD", "Anchor HUD",
                "Mace HUD", "Spear HUD", "Inventory HUD",
                "Direction HUD", "Speed HUD", "Time HUD",
                "Weather HUD", "Biome HUD", "Reach Display",
                "Attack Cooldown", "Crosshair HUD", "Status HUD",
                "Effect HUD", "Module List", "Memory HUD",
                "Clock HUD", "Session HUD", "Entity Counter",
                "Item Counter", "Welcome HUD", "Custom HUD"
        );
    }

    @Override
    protected void init() {
        listRight = width - 10;
        listBottom = height - 53;

        search = new TextFieldWidget(
                textRenderer,
                165, 42,
                Math.max(100, width - 190), 20,
                Text.literal("Search")
        );

        search.setPlaceholder(Text.literal("Search modules..."));
        addDrawableChild(search);
    }

    private List<String> getFilteredModules() {
        List<String> result = new ArrayList<>();

        String query = search == null
                ? ""
                : search.getText().toLowerCase(Locale.ROOT);

        List<String> source = modules.get(selected);

        if (source == null) {
            return result;
        }

        for (String name : source) {
            if (name.toLowerCase(Locale.ROOT).contains(query)) {
                result.add(name);
            }
        }

        return result;
    }

    private int getMaxScroll() {
        int visibleHeight = Math.max(0, listBottom - listTop);
        int contentHeight = getFilteredModules().size() * rowHeight;

        return Math.max(0, contentHeight - visibleHeight);
    }

    private void drawToggle(
            DrawContext ctx,
            int x,
            int y,
            boolean enabled
    ) {
        ctx.fill(
                x, y,
                x + 34, y + 12,
                enabled ? GREEN : 0xFF3A4652
        );

        int knobX = enabled ? x + 19 : x + 2;

        ctx.fill(
                knobX, y + 2,
                knobX + 12, y + 10,
                WHITE
        );
    }

    @Override
    public void render(
            DrawContext ctx,
            int mouseX,
            int mouseY,
            float delta
    ) {
        ctx.fill(0, 0, width, height, BG);

        // Header
        ctx.fill(0, 0, width, 32, PANEL);

        ctx.drawTextWithShadow(
                textRenderer,
                Text.literal("PRETUU"),
                14, 11, CYAN
        );

        ctx.drawTextWithShadow(
                textRenderer,
                Text.literal("CLIENT 1.21.11"),
                85, 11, GRAY
        );

        // Category panel
        ctx.fill(8, 38, 148, height - 42, PANEL);

        ctx.drawTextWithShadow(
                textRenderer,
                Text.literal("CATEGORIES"),
                18, 48, CYAN
        );

        int cy = 70;

        for (String category : modules.keySet()) {
            boolean active = selected.equals(category);

            if (active) {
                ctx.fill(13, cy - 4, 143, cy + 17, PANEL2);
                ctx.fill(13, cy - 4, 16, cy + 17, CYAN);
            }

            ctx.drawTextWithShadow(
                    textRenderer,
                    Text.literal(category),
                    23, cy + 2,
                    active ? CYAN : WHITE
            );

            ctx.drawTextWithShadow(
                    textRenderer,
                    Text.literal(
                            String.valueOf(modules.get(category).size())
                    ),
                    119, cy + 2, GRAY
            );

            cy += 25;
        }

        // Main panel
        listRight = width - 10;
        listBottom = height - 53;

        ctx.fill(
                listLeft, 38,
                listRight, height - 42,
                PANEL
        );

        ctx.drawTextWithShadow(
                textRenderer,
                Text.literal(selected.toUpperCase(Locale.ROOT)),
                165, 69, CYAN
        );

        ctx.drawTextWithShadow(
                textRenderer,
                Text.literal("MODULES"),
                165, 84, GRAY
        );

        List<String> list = getFilteredModules();

        scroll = Math.max(0, Math.min(scroll, getMaxScroll()));

        // Module list
        ctx.enableScissor(
                listLeft + 4,
                listTop,
                listRight - 4,
                listBottom
        );

        for (int i = 0; i < list.size(); i++) {
            String name = list.get(i);

            int y = listTop + i * rowHeight - scroll;

            if (y + 21 < listTop || y > listBottom) {
                continue;
            }

            boolean on = ModuleState.isEnabled(name);

            boolean hovered =
                    mouseX >= listLeft + 7 &&
                    mouseX <= listRight - 7 &&
                    mouseY >= y &&
                    mouseY <= y + 21;

            ctx.fill(
                    listLeft + 7,
                    y,
                    listRight - 7,
                    y + 21,
                    hovered ? PANEL2 : 0xFF131B23
            );

            ctx.drawTextWithShadow(
                    textRenderer,
                    Text.literal(name),
                    listLeft + 14,
                    y + 7,
                    WHITE
            );

            drawToggle(
                    ctx,
                    listRight - 49,
                    y + 5,
                    on
            );
        }

        ctx.disableScissor();

        // Bottom navigation
        ctx.fill(
                8, height - 35,
                width - 8, height - 8,
                PANEL
        );

        String[] tabs = {
                "Settings", "Themes", "Configs", "HUD Editor"
        };

        int tx = 18;

        for (String tab : tabs) {
            int color = bottomTab.equals(tab) ? CYAN : GRAY;

            ctx.drawTextWithShadow(
                    textRenderer,
                    Text.literal(tab),
                    tx, height - 25,
                    color
            );

            tx += tab.length() * 7 + 25;
        }

        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();

        if (super.mouseClicked(click, doubled)) {
            return true;
        }

        if (click.button() != 0) {
            return false;
        }

        // Category selection
        int cy = 70;

        for (String category : modules.keySet()) {
            if (mouseX >= 13 && mouseX <= 143 &&
                    mouseY >= cy - 4 && mouseY <= cy + 17) {

                selected = category;
                scroll = 0;

                if (search != null) {
                    search.setText("");
                }

                return true;
            }

            cy += 25;
        }

        // Module toggle
        if (mouseX >= listLeft &&
                mouseX <= listRight &&
                mouseY >= listTop &&
                mouseY <= listBottom) {

            List<String> list = getFilteredModules();

            for (int i = 0; i < list.size(); i++) {
                int y = listTop + i * rowHeight - scroll;

                if (mouseY >= y && mouseY <= y + 21) {
                    String name = list.get(i);
                    ModuleState.toggle(name);
                    return true;
                }
            }
        }

        // Bottom tabs
        String[] tabs = {
                "Settings", "Themes", "Configs", "HUD Editor"
        };

        int tx = 18;

        for (String tab : tabs) {
            int tw = tab.length() * 7 + 25;

            if (mouseY >= height - 35 &&
                    mouseX >= tx - 3 &&
                    mouseX <= tx + tw) {

                bottomTab = tab;
                return true;
            }

            tx += tw;
        }

        return false;
    }

    @Override
    public boolean mouseScrolled(
            double mouseX,
            double mouseY,
            double horizontalAmount,
            double verticalAmount
    ) {
        if (mouseX >= listLeft &&
                mouseX <= listRight &&
                mouseY >= listTop &&
                mouseY <= listBottom) {

            scroll -= (int) (verticalAmount * rowHeight * 3);
            scroll = Math.max(0, Math.min(scroll, getMaxScroll()));
            return true;
        }

        return super.mouseScrolled(
                mouseX,
                mouseY,
                horizontalAmount,
                verticalAmount
        );
    }
}
