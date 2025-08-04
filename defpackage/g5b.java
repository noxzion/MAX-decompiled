package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class g5b {
    public final l5b a;
    public final List b;
    public final List c;

    public g5b(l5b l5bVar, List list, List list2) {
        this.a = l5bVar;
        this.b = list;
        this.c = list2;
    }

    public static g5b a(g5b g5bVar, l5b l5bVar, List list, int i) {
        if ((i & 2) != 0) {
            list = g5bVar.b;
        }
        return new g5b(l5bVar, list, g5bVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5b)) {
            return false;
        }
        g5b g5bVar = (g5b) obj;
        return hhd.f(this.a, g5bVar.a) && hhd.f(this.b, g5bVar.b) && hhd.f(this.c, g5bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c3d.f(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(appBarState=");
        sb.append(this.a);
        sb.append(", items=");
        sb.append(this.b);
        sb.append(", commonItems=");
        return hr1.i(sb, this.c, ")");
    }

    public /* synthetic */ g5b(l5b l5bVar, lg7 lg7Var) {
        this(l5bVar, lg7Var, hw4.a);
    }
}
