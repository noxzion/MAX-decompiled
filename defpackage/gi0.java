package defpackage;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes.dex */
public final class gi0 extends z59 {
    @Override // defpackage.z59, android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("BasePendingResult", wn6.h(i, "Don't know how to handle message: "), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).Z(Status.w0);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        hr1.r(pair.first);
        try {
            throw null;
        } catch (RuntimeException e) {
            rt0 rt0Var = BasePendingResult.s;
            throw e;
        }
    }
}
