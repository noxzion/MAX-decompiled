package defpackage;

/* loaded from: classes.dex */
public final class igd implements pg7 {
    public final mge a;
    public final mge b;
    public final long c;
    public final int o = by9.a;

    public igd(int i, hge hgeVar, lge lgeVar) {
        this.a = hgeVar;
        this.b = lgeVar;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof igd)) {
            return false;
        }
        igd igdVar = (igd) obj;
        igdVar.getClass();
        int i = by9.a;
        return hhd.f(this.a, igdVar.a) && hhd.f(this.b, igdVar.b);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.c;
    }

    public final int hashCode() {
        return this.b.hashCode() + c3d.e(Integer.hashCode(by9.b) * 31, 31, this.a);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.o;
    }

    public final String toString() {
        return "SimpleActionItem(id=" + by9.b + ", title=" + this.a + ", subtitle=" + this.b + ")";
    }
}
