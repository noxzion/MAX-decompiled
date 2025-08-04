package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class d90 {
    public final o4e a;
    public final o4e b;
    public final List c;

    public d90(o4e o4eVar, o4e o4eVar2, ArrayList arrayList) {
        if (o4eVar == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.a = o4eVar;
        if (o4eVar2 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.b = o4eVar2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d90)) {
            return false;
        }
        d90 d90Var = (d90) obj;
        return this.a.equals(d90Var.a) && this.b.equals(d90Var.b) && this.c.equals(d90Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{primarySurfaceEdge=");
        sb.append(this.a);
        sb.append(", secondarySurfaceEdge=");
        sb.append(this.b);
        sb.append(", outConfigs=");
        return hr1.i(sb, this.c, "}");
    }
}
