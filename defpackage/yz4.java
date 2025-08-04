package defpackage;

/* loaded from: classes2.dex */
public final class yz4 {
    public static final uz4 Companion = new uz4();
    public final String a;
    public final xz4 b;

    public /* synthetic */ yz4(int i, String str, xz4 xz4Var) {
        if (3 != (i & 3)) {
            bm3.I(i, 3, tz4.a.d());
            throw null;
        }
        this.a = str;
        this.b = xz4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yz4)) {
            return false;
        }
        yz4 yz4Var = (yz4) obj;
        return hhd.f(this.a, yz4Var.a) && hhd.f(this.b, yz4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ErrorResponse(requestId=" + this.a + ", error=" + this.b + ")";
    }

    public yz4(String str, xz4 xz4Var) {
        this.a = str;
        this.b = xz4Var;
    }
}
