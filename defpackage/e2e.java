package defpackage;

/* loaded from: classes2.dex */
public final class e2e {
    public final long a;
    public final int b;
    public final String c;
    public final String d;
    public final CharSequence e;
    public final String f;
    public final l2b g;
    public final String h;

    public e2e(long j, int i, String str, String str2, CharSequence charSequence, String str3, l2b l2bVar, String str4) {
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = charSequence;
        this.f = str3;
        this.g = l2bVar;
        this.h = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2e)) {
            return false;
        }
        e2e e2eVar = (e2e) obj;
        return this.a == e2eVar.a && this.b == e2eVar.b && hhd.f(this.c, e2eVar.c) && hhd.f(this.d, e2eVar.d) && hhd.f(this.e, e2eVar.e) && hhd.f(this.f, e2eVar.f) && hhd.f(this.g, e2eVar.g) && hhd.f(this.h, e2eVar.h);
    }

    public final int hashCode() {
        int iH = us8.h(this.b, Long.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CharSequence charSequence = this.e;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        l2b l2bVar = this.g;
        int iHashCode5 = (iHashCode4 + (l2bVar == null ? 0 : l2bVar.hashCode())) * 31;
        String str4 = this.h;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Suggest(id=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(c3d.t(this.b));
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", description=");
        sb.append(this.d);
        sb.append(", inputResult=");
        sb.append((Object) this.e);
        sb.append(", avatarUrl=");
        sb.append(this.f);
        sb.append(", presence=");
        sb.append(this.g);
        sb.append(", query=");
        return wn6.l(sb, this.h, ")");
    }
}
