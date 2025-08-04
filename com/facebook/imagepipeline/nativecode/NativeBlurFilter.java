package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.kjd;
import defpackage.lj4;

@lj4
/* loaded from: classes.dex */
public class NativeBlurFilter {
    static {
        kjd.D("native-filters");
    }

    @lj4
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);
}
