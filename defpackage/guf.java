package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class guf {
    public static final String e = a24.e0("WorkTimer");
    public final gvf a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    public guf(gvf gvfVar) {
        this.a = gvfVar;
    }

    public final void a(btf btfVar) {
        synchronized (this.d) {
            try {
                if (((fuf) this.b.remove(btfVar)) != null) {
                    a24.B().t(e, "Stopping timer for " + btfVar);
                    this.c.remove(btfVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
