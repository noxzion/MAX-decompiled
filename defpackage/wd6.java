package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class wd6 extends omc {
    public final Handler a;
    public final boolean b;
    public volatile boolean c;

    public wd6(Handler handler, boolean z) {
        this.a = handler;
        this.b = z;
    }

    @Override // defpackage.omc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        boolean z = this.c;
        cw4 cw4Var = cw4.a;
        if (z) {
            return cw4Var;
        }
        Handler handler = this.a;
        xd6 xd6Var = new xd6(handler, runnable);
        Message messageObtain = Message.obtain(handler, xd6Var);
        messageObtain.obj = this;
        if (this.b) {
            messageObtain.setAsynchronous(true);
        }
        this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        if (!this.c) {
            return xd6Var;
        }
        this.a.removeCallbacks(xd6Var);
        return cw4Var;
    }

    @Override // defpackage.xi4
    public final void f() {
        this.c = true;
        this.a.removeCallbacksAndMessages(this);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.c;
    }
}
