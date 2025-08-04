package defpackage;

/* loaded from: classes2.dex */
public final class v9b {
    public final mge a;
    public final int b;
    public final iba c;

    public v9b(hge hgeVar, int i, zx1 zx1Var) {
        this.a = hgeVar;
        this.b = i;
        this.c = zx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v9b)) {
            return false;
        }
        v9b v9bVar = (v9b) obj;
        return hhd.f(this.a, v9bVar.a) && this.b == v9bVar.b && hhd.f(this.c, v9bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c3d.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ShowCancellableSnackbar(title=" + this.a + ", bottomMargin=" + this.b + ", cancelAction=" + this.c + ")";
    }
}
