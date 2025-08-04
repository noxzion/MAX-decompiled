package defpackage;

import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class do7 extends a24 {
    public final /* synthetic */ int i;

    public /* synthetic */ do7(int i, byte b) {
        this.i = i;
    }

    private final void n0(String str, String str2) {
    }

    private final void o0(String str, String str2, Throwable th) {
    }

    private final void p0(String str, String str2) {
    }

    private final void q0(String str, String str2, Throwable th) {
    }

    private final void r0(String str, String str2) {
    }

    private final void s0(String str, CancellationException cancellationException) {
    }

    private final void t0() {
    }

    private final void u0(String str, String str2) {
    }

    private final void v0(String str, String str2, RuntimeException runtimeException) {
    }

    @Override // defpackage.a24
    public final void P(String str, String str2) {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.H(str, str2, null);
                break;
        }
    }

    @Override // defpackage.a24
    public final void Q(String str, CancellationException cancellationException) {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.H(nuf.H0, str, cancellationException);
                break;
        }
    }

    @Override // defpackage.a24
    public final void j0() {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.P(ForceStopRunnable$BroadcastReceiver.a, "Rescheduling alarm that keeps track of force-stops.", new Object[0]);
                break;
        }
    }

    @Override // defpackage.a24
    public final void k0(String str, String str2) {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.T(str, str2, new Object[0]);
                break;
        }
    }

    @Override // defpackage.a24
    public final void l0(String str, String str2, RuntimeException runtimeException) {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.S(str, str2, runtimeException);
                break;
        }
    }

    @Override // defpackage.a24
    public final void t(String str, String str2) {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.q(str, str2);
                break;
        }
    }

    @Override // defpackage.a24
    public final void u(String str, String str2, Throwable th) {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.o(str, str2, th);
                break;
        }
    }

    @Override // defpackage.a24
    public final void x(String str, String str2) {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.s(str, str2, null);
                break;
        }
    }

    @Override // defpackage.a24
    public final void y(String str, String str2, Throwable th) {
        switch (this.i) {
            case 0:
                break;
            default:
                udd.s(str, str2, th);
                break;
        }
    }

    public do7(int i) {
        this.i = 0;
    }
}
