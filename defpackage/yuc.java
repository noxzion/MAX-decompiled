package defpackage;

/* loaded from: classes.dex */
public final class yuc implements Comparable {
    public final long a;
    public final yz3 b;

    public yuc(long j, yz3 yz3Var) {
        this.a = j;
        this.b = yz3Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((yuc) obj).a;
        int i = oze.a;
        long j2 = this.a;
        if (j2 < j) {
            return -1;
        }
        return j2 == j ? 0 : 1;
    }
}
