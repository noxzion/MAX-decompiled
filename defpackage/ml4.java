package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class ml4 {
    public static final yac n = new yac(1);
    public final Context a;
    public final vuf b;
    public final jl4 c;
    public final r34 d;
    public final CopyOnWriteArraySet e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public int j;
    public boolean k;
    public List l;
    public ga0 m;

    public ml4(Context context, c04 c04Var, av0 av0Var, nz3 nz3Var, ExecutorService executorService) {
        o64 o64Var = new o64(c04Var);
        gv0 gv0Var = new gv0();
        gv0Var.a = av0Var;
        gv0Var.d = nz3Var;
        p64 p64Var = new p64(gv0Var, executorService);
        this.a = context.getApplicationContext();
        this.b = o64Var;
        this.i = true;
        this.l = Collections.emptyList();
        this.e = new CopyOnWriteArraySet();
        Handler handlerP = oze.p(new fi4(1, this));
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        jl4 jl4Var = new jl4(handlerThread, o64Var, p64Var, handlerP, this.i);
        this.c = jl4Var;
        r34 r34Var = new r34(6, this);
        this.d = r34Var;
        ga0 ga0Var = new ga0(context, r34Var, n);
        this.m = ga0Var;
        int iF = ga0Var.f();
        this.j = iF;
        this.f = 1;
        jl4Var.obtainMessage(1, iF, 0).sendToTarget();
    }

    public final void a() {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((kl4) it.next()).d(this, this.k);
        }
    }

    public final void b(ga0 ga0Var, int i) {
        Object obj = ga0Var.d;
        if (this.j != i) {
            this.j = i;
            this.f++;
            this.c.obtainMessage(3, i, 0).sendToTarget();
        }
        boolean zD = d();
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((kl4) it.next()).b();
        }
        if (zD) {
            a();
        }
    }

    public final void c(boolean z) {
        if (this.i == z) {
            return;
        }
        this.i = z;
        this.f++;
        this.c.obtainMessage(2, z ? 1 : 0, 0).sendToTarget();
        boolean zD = d();
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((kl4) it.next()).getClass();
        }
        if (zD) {
            a();
        }
    }

    public final boolean d() {
        boolean z;
        if (this.i || this.j == 0) {
            z = false;
        } else {
            for (int i = 0; i < this.l.size(); i++) {
                if (((zj4) this.l.get(i)).b == 0) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        boolean z2 = this.k != z;
        this.k = z;
        return z2;
    }
}
