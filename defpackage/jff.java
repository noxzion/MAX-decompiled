package defpackage;

/* loaded from: classes2.dex */
public final class jff {
    public final long a;
    public final String b;
    public final bff c;
    public final u12 d;
    public final String e = null;

    public jff(long j, String str, bff bffVar, u12 u12Var) {
        this.a = j;
        this.b = str;
        this.c = bffVar;
        this.d = u12Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jff)) {
            return false;
        }
        jff jffVar = (jff) obj;
        return this.a == jffVar.a && hhd.f(this.b, jffVar.b) && this.c == jffVar.c && hhd.f(this.d, jffVar.d) && hhd.f(this.e, jffVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + me4.d(Long.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31;
        String str = this.e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebAppAnalyticsParam(botId=");
        sb.append(this.a);
        sb.append(", webAppName=");
        sb.append(this.b);
        sb.append(", entryPoint=");
        sb.append(this.c);
        sb.append(", sourceType=");
        sb.append(this.d);
        sb.append(", label=");
        return wn6.l(sb, this.e, ")");
    }
}
