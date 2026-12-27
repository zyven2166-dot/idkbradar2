package dev.totallylegit.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class TotallyLegitScreen extends Screen {
    private String selectedPage = "Dashboard";
    private String status = "Demo menu ready. No real currency or items are changed.";

    public TotallyLegitScreen() {
        super(Text.literal("Totally Legit"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 150;
        int top = this.height / 2 - 105;

        addDrawableChild(ButtonWidget.builder(Text.literal("Dashboard"), b -> page("Dashboard"))
                .dimensions(left, top, 96, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Payments"), b -> page("Payments"))
                .dimensions(left + 102, top, 96, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Loot"), b -> page("Loot"))
                .dimensions(left + 204, top, 96, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Shop"), b -> page("Shop"))
                .dimensions(left, top + 27, 96, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Spin Demo"), b -> {
            selectedPage = "Spin Demo";
            status = "Cosmetic demo animation selected. No random prize or wager.";
        }).dimensions(left + 102, top + 27, 96, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Giveaway Demo"), b -> {
            selectedPage = "Giveaway Demo";
            status = "Giveaway preview only. No prize draw or real transfer is performed.";
        }).dimensions(left + 204, top + 27, 96, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
                .dimensions(this.width / 2 - 50, top + 125, 100, 20).build());
    }

    private void page(String page) {
        selectedPage = page;
        status = switch (page) {
            case "Dashboard" -> "Demo dashboard selected.";
            case "Payments" -> "Payment notifications here are visual simulations only.";
            case "Loot" -> "Loot previews are cosmetic and will not alter inventory.";
            case "Shop" -> "Shop preview only. No diamonds or real items are consumed.";
            default -> page + " selected.";
        };
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int center = this.width / 2;
        int top = this.height / 2 - 105;

        context.fill(center - 165, top - 30, center + 165, top + 160, 0xE91B1B22);
        context.fill(center - 165, top - 30, center + 165, top - 7, 0xFF303044);

        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("TOTALLY LEGIT"),
                center, top - 24, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Page: " + selectedPage),
                center, top + 65, 0xFFB8B8FF);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal(status),
                center, top + 83, 0xFFE0E0E0);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Press G to open • ESC to close"),
                center, top + 105, 0xFFAAAAAA);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
