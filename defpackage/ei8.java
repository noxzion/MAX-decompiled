package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class ei8 implements pg7 {
    public final int A0;
    public final mge B0;
    public final Uri X;
    public final CharSequence Y;
    public final boolean Z;
    public final long a;
    public final CharSequence b;
    public final CharSequence c;
    public final mge o;
    public final boolean w0;
    public final boolean x0;
    public final boolean y0;
    public final boolean z0;

    public ei8(long j, CharSequence charSequence, CharSequence charSequence2, mge mgeVar, Uri uri, CharSequence charSequence3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, mge mgeVar2) {
        this.a = j;
        this.b = charSequence;
        this.c = charSequence2;
        this.o = mgeVar;
        this.X = uri;
        this.Y = charSequence3;
        this.Z = z;
        this.w0 = z2;
        this.x0 = z3;
        this.y0 = z4;
        this.z0 = z5;
        this.A0 = i;
        this.B0 = mgeVar2;
    }

    public static ei8 k(ei8 ei8Var, boolean z) {
        return new ei8(ei8Var.a, ei8Var.b, ei8Var.c, ei8Var.o, ei8Var.X, ei8Var.Y, ei8Var.Z, ei8Var.w0, z, ei8Var.y0, ei8Var.z0, ei8Var.A0, ei8Var.B0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei8)) {
            return false;
        }
        ei8 ei8Var = (ei8) obj;
        return this.a == ei8Var.a && hhd.f(this.b, ei8Var.b) && hhd.f(this.c, ei8Var.c) && hhd.f(this.o, ei8Var.o) && hhd.f(this.X, ei8Var.X) && hhd.f(this.Y, ei8Var.Y) && this.Z == ei8Var.Z && this.w0 == ei8Var.w0 && this.x0 == ei8Var.x0 && this.y0 == ei8Var.y0 && this.z0 == ei8Var.z0 && this.A0 == ei8Var.A0 && hhd.f(this.B0, ei8Var.B0);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return this.a == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        int iF = me4.f(this.b, Long.hashCode(this.a) * 31, 31);
        CharSequence charSequence = this.c;
        int iE = c3d.e((iF + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31, this.o);
        Uri uri = this.X;
        int iD = c3d.d(this.A0, th2.f(th2.f(th2.f(th2.f(th2.f(me4.f(this.Y, (iE + (uri == null ? 0 : uri.hashCode())) * 31, 31), 31, this.Z), 31, this.w0), 31, this.x0), 31, this.y0), 31, this.z0), 31);
        mge mgeVar = this.B0;
        return iD + (mgeVar != null ? mgeVar.hashCode() : 0);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 1;
    }

    public final String toString() {
        return "MemberListItem(id=" + this.a + ", name=" + ((Object) this.b) + ", shortName=" + ((Object) this.c) + ", subtitle=" + this.o + ", avatar=" + this.X + ", abbreviation=" + ((Object) this.Y) + ", isVerified=" + this.Z + ", isSelf=" + this.w0 + ", isOwner=" + this.x0 + ", isEnabled=" + this.y0 + ", isSelectable=" + this.z0 + ", presence=" + this.A0 + ", alias=" + this.B0 + ")";
    }
}
