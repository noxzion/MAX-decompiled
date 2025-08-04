package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class xl6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ long c;
    public final /* synthetic */ xi4 o;

    public /* synthetic */ xl6(xi4 xi4Var, float f, long j, int i) {
        this.a = i;
        this.o = xi4Var;
        this.b = f;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xi4 xi4Var = this.o;
        switch (this.a) {
            case 0:
                yl6 yl6Var = (yl6) xi4Var;
                if (!yl6Var.Y.get()) {
                    long jNanoTime = System.nanoTime();
                    long j = yl6Var.Z;
                    float f = this.b;
                    if (j == 0 || Math.abs(jNanoTime - j) > 1000000000) {
                        yl6Var.Z = jNanoTime;
                        udd.p("zl6", "onFileUploadProgress: progress=%f, total %d", Float.valueOf(f), Long.valueOf(this.c));
                    }
                    yl6Var.X.c(new vl6(f, false));
                    break;
                }
                break;
            default:
                qm6 qm6Var = (qm6) xi4Var;
                if (!qm6Var.w0.get()) {
                    long jNanoTime2 = System.nanoTime();
                    long j2 = qm6Var.x0;
                    float f2 = this.b;
                    long j3 = this.c;
                    if (j2 == 0 || Math.abs(jNanoTime2 - j2) > 1000000000) {
                        qm6Var.x0 = jNanoTime2;
                        udd.p("rm6", "onFileUploadProgress: progress=%f, total %d", Float.valueOf(f2), Long.valueOf(j3));
                    }
                    qm6Var.Z.c(new pm6(false, null, f2, j3));
                    break;
                }
                break;
        }
    }
}
