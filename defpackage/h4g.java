package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class h4g {
    public static final jn a = new jn("GoogleSignInCommon", new String[0]);

    public static void a(Context context) {
        u5g.l(context).h();
        Set set = fzf.b;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((fzf) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        synchronized (qa6.F0) {
            try {
                qa6 qa6Var = qa6.G0;
                if (qa6Var != null) {
                    qa6Var.x0.incrementAndGet();
                    z59 z59Var = qa6Var.B0;
                    z59Var.sendMessageAtFrontOfQueue(z59Var.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
