package defpackage;

/* loaded from: classes2.dex */
public final class rqd {
    public final long a;
    public final int b;
    public final ln7 c;
    public final boolean d;

    public rqd(int i, long j, ln7 ln7Var, boolean z) {
        this.a = j;
        this.b = i;
        this.c = ln7Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rqd)) {
            return false;
        }
        rqd rqdVar = (rqd) obj;
        return this.a == rqdVar.a && this.b == rqdVar.b && hhd.f(this.c, rqdVar.c) && this.d == rqdVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + us8.h(this.b, Long.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatEntity(id=");
        sb.append(this.a);
        sb.append(", status=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? "null" : "SENDING" : "WAITING");
        sb.append(", data=");
        sb.append(this.c);
        sb.append(", isCritical=");
        return hr1.j(sb, this.d, ")");
    }
}
