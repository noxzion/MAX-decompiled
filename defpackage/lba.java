package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final /* synthetic */ class lba implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        Handler handler = nba.a;
        mba mbaVar = (mba) message.obj;
        AtomicBoolean atomicBoolean = nba.d;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (hhd.f(nba.b, mbaVar) || hhd.f(nba.c, mbaVar)) {
                nba.a(mbaVar, jba.a);
            }
            atomicBoolean.set(false);
        }
        return true;
    }
}
