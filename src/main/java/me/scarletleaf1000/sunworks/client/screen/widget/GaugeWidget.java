package me.scarletleaf1000.sunworks.client.screen.widget;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.CommonColors;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class GaugeWidget extends AbstractWidget {

    protected long capacity;
    protected long amount = 0L;
    protected       ResourceLocation sprite;
    protected       ResourceLocation overlay_sprite;
    protected final Direction4       DIRECTION;

    public GaugeWidget(int x, int y, int width, int height, Component message, ResourceLocation sprite, @Nullable ResourceLocation overlay_sprite, long capacity, Direction4 direction) {
        super(x, y, width, height, message);
        this.sprite = sprite;
        this.overlay_sprite = overlay_sprite;
        this.capacity = capacity;
        this.DIRECTION = direction;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        switch (DIRECTION) {
            case DOWN_UP -> {
                int i = Mth.ceil(getProgress(amount, capacity) * (getHeight()));
                guiGraphics.blitSprite(sprite, getWidth(), getHeight(), 0, getHeight() - i, getX(), getY() + getHeight() - i, getWidth(), i);
            }
            case UP_DOWN -> {
                int i = Mth.ceil(getProgress(amount, capacity) * (getHeight()));
                guiGraphics.blitSprite(sprite, getWidth(), getHeight(), 0, 0, getX(), getY(), getWidth(), i);
            }
            case LEFT_RIGHT -> {
                int i = Mth.ceil(getProgress(amount, capacity) * (getWidth()));
                guiGraphics.blitSprite(sprite, getWidth(), getHeight(), 0, 0, getX(), getY(), i, getHeight());
            }
            case RIGHT_LEFT -> {
                int i = Mth.ceil(getProgress(amount, capacity) * (getWidth()));
                guiGraphics.blitSprite(sprite, getWidth(), getHeight(), getWidth() - i, 0, getX() + getWidth() - i, getY(), i, getHeight());
            }
        }
        if (this.overlay_sprite != null) {
            guiGraphics.blitSprite(overlay_sprite, getX(), getY(), width, height);
        }
    }

    public void renderTooltip(GuiGraphics graphics, int mouseX, int mouseY, Font font) { // Not sure if this is useful
        this.renderCustomTooltip(graphics, mouseX, mouseY, font, list -> {
        });
    }

    public void renderAmountCapacityTooltip(Component units, GuiGraphics graphics, int mouseX, int mouseY, Font font) {
        this.renderCustomTooltip(graphics, mouseX, mouseY, font, list -> {
            MutableComponent amountComponent = Component.literal(String.valueOf(amount)).withColor(
                    amount >= capacity ? CommonColors.GREEN : (amount <= 0 ? CommonColors.SOFT_RED : CommonColors.SOFT_YELLOW)
            ); // Green when full, yellow/orange when half filled and red when empty
            Component capacityComponent = Component.literal("/" + capacity + " ");
            list.add(amountComponent.append(capacityComponent).append(units));
        });
    }

    public void renderCustomTooltip(GuiGraphics graphics, int mouseX, int mouseY, Font font, Consumer<List<Component>> components) {
        List<Component> componentList = new ArrayList<>();
        components.accept(componentList);
        if (mouseX >= this.getX() && mouseX <= this.getX() + width && mouseY >= this.getY() && mouseY <= this.getY() + this.height) {
            graphics.renderComponentTooltip(font, componentList, mouseX, mouseY);
        }
    }

    public void updateAmount(long value) {
        this.amount = Math.clamp(value, 0, capacity);
    }

    public void updateCapacity(long capacity) {
        this.capacity = capacity;
        this.amount = Math.min(this.amount, capacity);
    }

    public void updateSprite(ResourceLocation sprite) {
        this.sprite = sprite;
    }

    @Override
    protected void updateWidgetNarration(@NotNull NarrationElementOutput narrationElementOutput) {
    }

    protected double getProgress(Long amount, Long capacity) {
        return Mth.clamp((double) amount / (double) capacity, 0.0D, 1.0D);
    }

    public enum Direction4 {
        DOWN_UP,
        UP_DOWN,
        LEFT_RIGHT,
        RIGHT_LEFT
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return false;
    }

}
