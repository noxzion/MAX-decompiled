package defpackage;

/* loaded from: classes2.dex */
public final class vjf {
    public static final ujf Companion = new ujf();
    public final String a;
    public final String b;

    public /* synthetic */ vjf(int i, String str, String str2) {
        if (3 != (i & 3)) {
            bm3.I(i, 3, tjf.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vjf)) {
            return false;
        }
        vjf vjfVar = (vjf) obj;
        return hhd.f(this.a, vjfVar.a) && hhd.f(this.b, vjfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebAppDownloadFileResponse(requestId=");
        sb.append(this.a);
        sb.append(", status=");
        return wn6.l(sb, this.b, ")");
    }

    public vjf(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
