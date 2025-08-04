package com.facebook.imagepipeline.nativecode;

import defpackage.jjd;
import defpackage.lj4;
import defpackage.lq6;
import defpackage.o84;
import defpackage.vr6;
import defpackage.wr6;

@lj4
/* loaded from: classes.dex */
public class NativeJpegTranscoderFactory implements wr6 {
    public final int a;
    public final boolean b;
    public final boolean c;

    @lj4
    public NativeJpegTranscoderFactory(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.wr6
    @lj4
    public vr6 createImageTranscoder(lq6 lq6Var, boolean z) {
        if (lq6Var != o84.a) {
            return null;
        }
        NativeJpegTranscoder nativeJpegTranscoder = new NativeJpegTranscoder();
        nativeJpegTranscoder.a = z;
        nativeJpegTranscoder.b = this.a;
        nativeJpegTranscoder.c = this.b;
        if (this.c) {
            jjd.l();
        }
        return nativeJpegTranscoder;
    }
}
