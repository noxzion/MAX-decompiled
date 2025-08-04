package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import defpackage.ax4;
import defpackage.ez3;
import defpackage.g13;
import defpackage.hbc;
import defpackage.ii5;
import defpackage.jjd;
import defpackage.kl8;
import defpackage.lj4;
import defpackage.lq6;
import defpackage.n1g;
import defpackage.o84;
import defpackage.rfc;
import defpackage.vr6;
import defpackage.z47;
import defpackage.zy;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@lj4
/* loaded from: classes.dex */
public class NativeJpegTranscoder implements vr6 {
    public boolean a;
    public int b;
    public boolean c;

    public static void e(InputStream inputStream, kl8 kl8Var, int i, int i2, int i3) throws IOException {
        jjd.l();
        if (!(i2 >= 1)) {
            throw new IllegalArgumentException();
        }
        if (!(i2 <= 16)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 <= 100)) {
            throw new IllegalArgumentException();
        }
        zy zyVar = z47.a;
        if (!(i >= 0 && i <= 270 && i % 90 == 0)) {
            throw new IllegalArgumentException();
        }
        ez3.k("no transformation requested", (i2 == 8 && i == 0) ? false : true);
        nativeTranscodeJpeg(inputStream, kl8Var, i, i2, i3);
    }

    public static void f(InputStream inputStream, kl8 kl8Var, int i, int i2, int i3) throws IOException {
        boolean z;
        jjd.l();
        if (!(i2 >= 1)) {
            throw new IllegalArgumentException();
        }
        if (!(i2 <= 16)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 <= 100)) {
            throw new IllegalArgumentException();
        }
        zy zyVar = z47.a;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException();
        }
        ez3.k("no transformation requested", (i2 == 8 && i == 1) ? false : true);
        nativeTranscodeJpegWithExifOrientation(inputStream, kl8Var, i, i2, i3);
    }

    @lj4
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @lj4
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @Override // defpackage.vr6
    public final String a() {
        return "NativeJpegTranscoder";
    }

    @Override // defpackage.vr6
    public final ii5 b(ax4 ax4Var, kl8 kl8Var, rfc rfcVar, hbc hbcVar, ColorSpace colorSpace) {
        Integer num = 85;
        if (rfcVar == null) {
            rfcVar = rfc.b;
        }
        int i = n1g.i(rfcVar, hbcVar, ax4Var, this.b);
        try {
            int iC = z47.c(rfcVar, hbcVar, ax4Var, this.a);
            int iMax = Math.max(1, 8 / i);
            if (this.c) {
                iC = iMax;
            }
            InputStream inputStreamN = ax4Var.n();
            zy zyVar = z47.a;
            ax4Var.n0();
            if (zyVar.contains(Integer.valueOf(ax4Var.X))) {
                int iA = z47.a(rfcVar, ax4Var);
                ez3.n(inputStreamN, "Cannot transcode from null input stream!");
                f(inputStreamN, kl8Var, iA, iC, num.intValue());
            } else {
                int iB = z47.b(rfcVar, ax4Var);
                ez3.n(inputStreamN, "Cannot transcode from null input stream!");
                e(inputStreamN, kl8Var, iB, iC, num.intValue());
            }
            g13.b(inputStreamN);
            return new ii5(i != 1 ? 0 : 1, 7);
        } catch (Throwable th) {
            g13.b(null);
            throw th;
        }
    }

    @Override // defpackage.vr6
    public final boolean c(lq6 lq6Var) {
        return lq6Var == o84.a;
    }

    @Override // defpackage.vr6
    public final boolean d(ax4 ax4Var, rfc rfcVar, hbc hbcVar) {
        if (rfcVar == null) {
            rfcVar = rfc.b;
        }
        return z47.c(rfcVar, hbcVar, ax4Var, this.a) < 8;
    }
}
