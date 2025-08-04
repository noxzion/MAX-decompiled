package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class xab extends abb {
    public final mge a;
    public final mge b;
    public final List c;

    public xab(hge hgeVar, hge hgeVar2, List list) {
        this.a = hgeVar;
        this.b = hgeVar2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xab)) {
            return false;
        }
        xab xabVar = (xab) obj;
        return hhd.f(this.a, xabVar.a) && hhd.f(this.b, xabVar.b) && hhd.f(this.c, xabVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        return this.c.hashCode() + ((iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowBottomSheet(title=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", buttons=");
        return hr1.i(sb, this.c, ")");
    }
}
