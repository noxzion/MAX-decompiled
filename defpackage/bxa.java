package defpackage;

/* loaded from: classes2.dex */
public final class bxa implements fxa {
    public final CharSequence a;
    public final long b;

    public bxa(CharSequence charSequence, long j) {
        this.a = charSequence;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bxa)) {
            return false;
        }
        bxa bxaVar = (bxa) obj;
        return hhd.f(this.a, bxaVar.a) && this.b == bxaVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Abbreviation(abbreviation=" + ((Object) this.a) + ", avatarSourceId=" + this.b + ")";
    }
}
