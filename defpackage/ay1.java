package defpackage;

/* loaded from: classes.dex */
public final class ay1 extends n1e implements Comparable {
    public long z0;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ay1 ay1Var = (ay1) obj;
        if (f(4) == ay1Var.f(4)) {
            long j = this.Y - ay1Var.Y;
            if (j == 0) {
                j = this.z0 - ay1Var.z0;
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
