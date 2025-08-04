package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class c71 {
    public final boolean a;
    public final Map b;

    public c71(Map map, boolean z) {
        this.a = z;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c71)) {
            return false;
        }
        c71 c71Var = (c71) obj;
        return this.a == c71Var.a && hhd.f(this.b, c71Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SelectedMode(isEnabled=" + this.a + ", selectedIds=" + this.b + ")";
    }

    public /* synthetic */ c71() {
        this(iw4.a, false);
    }
}
