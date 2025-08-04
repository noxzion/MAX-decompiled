package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class sed {
    public static final sed c = new sed(red.a, hw4.a);
    public final red a;
    public final List b;

    public sed(red redVar, List list) {
        this.a = redVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sed)) {
            return false;
        }
        sed sedVar = (sed) obj;
        return this.a == sedVar.a && hhd.f(this.b, sedVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowcaseState(state=");
        sb.append(this.a);
        sb.append(", content=");
        return hr1.i(sb, this.b, ")");
    }
}
