package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class hx1 implements jx1 {
    public final String X;
    public final String Y;
    public final mge Z;
    public final int a;
    public final List b;
    public final boolean c;
    public final jt4 o;
    public final int w0;
    public final boolean x0;
    public final long y0;
    public final int z0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [mge] */
    public hx1(int i, List list, boolean z, jt4 jt4Var, String str, String str2, lge lgeVar, long j, int i2) {
        this(i, list, z, jt4Var, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? jt4Var.b : lgeVar, jt4Var.c, false, j);
    }

    public static hx1 k(hx1 hx1Var, boolean z) {
        return new hx1(hx1Var.a, hx1Var.b, z, hx1Var.o, hx1Var.X, hx1Var.Y, hx1Var.Z, hx1Var.w0, hx1Var.x0, hx1Var.y0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!hx1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        hx1 hx1Var = (hx1) obj;
        if (this.a != hx1Var.a || this.c != hx1Var.c || this.o != hx1Var.o || !hhd.f(this.X, hx1Var.X) || !hhd.f(this.Y, hx1Var.Y)) {
            return false;
        }
        if (!hhd.f(this.Z, hx1Var.Z)) {
            return false;
        }
        if (this.w0 != hx1Var.w0) {
            return false;
        }
        if (this.y0 != hx1Var.y0) {
            return false;
        }
        return this.z0 == hx1Var.z0;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.y0;
    }

    @Override // defpackage.jx1
    public final mge getName() {
        return this.Z;
    }

    public final int hashCode() {
        int iHashCode = (this.o.hashCode() + th2.f(this.a * 31, 31, this.c)) * 31;
        String str = this.X;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.Y;
        return sxe.m((c3d.e((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.Z) + this.w0) * 31, 31, this.y0) + this.z0;
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.z0;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (!(pg7Var instanceof hx1)) {
            return null;
        }
        boolean z = this.c;
        boolean z2 = ((hx1) pg7Var).c;
        if (z != z2) {
            return new gx1(z2);
        }
        return null;
    }

    @Override // defpackage.jx1
    public final boolean r() {
        return this.x0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmojiGroup(groupIndex=");
        sb.append(this.a);
        sb.append(", emojis=");
        sb.append(this.b);
        sb.append(", selected=");
        sb.append(this.c);
        sb.append(", category=");
        sb.append(this.o);
        sb.append(", iconUrl=");
        sb.append(this.X);
        sb.append(", iconLottieUrl=");
        sb.append(this.Y);
        sb.append(", name=");
        sb.append(this.Z);
        sb.append(", iconRes=");
        sb.append(this.w0);
        sb.append(", clearCategoryAvailable=");
        sb.append(this.x0);
        sb.append(", itemId=");
        return wn6.k(sb, this.y0, ")");
    }

    public hx1(int i, List list, boolean z, jt4 jt4Var, String str, String str2, mge mgeVar, int i2, boolean z2, long j) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.o = jt4Var;
        this.X = str;
        this.Y = str2;
        this.Z = mgeVar;
        this.w0 = i2;
        this.x0 = z2;
        this.y0 = j;
        this.z0 = x5a.q;
    }
}
