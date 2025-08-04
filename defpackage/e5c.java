package defpackage;

/* loaded from: classes.dex */
public final class e5c {
    public final mge a;
    public final mge b;
    public final d5c c;
    public final d5c d;
    public final mge e;
    public final boolean f;

    public e5c(hge hgeVar, hge hgeVar2, d5c d5cVar, d5c d5cVar2, mge mgeVar, boolean z) {
        this.a = hgeVar;
        this.b = hgeVar2;
        this.c = d5cVar;
        this.d = d5cVar2;
        this.e = mgeVar;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5c)) {
            return false;
        }
        e5c e5cVar = (e5c) obj;
        return hhd.f(this.a, e5cVar.a) && hhd.f(this.b, e5cVar.b) && hhd.f(this.c, e5cVar.c) && hhd.f(this.d, e5cVar.d) && hhd.f(this.e, e5cVar.e) && this.f == e5cVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        return Boolean.hashCode(this.f) + c3d.e((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExitWithRecordState(title=");
        sb.append(this.a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", negativeButton=");
        sb.append(this.c);
        sb.append(", positiveButton=");
        sb.append(this.d);
        sb.append(", recordTitle=");
        sb.append(this.e);
        sb.append(", canRemove=");
        return hr1.j(sb, this.f, ")");
    }
}
