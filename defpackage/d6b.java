package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class d6b extends g6b {
    public final mge b;
    public final mge c;
    public final List d;

    public d6b(hge hgeVar, hge hgeVar2, List list) {
        this.b = hgeVar;
        this.c = hgeVar2;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6b)) {
            return false;
        }
        d6b d6bVar = (d6b) obj;
        return hhd.f(this.b, d6bVar.b) && hhd.f(this.c, d6bVar.c) && hhd.f(this.d, d6bVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        mge mgeVar = this.c;
        return this.d.hashCode() + ((iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowConfirmation(title=");
        sb.append(this.b);
        sb.append(", description=");
        sb.append(this.c);
        sb.append(", buttons=");
        return hr1.i(sb, this.d, ")");
    }
}
