package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class bgf implements cgf {
    public final mge a;
    public final List b;

    public bgf(hge hgeVar, List list) {
        this.a = hgeVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bgf)) {
            return false;
        }
        bgf bgfVar = (bgf) obj;
        return hhd.f(this.a, bgfVar.a) && hhd.f(this.b, bgfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RequestOpenSettings(title=" + this.a + ", buttons=" + this.b + ")";
    }
}
