package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class js2 {
    public static final js2 f = new js2(is2.c, "", dp6.d, hw4.a, true);
    public final is2 a;
    public final String b;
    public final dp6 c;
    public final List d;
    public final boolean e;

    public js2(is2 is2Var, String str, dp6 dp6Var, List list, boolean z) {
        this.a = is2Var;
        this.b = str;
        this.c = dp6Var;
        this.d = list;
        this.e = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    public static js2 a(js2 js2Var, is2 is2Var, dp6 dp6Var, ArrayList arrayList, boolean z, int i) {
        if ((i & 1) != 0) {
            is2Var = js2Var.a;
        }
        is2 is2Var2 = is2Var;
        String str = js2Var.b;
        if ((i & 4) != 0) {
            dp6Var = js2Var.c;
        }
        dp6 dp6Var2 = dp6Var;
        ArrayList arrayList2 = arrayList;
        if ((i & 8) != 0) {
            arrayList2 = js2Var.d;
        }
        ArrayList arrayList3 = arrayList2;
        if ((i & 16) != 0) {
            z = js2Var.e;
        }
        js2Var.getClass();
        return new js2(is2Var2, str, dp6Var2, arrayList3, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js2)) {
            return false;
        }
        js2 js2Var = (js2) obj;
        return this.a == js2Var.a && hhd.f(this.b, js2Var.b) && hhd.f(this.c, js2Var.c) && hhd.f(this.d, js2Var.d) && this.e == js2Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + c3d.f(this.d, (this.c.hashCode() + me4.d(this.a.hashCode() * 31, 31, this.b)) * 31, 31);
    }

    public final String toString() {
        if (this == f) {
            return js2.class.getSimpleName().concat(".INITIAL");
        }
        StringBuilder sb = new StringBuilder("ChatsListSearchState(type=");
        sb.append(this.a);
        sb.append(", searchQuery='");
        sb.append(h2g.s(this.b));
        sb.append("', idleSearchData=");
        sb.append(this.c);
        sb.append(", searchResult=");
        sb.append(o23.c0(this.d, ",", "[", "]", new hd1(25), 24));
        sb.append(", scrollToTop=");
        return hr1.j(sb, this.e, ")");
    }
}
