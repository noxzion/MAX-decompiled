package defpackage;

/* loaded from: classes2.dex */
public final class hxa implements q8b {
    public final mge a;

    public hxa(hge hgeVar) {
        this.a = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hxa) {
            return hhd.f(this.a, ((hxa) obj).a);
        }
        return false;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 65536) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 65536;
    }

    public final int hashCode() {
        return Integer.hashCode(-2147418112) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return -2147418112;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (pg7Var instanceof odd) {
            return new i9b(((odd) pg7Var).a);
        }
        return null;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return "PlaceholderItem(text=" + this.a + ", viewType=-2147418112)";
    }
}
