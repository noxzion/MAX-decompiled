package defpackage;

/* loaded from: classes2.dex */
public final class xvd {
    public final String a;
    public final long b;

    public /* synthetic */ xvd(String str, int i) {
        this((i & 1) != 0 ? null : str, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xvd)) {
            return false;
        }
        xvd xvdVar = (xvd) obj;
        return hhd.f(this.a, xvdVar.a) && this.b == xvdVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Long.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryState(query=");
        sb.append(this.a);
        sb.append(", marker=");
        return wn6.k(sb, this.b, ")");
    }

    public xvd(String str, long j) {
        this.a = str;
        this.b = j;
    }
}
