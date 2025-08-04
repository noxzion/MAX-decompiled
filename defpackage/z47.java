package defpackage;

import java.util.Collections;

/* loaded from: classes.dex */
public abstract class z47 {
    public static final zy a;

    static {
        zy zyVar = new zy(4);
        Collections.addAll(zyVar, 2, 7, 4, 5);
        a = zyVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(rfc rfcVar, ax4 ax4Var) {
        ax4Var.n0();
        Integer numValueOf = Integer.valueOf(ax4Var.X);
        zy zyVar = a;
        int iIndexOf = zyVar.indexOf(numValueOf);
        if (iIndexOf >= 0) {
            return ((Number) zyVar.get(iIndexOf % zyVar.size())).intValue();
        }
        throw new IllegalArgumentException("Only accepts inverted exif orientations".toString());
    }

    public static final int b(rfc rfcVar, ax4 ax4Var) {
        rfcVar.getClass();
        ax4Var.n0();
        int i = ax4Var.o;
        if (i != 90 && i != 180 && i != 270) {
            return 0;
        }
        ax4Var.n0();
        return ax4Var.o;
    }

    public static final int c(rfc rfcVar, hbc hbcVar, ax4 ax4Var, boolean z) {
        int i;
        int i2;
        if (!z || hbcVar == null) {
            return 8;
        }
        int iB = b(rfcVar, ax4Var);
        ax4Var.n0();
        int iA = a.contains(Integer.valueOf(ax4Var.X)) ? a(rfcVar, ax4Var) : 0;
        boolean z2 = iB == 90 || iB == 270 || iA == 5 || iA == 7;
        if (z2) {
            ax4Var.n0();
            i = ax4Var.Z;
        } else {
            ax4Var.n0();
            i = ax4Var.Y;
        }
        if (z2) {
            ax4Var.n0();
            i2 = ax4Var.Y;
        } else {
            ax4Var.n0();
            i2 = ax4Var.Z;
        }
        float f = i;
        float f2 = i2;
        float fMax = Math.max(hbcVar.a / f, hbcVar.b / f2);
        float f3 = f * fMax;
        float f4 = hbcVar.c;
        if (f3 > f4) {
            fMax = f4 / f;
        }
        if (f2 * fMax > f4) {
            fMax = f4 / f2;
        }
        int i3 = (int) ((fMax * 8) + hbcVar.d);
        if (i3 > 8) {
            return 8;
        }
        if (i3 < 1) {
            return 1;
        }
        return i3;
    }
}
