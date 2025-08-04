package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.ez3;
import defpackage.jr6;
import defpackage.kjd;
import defpackage.lj4;

@lj4
/* loaded from: classes.dex */
public class Bitmaps {
    public static final /* synthetic */ int a = 0;

    static {
        int i = jr6.a;
        kjd.D("imagepipeline");
    }

    @lj4
    public static void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        ez3.j(Boolean.valueOf(bitmap2.getConfig() == bitmap.getConfig()));
        ez3.j(Boolean.valueOf(bitmap.isMutable()));
        ez3.j(Boolean.valueOf(bitmap.getWidth() == bitmap2.getWidth()));
        ez3.j(Boolean.valueOf(bitmap.getHeight() == bitmap2.getHeight()));
        nativeCopyBitmap(bitmap, bitmap.getRowBytes(), bitmap2, bitmap2.getRowBytes(), bitmap.getHeight());
    }

    @lj4
    private static native void nativeCopyBitmap(Bitmap bitmap, int i, Bitmap bitmap2, int i2, int i3);
}
