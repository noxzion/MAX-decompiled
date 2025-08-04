package defpackage;

/* loaded from: classes.dex */
public final class yk1 {
    public static final yk1 d = new yk1(2, null, null);
    public final int a;
    public final CharSequence b;
    public final CharSequence c;

    public yk1(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a = i;
        this.b = charSequence;
        this.c = charSequence2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk1)) {
            return false;
        }
        yk1 yk1Var = (yk1) obj;
        return this.a == yk1Var.a && hhd.f(this.b, yk1Var.b) && hhd.f(this.c, yk1Var.c);
    }

    public final int hashCode() {
        int iT = hr1.t(this.a) * 31;
        CharSequence charSequence = this.b;
        int iHashCode = (iT + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.c;
        return iHashCode + (charSequence2 != null ? charSequence2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallTimeData(place=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? "null" : "SPEAKER" : "HEADER");
        sb.append(", title=");
        sb.append((Object) this.b);
        sb.append(", status=");
        sb.append((Object) this.c);
        sb.append(")");
        return sb.toString();
    }
}
