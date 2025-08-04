package defpackage;

import android.content.Context;
import android.util.Log;

/* loaded from: classes.dex */
public final class rd8 {
    public static final boolean b = Log.isLoggable("MediaSessionManager", 3);
    public static final Object c = new Object();
    public static volatile rd8 d;
    public od8 a;

    public static rd8 a(Context context) {
        rd8 rd8Var;
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        synchronized (c) {
            try {
                if (d == null) {
                    Context applicationContext = context.getApplicationContext();
                    rd8 rd8Var2 = new rd8();
                    od8 od8Var = new od8(applicationContext);
                    rd8Var2.a = od8Var;
                    d = rd8Var2;
                }
                rd8Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rd8Var;
    }

    public final boolean b(pd8 pd8Var) {
        if (pd8Var != null) {
            return this.a.b(pd8Var.a);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }
}
