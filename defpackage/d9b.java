package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class d9b extends t81 {
    public final mge b;
    public final mge c;
    public final List d;

    public d9b(mge mgeVar, mge mgeVar2, List list) {
        super(9);
        this.b = mgeVar;
        this.c = mgeVar2;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d9b)) {
            return false;
        }
        d9b d9bVar = (d9b) obj;
        return hhd.f(this.b, d9bVar.b) && hhd.f(this.c, d9bVar.c) && hhd.f(this.d, d9bVar.d);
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
