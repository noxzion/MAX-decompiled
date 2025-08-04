package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class ab0 {
    public final o4e a;
    public final List b;

    public ab0(o4e o4eVar, List list) {
        if (o4eVar == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.a = o4eVar;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ab0)) {
            return false;
        }
        ab0 ab0Var = (ab0) obj;
        return this.a.equals(ab0Var.a) && this.b.equals(ab0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{surfaceEdge=");
        sb.append(this.a);
        sb.append(", outConfigs=");
        return hr1.i(sb, this.b, "}");
    }
}
