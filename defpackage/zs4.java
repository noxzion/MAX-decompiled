package defpackage;

import android.content.Context;
import android.graphics.Color;

/* loaded from: classes.dex */
public final class zs4 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public zs4(Context context) {
        boolean zE = bm3.E(wlb.elevationOverlayEnabled, context, false);
        int iP = vx3.p(wlb.elevationOverlayColor, 0, context);
        int iP2 = vx3.p(wlb.elevationOverlayAccentColor, 0, context);
        int iP3 = vx3.p(wlb.colorSurface, 0, context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zE;
        this.b = iP;
        this.c = iP2;
        this.d = iP3;
        this.e = f2;
    }

    public final int a(int i, float f2) {
        int i2;
        if (!this.a || j33.h(i, 255) != this.d) {
            return i;
        }
        float fMin = (this.e <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iC = vx3.C(j33.h(i, 255), fMin, this.b);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iC = j33.f(j33.h(i2, f), iC);
        }
        return j33.h(iC, iAlpha);
    }
}
