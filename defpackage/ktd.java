package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class ktd implements pg7 {
    public static final ktd D0 = new ktd(0, 0, 0, null, null, null, 0, 0, false, false, 0, 8190);
    public final boolean A0;
    public final long B0;
    public final int C0;
    public final String X;
    public final String Y;
    public final int Z;
    public final long a;
    public final long b;
    public final long c;
    public final String o;
    public final int w0;
    public final int x0;
    public final boolean y0;
    public final boolean z0;

    public ktd(long j, long j2, long j3, String str, String str2, String str3, int i, int i2, int i3, boolean z, boolean z2, boolean z3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.o = str;
        this.X = str2;
        this.Y = str3;
        this.Z = i;
        this.w0 = i2;
        this.x0 = i3;
        this.y0 = z;
        this.z0 = z2;
        this.A0 = z3;
        this.B0 = j4;
        this.C0 = (str3 == null || str3.length() == 0) ? (str2 == null || str2.length() == 0) ? gaa.h : gaa.i : gaa.j;
    }

    public static ktd k(ktd ktdVar, boolean z, boolean z2, int i) {
        return new ktd(ktdVar.a, ktdVar.b, ktdVar.c, ktdVar.o, ktdVar.X, ktdVar.Y, ktdVar.Z, ktdVar.w0, ktdVar.x0, ktdVar.y0, (i & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? ktdVar.z0 : z, (i & 2048) != 0 ? ktdVar.A0 : z2, ktdVar.B0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ktd)) {
            return false;
        }
        ktd ktdVar = (ktd) obj;
        return this.a == ktdVar.a && this.b == ktdVar.b && this.c == ktdVar.c && hhd.f(this.o, ktdVar.o) && hhd.f(this.X, ktdVar.X) && hhd.f(this.Y, ktdVar.Y) && this.Z == ktdVar.Z && this.w0 == ktdVar.w0 && this.x0 == ktdVar.x0 && this.y0 == ktdVar.y0 && this.z0 == ktdVar.z0 && this.A0 == ktdVar.A0 && this.B0 == ktdVar.B0;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return this.B0 == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.B0;
    }

    public final int hashCode() {
        int iM = sxe.m(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.o;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.X;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Y;
        return Long.hashCode(this.B0) + th2.f(th2.f(th2.f(c3d.d(this.x0, c3d.d(this.w0, c3d.d(this.Z, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31), 31), 31, this.y0), 31, this.z0), 31, this.A0);
    }

    @Override // defpackage.pg7
    public final int l() {
        return this.C0;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (!(pg7Var instanceof ktd)) {
            return null;
        }
        boolean z = this.A0;
        boolean z2 = ((ktd) pg7Var).A0;
        if (z != z2) {
            return new jtd(z2);
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerModel(id=");
        sb.append(this.a);
        sb.append(", setId=");
        sb.append(this.b);
        sb.append(", originalSetId=");
        sb.append(this.c);
        sb.append(", previewUrl=");
        sb.append(this.o);
        sb.append(", lottieUrl=");
        sb.append(this.X);
        sb.append(", videoUrl=");
        sb.append(this.Y);
        sb.append(", markerType=");
        sb.append(this.Z);
        sb.append(", width=");
        sb.append(this.w0);
        sb.append(", height=");
        sb.append(this.x0);
        sb.append(", external=");
        sb.append(this.y0);
        sb.append(", favorite=");
        sb.append(this.z0);
        sb.append(", selected=");
        sb.append(this.A0);
        sb.append(", itemId=");
        return wn6.k(sb, this.B0, ")");
    }

    public /* synthetic */ ktd(long j, long j2, long j3, String str, String str2, String str3, int i, int i2, boolean z, boolean z2, long j4, int i3) {
        this(j, (i3 & 2) != 0 ? 0L : j2, (i3 & 4) != 0 ? 0L : j3, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? null : str2, (i3 & 32) != 0 ? null : str3, 0, (i3 & 128) != 0 ? 0 : i, (i3 & 256) != 0 ? 0 : i2, false, (i3 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? false : z, (i3 & 2048) != 0 ? false : z2, (i3 & 4096) != 0 ? j : j4);
    }
}
