package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class xq0 {
    public final wq0 a;
    public final yq0 b;
    public final cr0 c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int[] l;

    public xq0(wq0 wq0Var, yq0 yq0Var, cr0 cr0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        this.a = wq0Var;
        this.b = yq0Var;
        this.c = cr0Var;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = i7;
        this.k = i8;
        this.l = iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xq0)) {
            return false;
        }
        xq0 xq0Var = (xq0) obj;
        return hhd.f(this.a, xq0Var.a) && hhd.f(this.b, xq0Var.b) && hhd.f(this.c, xq0Var.c) && this.d == xq0Var.d && this.e == xq0Var.e && this.f == xq0Var.f && this.g == xq0Var.g && this.h == xq0Var.h && this.i == xq0Var.i && this.j == xq0Var.j && this.k == xq0Var.k && hhd.f(this.l, xq0Var.l);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.l) + c3d.d(this.k, c3d.d(this.j, c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "BubbleBackgroundColors(botButton=" + this.a + ", focus=" + this.b + ", reaction=" + this.c + ", bubble=" + this.d + ", action=" + this.e + ", actionFade=" + this.f + ", actionSecondary=" + this.g + ", surfaceSecondary=" + this.h + ", iconItem=" + this.i + ", mention=" + this.j + ", mentionPressed=" + this.k + ", bubbleGradient=" + Arrays.toString(this.l) + ")";
    }
}
