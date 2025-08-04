package defpackage;

/* loaded from: classes2.dex */
public final class mwd {
    public final long a;
    public final String b;

    public mwd(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mwd)) {
            return false;
        }
        mwd mwdVar = (mwd) obj;
        return this.a == mwdVar.a && hhd.f(this.b, mwdVar.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryState(marker=");
        sb.append(this.a);
        sb.append(", query=");
        return wn6.l(sb, this.b, ")");
    }

    public /* synthetic */ mwd(String str, int i) {
        this(0L, (i & 2) != 0 ? null : str);
    }
}
