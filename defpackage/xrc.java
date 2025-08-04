package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class xrc {
    public static final xrc c = new xrc(1, hw4.a);
    public final int a;
    public final List b;

    public xrc(int i, List list) {
        this.a = i;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xrc)) {
            return false;
        }
        xrc xrcVar = (xrc) obj;
        return this.a == xrcVar.a && hhd.f(this.b, xrcVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (hr1.t(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchState(state=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "EMPTY" : "CONTENT" : "LOADING");
        sb.append(", content=");
        return hr1.i(sb, this.b, ")");
    }
}
