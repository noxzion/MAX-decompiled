package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class qm6 extends AtomicReference implements xi4, fm6 {
    public final String X;
    public final omc Y;
    public final bw9 Z;
    public final t97 a;
    public final int b;
    public final String c;
    public final String o;
    public final AtomicBoolean w0 = new AtomicBoolean();
    public long x0;

    public qm6(bw9 bw9Var, t97 t97Var, int i, String str, String str2, String str3, omc omcVar) {
        this.a = t97Var;
        this.b = i;
        this.c = str;
        this.o = str2;
        this.X = str3;
        this.Y = omcVar;
        this.Z = bw9Var;
    }

    public final void a(boolean z) {
        if (this.w0.compareAndSet(false, true)) {
            omc omcVar = this.Y;
            if (!omcVar.h()) {
                omcVar.f();
            }
            if (z) {
                udd.q("rm6", "cancelUpload");
                dg5 dg5Var = (dg5) get();
                if (dg5Var != null) {
                    synchronized (dg5Var) {
                        try {
                            if (!dg5Var.b) {
                                if (dg5Var.a != null && !dg5Var.a.B0) {
                                    dg5Var.a.d();
                                }
                                dg5Var.b = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public final void b(String str, am6 am6Var) {
        if (this.w0.get()) {
            return;
        }
        this.Y.b(new px4(this, str, am6Var, 7));
    }

    @Override // defpackage.xi4
    public final void f() {
        a(true);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.w0.get();
    }
}
