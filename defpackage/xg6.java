package defpackage;

/* loaded from: classes.dex */
public final class xg6 extends dh6 {
    public final long a;
    public final CharSequence b;
    public final String c;
    public final boolean d;

    public xg6(long j, CharSequence charSequence, String str, boolean z) {
        this.a = j;
        this.b = charSequence;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg6)) {
            return false;
        }
        xg6 xg6Var = (xg6) obj;
        return this.a == xg6Var.a && hhd.f(this.b, xg6Var.b) && hhd.f(this.c, xg6Var.c) && this.d == xg6Var.d;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        CharSequence charSequence = this.b;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Avatar(avatarColorId=" + this.a + ", abbreviation=" + ((Object) this.b) + ", avatar=" + this.c + ", isCallLink=" + this.d + ")";
    }
}
