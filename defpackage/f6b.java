package defpackage;

/* loaded from: classes2.dex */
public final class f6b extends g6b {
    public final mge b;
    public final mge c;
    public final boolean d;
    public final Integer e;

    public /* synthetic */ f6b(mge mgeVar, Integer num, int i) {
        this(mgeVar, null, false, (i & 8) != 0 ? null : num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f6b)) {
            return false;
        }
        f6b f6bVar = (f6b) obj;
        return hhd.f(this.b, f6bVar.b) && hhd.f(this.c, f6bVar.c) && this.d == f6bVar.d && hhd.f(this.e, f6bVar.e);
    }

    public final int hashCode() {
        mge mgeVar = this.b;
        int iHashCode = (mgeVar == null ? 0 : mgeVar.hashCode()) * 31;
        mge mgeVar2 = this.c;
        int iF = th2.f((iHashCode + (mgeVar2 == null ? 0 : mgeVar2.hashCode())) * 31, 31, this.d);
        Integer num = this.e;
        return iF + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ShowSnackbar(title=" + this.b + ", description=" + this.c + ", showOnTop=" + this.d + ", icon=" + this.e + ")";
    }

    public f6b(mge mgeVar, mge mgeVar2, boolean z, Integer num) {
        this.b = mgeVar;
        this.c = mgeVar2;
        this.d = z;
        this.e = num;
    }
}
