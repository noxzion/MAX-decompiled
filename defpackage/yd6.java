package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class yd6 extends qmc {
    public final Handler c;
    public final boolean d = true;

    public yd6(Handler handler) {
        this.c = handler;
    }

    @Override // defpackage.qmc
    public final omc a() {
        return new wd6(this.c, this.d);
    }

    @Override // defpackage.qmc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.c;
        xd6 xd6Var = new xd6(handler, runnable);
        Message messageObtain = Message.obtain(handler, xd6Var);
        if (this.d) {
            messageObtain.setAsynchronous(true);
        }
        handler.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return xd6Var;
    }
}
