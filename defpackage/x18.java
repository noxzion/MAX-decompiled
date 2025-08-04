package defpackage;

/* loaded from: classes.dex */
public abstract class x18 extends xx2 {
    public final long y0;

    public x18(oz3 oz3Var, xz3 xz3Var, vu5 vu5Var, int i, Object obj, long j, long j2, long j3) {
        super(oz3Var, xz3Var, 1, vu5Var, i, obj, j, j2);
        vu5Var.getClass();
        this.y0 = j3;
    }

    public long b() {
        long j = this.y0;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    public abstract boolean c();
}
