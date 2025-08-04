package defpackage;

/* loaded from: classes.dex */
public abstract class y18 extends zx2 {
    public final long y0;

    public y18(qz3 qz3Var, yz3 yz3Var, xu5 xu5Var, int i, Object obj, long j, long j2, long j3) {
        super(qz3Var, yz3Var, 1, xu5Var, i, obj, j, j2);
        xu5Var.getClass();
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
