package defpackage;

/* loaded from: classes2.dex */
public final class dlf {
    public static final clf Companion = new clf();
    public final String a;
    public final String b;

    public /* synthetic */ dlf(int i, String str, String str2) {
        if (3 != (i & 3)) {
            bm3.I(i, 3, blf.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlf)) {
            return false;
        }
        dlf dlfVar = (dlf) obj;
        return hhd.f(this.a, dlfVar.a) && hhd.f(this.b, dlfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebAppRequestPhoneResponse(requestId=");
        sb.append(this.a);
        sb.append(", phone=");
        return wn6.l(sb, this.b, ")");
    }

    public dlf(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
