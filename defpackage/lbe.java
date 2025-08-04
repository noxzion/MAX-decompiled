package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class lbe extends eae {
    public static final kbe b = new kbe();

    public lbe() {
    }

    public void b(ws8 ws8Var, String str) {
    }

    public lbe(ws8 ws8Var) {
        try {
            long jNanoTime = System.nanoTime();
            if (ws8Var.m()) {
                int iX0 = ws8Var.x0();
                for (int i = 0; i < iX0; i++) {
                    b(ws8Var, ws8Var.z0());
                }
            }
            this.a = TimeUnit.NANOSECONDS.toMillis(Math.abs(System.nanoTime() - jNanoTime));
        } catch (Exception e) {
            udd.s("lbe", "failed to parse unpacker response: ", e);
            throw new RuntimeException(e);
        }
    }
}
