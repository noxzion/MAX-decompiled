package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class suf {
    public static final suf b;
    public u5g a;

    static {
        suf sufVar = new suf();
        sufVar.a = null;
        b = sufVar;
    }

    public static u5g a(Context context) {
        u5g u5gVar;
        suf sufVar = b;
        synchronized (sufVar) {
            try {
                if (sufVar.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    sufVar.a = new u5g(21, context);
                }
                u5gVar = sufVar.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return u5gVar;
    }
}
