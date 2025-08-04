package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class t6b implements v6b {
    public final mge a;
    public final mge b;
    public final List c;

    public t6b(mge mgeVar, mge mgeVar2, List list) {
        this.a = mgeVar;
        this.b = mgeVar2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6b)) {
            return false;
        }
        t6b t6bVar = (t6b) obj;
        return hhd.f(this.a, t6bVar.a) && hhd.f(this.b, t6bVar.b) && hhd.f(this.c, t6bVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        return this.c.hashCode() + ((iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowConfirmation(title=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", buttons=");
        return hr1.i(sb, this.c, ")");
    }
}
