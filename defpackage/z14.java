package defpackage;

/* loaded from: classes.dex */
public final class z14 {
    public final long a;
    public final mge b;
    public final int c;
    public final mge d;
    public final n06 e;

    public z14(long j, mge mgeVar, int i, mge mgeVar2, n06 n06Var) {
        this.a = j;
        this.b = mgeVar;
        this.c = i;
        this.d = mgeVar2;
        this.e = n06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z14)) {
            return false;
        }
        z14 z14Var = (z14) obj;
        return this.a == z14Var.a && hhd.f(this.b, z14Var.b) && this.c == z14Var.c && hhd.f(this.d, z14Var.d) && hhd.f(this.e, z14Var.e);
    }

    public final int hashCode() {
        int iD = c3d.d(this.c, c3d.e(Long.hashCode(this.a) * 31, 31, this.b), 31);
        mge mgeVar = this.d;
        return this.e.hashCode() + ((iD + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        return "DebugSettingItem(itemId=" + this.a + ", titleRes=" + this.b + ", startIconRes=" + this.c + ", upperTextRes=" + this.d + ", action=" + this.e + ")";
    }

    public /* synthetic */ z14(long j, mge mgeVar, int i, mge mgeVar2, n06 n06Var, int i2) {
        this(j, mgeVar, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : mgeVar2, (i2 & 16) != 0 ? w14.f : n06Var);
    }
}
