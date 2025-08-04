package defpackage;

/* loaded from: classes2.dex */
public final class ge4 implements q8b {
    public final mge a;

    public ge4(hge hgeVar) {
        this.a = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ge4) && hhd.f(this.a, ((ge4) obj).a);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 128) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 128;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 128;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return me4.k(new StringBuilder("DeleteProfileItem(text="), this.a, ")");
    }
}
