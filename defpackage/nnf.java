package defpackage;

/* loaded from: classes2.dex */
public final class nnf {
    public static final mnf Companion = new mnf();
    public final String a;
    public final String b;

    public /* synthetic */ nnf(int i, String str, String str2) {
        if (3 != (i & 3)) {
            bm3.I(i, 3, lnf.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nnf)) {
            return false;
        }
        nnf nnfVar = (nnf) obj;
        return hhd.f(this.a, nnfVar.a) && hhd.f(this.b, nnfVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebAppStorageClearRequest(queryId=");
        sb.append(this.a);
        sb.append(", requestId=");
        return wn6.l(sb, this.b, ")");
    }
}
