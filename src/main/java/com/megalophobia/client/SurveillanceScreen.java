package com.megalophobia.client;

import com.megalophobia.entity.GiantEntity;
import com.megalophobia.entity.LeviathanEntity;
import com.megalophobia.entity.StatueEntity;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SurveillanceScreen extends Screen {
    public SurveillanceScreen() {
        super(Component.literal("SURVEILLANCE SYSTEM"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);

        int left = this.width / 2 - 112;
        int top = this.height / 2 - 76;
        graphics.fill(left - 4, top - 4, left + 228, top + 158, 0xFF080F14);
        graphics.fill(left, top, left + 220, top + 150, 0xFF17252B);
        graphics.fill(left + 5, top + 5, left + 215, top + 27, 0xFF263F46);
        graphics.drawString(this.font, "M.T.U. // FIELD SURVEILLANCE", left + 12, top + 12, 0xFF9ED9D0, false);
        graphics.drawString(this.font, "REMOTE ENTITY SCAN", left + 12, top + 39, 0xFFB8C8C5, false);

        int giants = 0;
        int leviathans = 0;
        int statues = 0;
        if (this.minecraft != null && this.minecraft.level != null && this.minecraft.player != null) {
            var area = this.minecraft.player.getBoundingBox().inflate(256.0D);
            giants = this.minecraft.level.getEntitiesOfClass(GiantEntity.class, area).size();
            leviathans = this.minecraft.level.getEntitiesOfClass(LeviathanEntity.class, area).size();
            statues = this.minecraft.level.getEntitiesOfClass(StatueEntity.class, area).size();
        }

        graphics.drawString(this.font, "GIANT SIGNATURES", left + 12, top + 62, 0xFFDA7770, false);
        graphics.drawString(this.font, String.valueOf(giants), left + 185, top + 62, 0xFFFFFFFF, false);
        graphics.drawString(this.font, "LEVIATHAN SIGNATURES", left + 12, top + 81, 0xFF72B8C4, false);
        graphics.drawString(this.font, String.valueOf(leviathans), left + 185, top + 81, 0xFFFFFFFF, false);
        graphics.drawString(this.font, "STATUE SIGNATURES", left + 12, top + 100, 0xFFC6B58C, false);
        graphics.drawString(this.font, String.valueOf(statues), left + 185, top + 100, 0xFFFFFFFF, false);

        graphics.fill(left + 10, top + 120, left + 210, top + 121, 0xFF49636A);
        graphics.drawString(this.font, "SCAN RADIUS: 256 BLOCKS", left + 12, top + 130, 0xFF8DA6A6, false);
        graphics.drawCenteredString(this.font, "PRESS ESC TO CLOSE", this.width / 2, top + 164, 0xFF6D888C);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
