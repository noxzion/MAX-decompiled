package defpackage;

/* loaded from: classes2.dex */
public final class tff {
    public static final sff Companion = new sff();
    public static final l77[] d = {null, null, c2e.Companion.serializer()};
    public final String a;
    public final String b;
    public final c2e c;

    public /* synthetic */ tff(int i, String str, String str2, c2e c2eVar) {
        if (7 != (i & 7)) {
            bm3.I(i, 7, rff.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = c2eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tff)) {
            return false;
        }
        tff tffVar = (tff) obj;
        return hhd.f(this.a, tffVar.a) && hhd.f(this.b, tffVar.b) && this.c == tffVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + me4.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "WebAppBiometryAuthResponse(requestId=" + this.a + ", token=" + this.b + ", status=" + this.c + ")";
    }

    public tff(String str, String str2) {
        c2e c2eVar = c2e.Y;
        this.a = str;
        this.b = str2;
        this.c = c2eVar;
    }
}
