package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import java.util.List;

/* loaded from: classes.dex */
public final class s48 implements IBinder.DeathRecipient {
    public final s38 a = new s38(this);
    public r64 b;
    public u38 c;
    public final Handler d;
    public final /* synthetic */ u48 e;

    public s48(u48 u48Var, Looper looper) {
        this.e = u48Var;
        this.d = new Handler(looper, new fi4(5, this));
    }

    public final void a(w38 w38Var) {
        u48 u48Var = this.e;
        t48 t48Var = u48Var.l;
        int i = t48Var.g;
        u48Var.l = new t48(w38Var, t48Var.b, t48Var.c, t48Var.d, t48Var.e, t48Var.f, i, t48Var.h);
        k();
    }

    public final void b(boolean z) {
        r38 r38Var = this.e.b;
        r38Var.getClass();
        oyb.k(Looper.myLooper() == r38Var.X.getLooper());
        new Bundle().putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z);
        new v1d("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY);
        r38Var.o.getClass();
        p38.a();
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        i(8, null, null);
    }

    public final void c(Bundle bundle) {
        u48 u48Var = this.e;
        yd3 yd3Var = u48Var.m;
        u48Var.m = new yd3((fza) yd3Var.a, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, bundle, null);
        r38 r38Var = u48Var.b;
        r38Var.getClass();
        oyb.k(Looper.myLooper() == r38Var.X.getLooper());
        r38 r38Var2 = u48Var.b;
        r38Var.o.getClass();
    }

    public final void d(a88 a88Var) {
        u48 u48Var = this.e;
        t48 t48Var = u48Var.l;
        int i = t48Var.g;
        u48Var.l = new t48(t48Var.a, t48Var.b, a88Var, t48Var.d, t48Var.e, t48Var.f, i, t48Var.h);
        k();
    }

    public final void e(cya cyaVar) {
        u48 u48Var = this.e;
        t48 t48Var = u48Var.l;
        cya cyaVarJ = u48.j(cyaVar);
        int i = t48Var.g;
        u48Var.l = new t48(t48Var.a, cyaVarJ, t48Var.c, t48Var.d, t48Var.e, t48Var.f, i, t48Var.h);
        k();
    }

    public final void f(List list) {
        u48 u48Var = this.e;
        t48 t48Var = u48Var.l;
        List listI = u48.i(list);
        int i = t48Var.g;
        u48Var.l = new t48(t48Var.a, t48Var.b, t48Var.c, listI, t48Var.e, t48Var.f, i, t48Var.h);
        k();
    }

    public final void g(CharSequence charSequence) {
        u48 u48Var = this.e;
        t48 t48Var = u48Var.l;
        int i = t48Var.g;
        u48Var.l = new t48(t48Var.a, t48Var.b, t48Var.c, t48Var.d, charSequence, t48Var.f, i, t48Var.h);
        k();
    }

    public final void h(String str, Bundle bundle) {
        if (str == null) {
            return;
        }
        r38 r38Var = this.e.b;
        r38Var.getClass();
        oyb.k(Looper.myLooper() == r38Var.X.getLooper());
        new v1d(str, Bundle.EMPTY);
        r38Var.o.getClass();
        p38.a();
    }

    public final void i(int i, Object obj, Bundle bundle) {
        r64 r64Var = this.b;
        if (r64Var != null) {
            Message messageObtainMessage = r64Var.obtainMessage(i, obj);
            if (bundle != null) {
                messageObtainMessage.setData(bundle);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    public final void j(Handler handler) {
        if (handler != null) {
            r64 r64Var = new r64(this, handler.getLooper());
            this.b = r64Var;
            r64Var.b = true;
        } else {
            r64 r64Var2 = this.b;
            if (r64Var2 != null) {
                r64Var2.b = false;
                r64Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void k() {
        Handler handler = this.d;
        if (handler.hasMessages(1)) {
            return;
        }
        handler.sendEmptyMessageDelayed(1, 500L);
    }
}
