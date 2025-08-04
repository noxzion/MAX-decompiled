package com.facebook.imagepipeline.image;

import android.graphics.Bitmap;
import defpackage.b13;
import defpackage.e13;
import defpackage.nbc;
import defpackage.oq6;
import defpackage.tjb;
import defpackage.u54;
import java.util.Map;

/* loaded from: classes.dex */
public interface CloseableStaticBitmap extends b13 {
    static CloseableStaticBitmap of(Bitmap bitmap, nbc nbcVar, tjb tjbVar, int i) {
        return of(bitmap, nbcVar, tjbVar, i, 0);
    }

    e13 cloneUnderlyingBitmapReference();

    @Override // defpackage.b13, java.io.Closeable, java.lang.AutoCloseable
    /* synthetic */ void close();

    e13 convertToBitmapReference();

    int getExifOrientation();

    @Override // defpackage.oq6, com.facebook.fresco.middleware.HasExtraData
    /* synthetic */ Map getExtras();

    @Override // defpackage.b13, defpackage.oq6
    /* synthetic */ int getHeight();

    @Override // defpackage.b13
    /* synthetic */ oq6 getImageInfo();

    @Override // defpackage.b13
    /* synthetic */ tjb getQualityInfo();

    int getRotationAngle();

    @Override // defpackage.b13
    /* synthetic */ int getSizeInBytes();

    Bitmap getUnderlyingBitmap();

    @Override // defpackage.b13, defpackage.oq6
    /* synthetic */ int getWidth();

    @Override // defpackage.b13
    /* synthetic */ boolean isClosed();

    @Override // defpackage.b13
    /* synthetic */ boolean isStateful();

    static CloseableStaticBitmap of(e13 e13Var, tjb tjbVar, int i) {
        return of(e13Var, tjbVar, i, 0);
    }

    static CloseableStaticBitmap of(Bitmap bitmap, nbc nbcVar, tjb tjbVar, int i, int i2) {
        int i3 = u54.x0;
        return new u54(bitmap, nbcVar, tjbVar, i, i2);
    }

    static CloseableStaticBitmap of(e13 e13Var, tjb tjbVar, int i, int i2) {
        int i3 = u54.x0;
        return new u54(e13Var, tjbVar, i, i2);
    }
}
