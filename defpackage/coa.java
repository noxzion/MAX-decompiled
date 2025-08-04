package defpackage;

/* loaded from: classes2.dex */
public final class coa {
    public final String a;
    public final long b;

    public coa(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof coa)) {
            return false;
        }
        coa coaVar = (coa) obj;
        return hhd.f(this.a, coaVar.a) && this.b == coaVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhoneAndServerPhone(phone=");
        sb.append(this.a);
        sb.append(", serverPhone=");
        return wn6.k(sb, this.b, ")");
    }
}
