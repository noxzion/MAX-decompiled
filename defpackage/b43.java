package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class b43 {
    public final a43 a;
    public final c43 b;
    public final f43 c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int[] j;
    public final int[] k;
    public final int[] l;
    public final int[] m;

    public b43(a43 a43Var, c43 c43Var, f43 f43Var, int i, int i2, int i3, int i4, int i5, int i6, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        this.a = a43Var;
        this.b = c43Var;
        this.c = f43Var;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = iArr;
        this.k = iArr2;
        this.l = iArr3;
        this.m = iArr4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b43)) {
            return false;
        }
        b43 b43Var = (b43) obj;
        return hhd.f(this.a, b43Var.a) && hhd.f(this.b, b43Var.b) && hhd.f(this.c, b43Var.c) && this.d == b43Var.d && this.e == b43Var.e && this.f == b43Var.f && this.g == b43Var.g && this.h == b43Var.h && this.i == b43Var.i && hhd.f(this.j, b43Var.j) && hhd.f(this.k, b43Var.k) && hhd.f(this.l, b43Var.l) && hhd.f(this.m, b43Var.m);
    }

    public final int hashCode() {
        return Integer.hashCode(1392508927) + c3d.d(-1191182337, (Arrays.hashCode(this.m) + ((Arrays.hashCode(this.l) + ((Arrays.hashCode(this.k) + ((Arrays.hashCode(this.j) + c3d.d(-1, c3d.d(this.i, c3d.d(1543503872, c3d.d(-871625458, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.j);
        String string2 = Arrays.toString(this.k);
        String string3 = Arrays.toString(this.l);
        String string4 = Arrays.toString(this.m);
        StringBuilder sb = new StringBuilder("CommonBackgroundColors(chatBackground=");
        sb.append(this.a);
        sb.append(", fileType=");
        sb.append(this.b);
        sb.append(", skeleton=");
        sb.append(this.c);
        sb.append(", surfaceGround=");
        sb.append(this.d);
        sb.append(", capsule=");
        sb.append(this.e);
        sb.append(", capsuleSecondary=");
        sb.append(this.f);
        sb.append(", capsuleOutside=");
        sb.append(this.g);
        sb.append(", chatFab=");
        sb.append(this.h);
        sb.append(", overlayHard=-871625458, neutralFade=1543503872, stickerBlank=");
        sb.append(this.i);
        sb.append(", contrastStatic=-1, capsuleGradient=");
        sb.append(string);
        sb.append(", capsuleSecondaryGradient=");
        sb.append(string2);
        sb.append(", glassLightGradient=");
        sb.append(string3);
        sb.append(", spaceThemeGradient=");
        return wn6.l(sb, string4, ", timelineActive=-1191182337, timelinePassive=1392508927)");
    }
}
