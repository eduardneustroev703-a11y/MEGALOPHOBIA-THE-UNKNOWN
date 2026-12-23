package com.megalophobia.client.renderer;

import com.megalophobia.client.model.LeviathanModel;
import com.megalophobia.entity.LeviathanEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class LeviathanRenderer extends GeoEntityRenderer<LeviathanEntity> {
    public LeviathanRenderer(EntityRendererProvider.Context context) {
        super(context, new LeviathanModel());
        this.withScale(0.55F, 1.0F);
        this.shadowRadius = 6.0F;
    }
}
