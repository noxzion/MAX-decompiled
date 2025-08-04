package defpackage;

/* loaded from: classes2.dex */
public final class xsc implements q8b {
    public final int X;
    public final mge a;
    public final u16 b;
    public final nge c;
    public final int o;

    public xsc(mge mgeVar, nge ngeVar, int i, int i2) {
        u1c u1cVar = new u1c(3);
        ngeVar = (i2 & 4) != 0 ? nte.t : ngeVar;
        i = (i2 & 8) != 0 ? 2048 : i;
        this.a = mgeVar;
        this.b = u1cVar;
        this.c = ngeVar;
        this.o = i;
        this.X = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xsc)) {
            return false;
        }
        xsc xscVar = (xsc) obj;
        return hhd.f(this.a, xscVar.a) && hhd.f(this.b, xscVar.b) && hhd.f(this.c, xscVar.c) && jjd.m(this.o, xscVar.o);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.o;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.X;
    }

    public final String toString() {
        return "Section(title=" + this.a + ", textColor=" + this.b + ", typography=" + this.c + ", itemViewType=" + jjd.R(this.o) + ")";
    }
}
