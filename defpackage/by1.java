package defpackage;

/* loaded from: classes.dex */
public final class by1 extends o1e implements Comparable {
    public long A0;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        by1 by1Var = (by1) obj;
        if (f(4) == by1Var.f(4)) {
            long j = this.Z - by1Var.Z;
            if (j == 0) {
                j = this.A0 - by1Var.A0;
                if (j == 0) {
                    return 0;
                }
            }
            if (j <= 0) {
                return -1;
            }
        } else if (!f(4)) {
            return -1;
        }
        return 1;
    }
}
