package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class h3d implements f3d, kd3 {
    public static final /* synthetic */ int j = 0;
    public final t97 a;
    public final g15 b;
    public final t97 c;
    public final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public final jk0 e = new jk0(null);
    public final String[] f = {"no_net", "disconnected", "connected", "logged_in"};
    public final String[] g = {"disconnected", "connected", "logged_in"};
    public volatile int h = 0;
    public volatile int i = 0;

    public h3d(t97 t97Var, g15 g15Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = g15Var;
        this.c = t97Var2;
        ((ed3) t97Var.getValue()).c(new g3d(this));
        udd.p("h3d", "ctor, %s", toString());
    }

    public final void a(e3d e3dVar) {
        if (e3dVar == null) {
            return;
        }
        this.d.add(e3dVar);
        e3dVar.c(this.h);
    }

    public final void b() {
        if (((ed3) this.a.getValue()).f()) {
            int i = this.i;
            if (i == 0) {
                this.h = 1;
            } else if (i == 1) {
                this.h = 2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("Unknown connection status=" + this.i);
                }
                this.h = 3;
            }
        } else {
            this.h = 0;
        }
        udd.p("h3d", "updateState, %s", toString());
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((e3d) it.next()).c(this.h);
        }
        this.e.c(Integer.valueOf(this.h));
    }

    public final String toString() {
        return "SessionStateInfoImpl@" + Integer.toHexString(hashCode()) + "(connStatus=" + this.g[this.i] + ") -> " + this.f[this.h];
    }
}
