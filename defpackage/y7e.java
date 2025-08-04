package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class y7e {
    public static final y7e a = new y7e();

    public final g8e a(Looper looper, Handler.Callback callback) {
        return new g8e(new Handler(looper, callback));
    }
}
