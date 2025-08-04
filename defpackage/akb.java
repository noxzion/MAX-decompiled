package defpackage;

/* loaded from: classes.dex */
public final class akb {
    public final l68 a;
    public final long b;
    public final long c;

    public akb(l68 l68Var, long j, long j2) {
        this.a = l68Var;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof akb)) {
            return false;
        }
        akb akbVar = (akb) obj;
        return this.b == akbVar.b && this.a.equals(akbVar.a) && this.c == akbVar.c;
    }

    public final int hashCode() {
        long j = this.b;
        int iHashCode = (this.a.hashCode() + ((217 + ((int) (j ^ (j >>> 32)))) * 31)) * 31;
        long j2 = this.c;
        return iHashCode + ((int) ((j2 >>> 32) ^ j2));
    }
}
