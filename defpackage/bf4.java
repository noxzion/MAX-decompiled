package defpackage;

import android.os.Looper;

/* loaded from: classes2.dex */
public final class bf4 {
    public static final r7e c = new r7e(new xd3(13));
    public final ThreadLocal a;
    public final Looper b;

    public bf4(ThreadLocal threadLocal) {
        this.a = threadLocal;
        Looper.prepare();
        this.b = Looper.myLooper();
    }
}
