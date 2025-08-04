package defpackage;

/* loaded from: classes2.dex */
public final class qff {
    public static final pff Companion = new pff();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ qff(String str, int i, String str2, String str3) {
        if (7 != (i & 7)) {
            bm3.I(i, 7, off.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qff)) {
            return false;
        }
        qff qffVar = (qff) obj;
        return hhd.f(this.a, qffVar.a) && hhd.f(this.b, qffVar.b) && hhd.f(this.c, qffVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iD = me4.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebAppBiometryAuthRequest(queryId=");
        sb.append(this.a);
        sb.append(", requestId=");
        sb.append(this.b);
        sb.append(", reason=");
        return wn6.l(sb, this.c, ")");
    }
}
