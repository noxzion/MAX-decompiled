package defpackage;

/* loaded from: classes2.dex */
public final class di8 implements pg7 {
    public final boolean X;
    public final long Y;
    public final CharSequence Z;
    public final long a;
    public final CharSequence b;
    public final mge c;
    public final String o;
    public final ryb w0;
    public final boolean x0;
    public final boolean y0;

    public di8(long j, CharSequence charSequence, mge mgeVar, String str, boolean z, long j2, CharSequence charSequence2, ryb rybVar, boolean z2, boolean z3) {
        this.a = j;
        this.b = charSequence;
        this.c = mgeVar;
        this.o = str;
        this.X = z;
        this.Y = j2;
        this.Z = charSequence2;
        this.w0 = rybVar;
        this.x0 = z2;
        this.y0 = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di8)) {
            return false;
        }
        di8 di8Var = (di8) obj;
        return this.a == di8Var.a && hhd.f(this.b, di8Var.b) && hhd.f(this.c, di8Var.c) && hhd.f(this.o, di8Var.o) && this.X == di8Var.X && this.Y == di8Var.Y && hhd.f(this.Z, di8Var.Z) && hhd.f(this.w0, di8Var.w0) && this.x0 == di8Var.x0 && this.y0 == di8Var.y0;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        int iF = me4.f(this.Z, sxe.m(th2.f(me4.d(c3d.e(me4.f(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31, this.o), 31, this.X), 31, this.Y), 31);
        ryb rybVar = this.w0;
        return Boolean.hashCode(this.y0) + th2.f((iF + (rybVar == null ? 0 : rybVar.hashCode())) * 31, 31, this.x0);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return a7a.F;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (!(pg7Var instanceof di8)) {
            return null;
        }
        ryb rybVar = this.w0;
        ryb rybVar2 = ((di8) pg7Var).w0;
        if (hhd.f(rybVar, rybVar2)) {
            return null;
        }
        return new ci8(rybVar2);
    }

    public final String toString() {
        return "MemberListItem(id=" + this.a + ", name=" + ((Object) this.b) + ", subtitle=" + this.c + ", avatar=" + this.o + ", isOnline=" + this.X + ", lastReadMark=" + this.Y + ", abbreviation=" + ((Object) this.Z) + ", reaction=" + ((Object) this.w0) + ", isRead=" + this.x0 + ", isSelf=" + this.y0 + ")";
    }
}
