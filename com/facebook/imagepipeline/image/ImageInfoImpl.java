package com.facebook.imagepipeline.image;

import defpackage.oq6;
import defpackage.tjb;
import java.util.Map;

/* loaded from: classes.dex */
public class ImageInfoImpl implements oq6 {
    private final Map<String, Object> extras;
    private final int height;
    private final tjb qualityInfo;
    private final int sizeInBytes;
    private final int width;

    public ImageInfoImpl(int i, int i2, int i3, tjb tjbVar, Map<String, Object> map) {
        this.width = i;
        this.height = i2;
        this.sizeInBytes = i3;
        this.qualityInfo = tjbVar;
        this.extras = map;
    }

    @Override // defpackage.oq6, com.facebook.fresco.middleware.HasExtraData
    public Map<String, Object> getExtras() {
        return this.extras;
    }

    @Override // defpackage.oq6
    public int getHeight() {
        return this.height;
    }

    public tjb getQualityInfo() {
        return this.qualityInfo;
    }

    public int getSizeInBytes() {
        return this.sizeInBytes;
    }

    @Override // defpackage.oq6
    public int getWidth() {
        return this.width;
    }
}
