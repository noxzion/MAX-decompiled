package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class nmc implements Runnable {
    public long X;
    public long Y;
    public final /* synthetic */ omc Z;
    public final Runnable a;
    public final bw1 b;
    public final long c;
    public long o;

    public nmc(omc omcVar, long j, Runnable runnable, long j2, bw1 bw1Var, long j3) {
        this.Z = omcVar;
        this.a = runnable;
        this.b = bw1Var;
        this.c = j3;
        this.X = j2;
        this.Y = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        this.a.run();
        bw1 bw1Var = this.b;
        if (bw1Var.h()) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        omc omcVar = this.Z;
        omcVar.getClass();
        long jA = omc.a(timeUnit);
        long j2 = qmc.b;
        long j3 = jA + j2;
        long j4 = this.X;
        long j5 = this.c;
        if (j3 < j4 || jA >= j4 + j5 + j2) {
            j = jA + j5;
            long j6 = this.o + 1;
            this.o = j6;
            this.Y = j - (j5 * j6);
        } else {
            long j7 = this.Y;
            long j8 = this.o + 1;
            this.o = j8;
            j = (j8 * j5) + j7;
        }
        this.X = jA;
        bj4.c(bw1Var, omcVar.c(this, j - jA, timeUnit));
    }
}
