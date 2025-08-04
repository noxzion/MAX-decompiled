package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sd6 extends zr7 implements hd4 {
    public final Handler a;
    public final String b;
    public final boolean c;
    public final sd6 o;

    public sd6(Handler handler, String str, boolean z) {
        this.a = handler;
        this.b = str;
        this.c = z;
        this.o = z ? this : new sd6(handler, str, true);
    }

    public final void d(hu3 hu3Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        g37 g37Var = (g37) hu3Var.get(xhd.c);
        if (g37Var != null) {
            g37Var.cancel(cancellationException);
        }
        oi4.c.mo16dispatch(hu3Var, runnable);
    }

    @Override // defpackage.hd4
    public final Object delay(long j, Continuation continuation) {
        return iu7.q(this, j, continuation);
    }

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        if (this.a.post(runnable)) {
            return;
        }
        d(hu3Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sd6) {
            sd6 sd6Var = (sd6) obj;
            if (sd6Var.a == this.a && sd6Var.c == this.c) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.zr7
    public final zr7 getImmediate() {
        return this.o;
    }

    public final int hashCode() {
        return (this.c ? 1231 : 1237) ^ System.identityHashCode(this.a);
    }

    @Override // defpackage.hd4
    public final aj4 invokeOnTimeout(long j, final Runnable runnable, hu3 hu3Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.a.postDelayed(runnable, j)) {
            return new aj4() { // from class: rd6
                @Override // defpackage.aj4
                public final void dispose() {
                    this.a.a.removeCallbacks(runnable);
                }
            };
        }
        d(hu3Var, runnable);
        return zk9.a;
    }

    @Override // defpackage.ju3
    public final boolean isDispatchNeeded(hu3 hu3Var) {
        return (this.c && hhd.f(Looper.myLooper(), this.a.getLooper())) ? false : true;
    }

    @Override // defpackage.hd4
    /* renamed from: scheduleResumeAfterDelay */
    public final void mo17scheduleResumeAfterDelay(long j, yv1 yv1Var) {
        q36 q36Var = new q36(yv1Var, 6, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.a.postDelayed(q36Var, j)) {
            yv1Var.d(new ka(this, 16, q36Var));
        } else {
            d(yv1Var.getContext(), q36Var);
        }
    }

    @Override // defpackage.zr7, defpackage.ju3
    public final String toString() {
        String stringInternalImpl = toStringInternalImpl();
        if (stringInternalImpl != null) {
            return stringInternalImpl;
        }
        String string = this.b;
        if (string == null) {
            string = this.a.toString();
        }
        return this.c ? hr1.g(string, ".immediate") : string;
    }

    public sd6(Handler handler) {
        this(handler, null, false);
    }
}
