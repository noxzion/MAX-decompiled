package defpackage;

/* loaded from: classes2.dex */
public final class qt7 {
    public final long a;
    public final ev7 b;
    public final boolean c;

    public qt7(long j, ev7 ev7Var, boolean z) {
        this.a = j;
        this.b = ev7Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qt7.class != obj.getClass()) {
            return false;
        }
        qt7 qt7Var = (qt7) obj;
        return this.a == qt7Var.a && this.c == qt7Var.c && this.b == qt7Var.b;
    }

    public final int hashCode() {
        long j = this.a;
        return ((this.b.hashCode() + (((int) (j ^ (j >>> 32))) * 31)) * 31) + (this.c ? 1 : 0);
    }

    public final String toString() {
        return "Key{contactId=" + this.a + ", markerWeight=" + this.b + ", active=" + this.c + '}';
    }
}
