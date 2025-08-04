package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class agf implements cgf {
    public final mge a;
    public final mge b;
    public final List c;

    public agf(int i, hge hgeVar, mge mgeVar, List list) {
        this.a = hgeVar;
        this.b = mgeVar;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agf)) {
            return false;
        }
        agf agfVar = (agf) obj;
        agfVar.getClass();
        int i = phc.a;
        return hhd.f(this.a, agfVar.a) && hhd.f(this.b, agfVar.b) && hhd.f(this.c, agfVar.c);
    }

    public final int hashCode() {
        int iE = c3d.e(Integer.hashCode(phc.B) * 31, 31, this.a);
        mge mgeVar = this.b;
        return this.c.hashCode() + ((iE + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RequestBiometryAccess(icon=");
        sb.append(phc.B);
        sb.append(", title=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", buttons=");
        return hr1.i(sb, this.c, ")");
    }
}
