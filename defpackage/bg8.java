package defpackage;

import android.os.Handler;
import android.os.SystemClock;

/* loaded from: classes2.dex */
public final class bg8 implements Runnable {
    public final u16 X;
    public final Handler a;
    public final kqe b;
    public final long c;
    public final long o;
    public final String Y = bg8.class.getName();
    public long Z = Long.MIN_VALUE;
    public int w0 = Integer.MIN_VALUE;
    public final ii5 x0 = new ii5(false);

    public bg8(Handler handler, kqe kqeVar, long j, long j2, e98 e98Var) {
        this.a = handler;
        this.b = kqeVar;
        this.c = j;
        this.o = j2;
        this.X = e98Var;
    }

    public final void a() {
        String str = this.Y;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "cancel", null);
        }
        this.a.removeCallbacks(this);
        this.Z = Long.MIN_VALUE;
        this.w0 = Integer.MIN_VALUE;
    }

    public final void b() {
        String str = this.Y;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "start", null);
        }
        this.a.postDelayed(this, this.c);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        kqe kqeVar = this.b;
        ii5 ii5Var = this.x0;
        int iD = kqeVar.d(ii5Var);
        long j = this.Z;
        if (j == Long.MIN_VALUE) {
            this.Z = jElapsedRealtime;
            if (iD == 2) {
                this.w0 = ii5Var.b;
            }
        } else {
            String str = this.Y;
            if (iD != 2 || (i = ii5Var.b) <= this.w0) {
                long j2 = jElapsedRealtime - j;
                if (j2 >= this.o) {
                    udd.T(str, "it seems media transform is stuck, ~ " + (j2 / 1000.0f) + " s", new Object[0]);
                }
            } else {
                this.Z = jElapsedRealtime;
                this.w0 = i;
                udd.q(str, "media transform progress=" + i + "%");
                u16 u16Var = this.X;
                if (u16Var != null) {
                    u16Var.invoke(Float.valueOf(this.w0 / 100.0f));
                }
            }
        }
        this.a.postDelayed(this, this.c);
    }
}
