package defpackage;

import android.app.Application;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class kdf implements aq {
    public static final /* synthetic */ int n = 0;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final ju3 d;
    public final t97 e;
    public long g;
    public int h;
    public final znc j;
    public int f = 0;
    public final CopyOnWriteArraySet i = new CopyOnWriteArraySet();
    public volatile boolean k = false;
    public volatile boolean l = true;
    public final jdf m = new jdf(this);

    public kdf(Application application, znc zncVar, t97 t97Var, t97 t97Var2, t97 t97Var3, ju3 ju3Var, t97 t97Var4) {
        this.j = zncVar;
        this.a = t97Var;
        this.b = t97Var2;
        this.d = ju3Var;
        this.c = t97Var3;
        this.e = t97Var4;
        application.registerActivityLifecycleCallbacks(new hf0(1, this));
    }

    public final void a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.g;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "kdf", "app enter background, time=" + ez3.T(Long.valueOf(System.currentTimeMillis())) + ", interactiveTime=" + jElapsedRealtime, null);
        }
        ((bd) this.b.getValue()).i(jElapsedRealtime, "INTERACTIVE_SESSION");
        this.d.mo16dispatch(bw4.a, new idf(this, 1));
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((zp) it.next()).a();
        }
    }

    public final void b() {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "kdf", "app enter foreground, time = " + ez3.T(Long.valueOf(System.currentTimeMillis())), null);
        }
        this.g = SystemClock.elapsedRealtime();
        this.d.mo16dispatch(bw4.a, new idf(this, 2));
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((zp) it.next()).c();
        }
    }

    public final boolean c() {
        return this.k && this.l;
    }
}
