package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class gs1 implements zr1 {
    public static final long g = TimeUnit.SECONDS.toNanos(2);
    public static final /* synthetic */ int h = 0;
    public final zq1 a;
    public final int b;
    public boolean c = false;
    public final Executor d;
    public final ScheduledExecutorService e;
    public final boolean f;

    public gs1(zq1 zq1Var, int i, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this.a = zq1Var;
        this.b = i;
        this.d = executor;
        this.e = scheduledExecutorService;
        this.f = z;
    }

    @Override // defpackage.zr1
    public final ch7 a(TotalCaptureResult totalCaptureResult) {
        w30.g(this.b, totalCaptureResult);
        if (!w30.g(this.b, totalCaptureResult) || this.a.r) {
            return ct0.w(Boolean.FALSE);
        }
        this.c = true;
        j36 j36VarA = j36.a(hwf.f(new fs1(this, 0)));
        fs1 fs1Var = new fs1(this, 1);
        Executor executor = this.d;
        j36VarA.getClass();
        oy1 oy1VarN = ct0.N(ct0.N(j36VarA, fs1Var, executor), new fs1(this, 2), this.d);
        sr1 sr1Var = new sr1(4);
        return ct0.N(oy1VarN, new e3(sr1Var), pa2.j());
    }

    @Override // defpackage.zr1
    public final boolean b() {
        return this.b == 0;
    }

    @Override // defpackage.zr1
    public final void c() {
        if (this.c) {
            zq1 zq1Var = this.a;
            zq1Var.j.a(null, false);
            if (this.f) {
                zq1Var.h.a(false, true);
            }
        }
    }
}
