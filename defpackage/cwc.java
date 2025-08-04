package defpackage;

/* loaded from: classes2.dex */
public final class cwc implements q8b {
    public final int X;
    public final int a;
    public final boolean b;
    public final mge c;
    public final mge o;

    public cwc(int i, boolean z, hge hgeVar, hge hgeVar2, int i2) {
        this.a = i;
        this.b = z;
        this.c = hgeVar;
        this.o = hgeVar2;
        this.X = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cwc)) {
            return false;
        }
        cwc cwcVar = (cwc) obj;
        return this.a == cwcVar.a && this.b == cwcVar.b && hhd.f(this.c, cwcVar.c) && hhd.f(this.o, cwcVar.o) && this.X == cwcVar.X;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 8192) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 8192;
    }

    public final int hashCode() {
        return Integer.hashCode(this.X) + c3d.e(c3d.e(th2.f(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.o);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.X;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectableItem(valueId=");
        sb.append(this.a);
        sb.append(", isSelected=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", subtitle=");
        sb.append(this.o);
        sb.append(", viewType=");
        return wn6.j(sb, this.X, ")");
    }
}
