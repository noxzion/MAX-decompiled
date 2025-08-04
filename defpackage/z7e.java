package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class z7e {
    public static final z7e a = new z7e();

    public final h8e a(Looper looper, Handler.Callback callback) {
        return new h8e(new Handler(looper, callback));
    }
}
