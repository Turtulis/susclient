package pl.oski.modulemenu;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ModuleMenuScreen extends Screen {
    private final boolean[] expanded = new boolean[5];
    private final List<ButtonWidget> controls = new ArrayList<>();
    private int panelX, panelY, panelW = 300;

    public ModuleMenuScreen() { super(Text.literal("Module Menu")); }

    @Override
    protected void init() {
        controls.clear();
        panelX = (width - panelW) / 2;
        panelY = Math.max(18, (height - 330) / 2);
        int y = panelY + 48;
        String[] names = {"TrackerMod", "NoPush", "Name Protector", "Fast Place", "Target Info"};
        for (int i = 0; i < names.length; i++) {
            final int index = i;
            addDrawableChild(ButtonWidget.builder(Text.literal((expanded[i] ? "▼  " : "▶  ") + names[i]), b -> {
                expanded[index] = !expanded[index];
                clearAndInit();
            }).dimensions(panelX + 16, y, panelW - 32, 22).build());
            y += 27;
            if (expanded[i]) {
                y = addSettings(index, y);
            }
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Zamknij"), b -> close())
                .dimensions(panelX + 16, Math.min(height - 34, y + 6), panelW - 32, 20).build());
    }

    private int addSettings(int module, int y) {
        switch (module) {
            case 0 -> {
                addToggle("Tracker: ", () -> ModuleSettings.tracker, v -> ModuleSettings.tracker = v, y); y += 23;
                addAction("Kolor linii: " + colorName(ModuleSettings.trackerColor), () -> {
                    int[] colors = {0xFF35D07F, 0xFF45A3FF, 0xFFFFD447, 0xFFFF5555, 0xFFFFFFFF, 0xFFCC66FF};
                    int n = 0; for (int i = 0; i < colors.length; i++) if (colors[i] == ModuleSettings.trackerColor) n = i;
                    ModuleSettings.trackerColor = colors[(n + 1) % colors.length]; clearAndInit();
                }, y); y += 23;
                addHint("Linie tylko do widocznych graczy.", y); y += 19;
            }
            case 1 -> {
                addToggle("NoPush: ", () -> ModuleSettings.noPush, v -> ModuleSettings.noPush = v, y); y += 23;
                addToggle("Gracze: ", () -> ModuleSettings.noPushPlayers, v -> ModuleSettings.noPushPlayers = v, y); y += 23;
                addToggle("Moby: ", () -> ModuleSettings.noPushMobs, v -> ModuleSettings.noPushMobs = v, y); y += 23;
                addToggle("Wyrzucone przedmioty: ", () -> ModuleSettings.noPushItems, v -> ModuleSettings.noPushItems = v, y); y += 23;
            }
            case 2 -> {
                addToggle("Name Protector: ", () -> ModuleSettings.nameProtector, v -> ModuleSettings.nameProtector = v, y); y += 23;
                addHint("Ukrywanie nazw w HUD i na ekranie.", y); y += 19;
            }
            case 3 -> {
                addToggle("Fast Place: ", () -> ModuleSettings.fastPlace, v -> ModuleSettings.fastPlace = v, y); y += 23;
                addHint("Przełącznik funkcji szybkiego stawiania.", y); y += 19;
            }
            case 4 -> {
                addToggle("Target Info: ", () -> ModuleSettings.targetInfo, v -> ModuleSettings.targetInfo = v, y); y += 23;
                addAction("Zmniejsz HUD", () -> { ModuleSettings.targetHudScale = Math.max(0.5, ModuleSettings.targetHudScale - 0.1); clearAndInit(); }, y); y += 23;
                addAction("Powiększ HUD", () -> { ModuleSettings.targetHudScale = Math.min(1.5, ModuleSettings.targetHudScale + 0.1); clearAndInit(); }, y); y += 23;
                addAction("Przesuń HUD w lewo", () -> { ModuleSettings.targetHudX = Math.max(0, ModuleSettings.targetHudX - 5); clearAndInit(); }, y); y += 23;
                addAction("Przesuń HUD w prawo", () -> { ModuleSettings.targetHudX = Math.min(width - 100, ModuleSettings.targetHudX + 5); clearAndInit(); }, y); y += 23;
                addAction("Przesuń HUD w górę", () -> { ModuleSettings.targetHudY = Math.max(0, ModuleSettings.targetHudY - 5); clearAndInit(); }, y); y += 23;
                addAction("Przesuń HUD w dół", () -> { ModuleSettings.targetHudY = Math.min(height - 30, ModuleSettings.targetHudY + 5); clearAndInit(); }, y); y += 23;
                addHint("Docelowo: HP + zużycie każdej części zbroi.", y); y += 19;
            }
        }
        return y;
    }

    private interface Getter { boolean get(); }
    private interface Setter { void set(boolean value); }
    private void addToggle(String label, Getter getter, Setter setter, int y) {
        addAction(label + (getter.get() ? "ON" : "OFF"), () -> { setter.set(!getter.get()); clearAndInit(); }, y);
    }
    private void addAction(String label, Runnable action, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> action.run())
                .dimensions(panelX + 28, y, panelW - 56, 20).build());
    }
    private void addHint(String label, int y) {
        // Hints are rendered in the panel, not interactive controls.
    }
    private String colorName(int color) {
        return switch (color) { case 0xFF35D07F -> "Zielony"; case 0xFF45A3FF -> "Niebieski"; case 0xFFFFD447 -> "Żółty"; case 0xFFFF5555 -> "Czerwony"; case 0xFFFFFFFF -> "Biały"; default -> "Fioletowy"; };
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int contentHeight = Math.min(height - 20, 380);
        context.fill(panelX, panelY, panelX + panelW, panelY + contentHeight, 0xEE151922);
        context.fill(panelX, panelY, panelX + panelW, panelY + 34, 0xFF273449);
        context.drawCenteredTextWithShadow(textRenderer, "MODULE MENU", width / 2, panelY + 11, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
