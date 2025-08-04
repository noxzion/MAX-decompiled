package defpackage;

/* loaded from: classes2.dex */
public final class d2e {
    public static final a2e Companion = new a2e();
    public static final l77[] c = {c2e.Companion.serializer(), null};
    public final c2e a;
    public final String b;

    public /* synthetic */ d2e(int i, c2e c2eVar, String str) {
        if (1 != (i & 1)) {
            bm3.I(i, 1, z1e.a.d());
            throw null;
        }
        this.a = c2eVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2e)) {
            return false;
        }
        d2e d2eVar = (d2e) obj;
        return this.a == d2eVar.a && hhd.f(this.b, d2eVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuccessResponse(status=");
        sb.append(this.a);
        sb.append(", requestId=");
        return wn6.l(sb, this.b, ")");
    }

    public d2e(c2e c2eVar, String str) {
        this.a = c2eVar;
        this.b = str;
    }
}
