package defpackage;

/* loaded from: classes2.dex */
public final class eve {
    public final long a;
    public final jj7 b;
    public final int c;

    public eve(long j, jj7 jj7Var, int i) {
        this.a = j;
        this.b = jj7Var;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eve)) {
            return false;
        }
        eve eveVar = (eve) obj;
        return this.a == eveVar.a && hhd.f(this.b, eveVar.b) && this.c == eveVar.c;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        jj7 jj7Var = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (jj7Var == null ? 0 : jj7Var.hashCode())) * 31);
    }

    public final String toString() {
        return "UpdateAttachesEntity(id=" + this.a + ", attaches=" + this.b + ", mediaType=" + this.c + ")";
    }
}
