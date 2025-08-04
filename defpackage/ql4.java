package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.List;

/* loaded from: classes.dex */
public final class ql4 implements kl4 {
    public final Context a;
    public final ml4 b;
    public final boolean c;
    public final Class d;
    public rl4 e;

    public ql4(Context context, ml4 ml4Var, boolean z, Class cls) {
        this.a = context;
        this.b = ml4Var;
        this.c = z;
        this.d = cls;
        ml4Var.e.add(this);
    }

    @Override // defpackage.kl4
    public final void a(ml4 ml4Var) {
        rl4 rl4Var = this.e;
        if (rl4Var != null) {
            rl4.a(rl4Var, ml4Var.l);
        }
    }

    @Override // defpackage.kl4
    public final void b() {
        boolean z = this.b.k;
    }

    @Override // defpackage.kl4
    public final void c() {
        rl4 rl4Var = this.e;
        if (rl4Var != null) {
            rl4Var.c();
        }
    }

    @Override // defpackage.kl4
    public final void d(ml4 ml4Var, boolean z) {
        if (z || ml4Var.i) {
            return;
        }
        rl4 rl4Var = this.e;
        if (rl4Var == null || rl4Var.w0) {
            List list = ml4Var.l;
            for (int i = 0; i < list.size(); i++) {
                if (((zj4) list.get(i)).b == 0) {
                    g();
                    return;
                }
            }
        }
    }

    @Override // defpackage.kl4
    public final void e(zj4 zj4Var, Exception exc) {
        rl4 rl4Var = this.e;
        if (rl4Var != null) {
            rl4Var.getClass();
        }
        rl4 rl4Var2 = this.e;
        if ((rl4Var2 == null || rl4Var2.w0) && rl4.b(zj4Var.b)) {
            ez3.j0("DownloadService wasn't running. Restarting.");
            g();
        }
    }

    @Override // defpackage.kl4
    public final void f(ml4 ml4Var, zj4 zj4Var) {
        rl4 rl4Var = this.e;
        if (rl4Var != null) {
            rl4Var.getClass();
        }
    }

    public final void g() {
        boolean z = this.c;
        Class cls = this.d;
        Context context = this.a;
        if (!z) {
            try {
                context.startService(new Intent(context, (Class<?>) cls).setAction("androidx.media3.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused) {
                ez3.j0("Failed to restart (process is idle)");
            }
        } else {
            try {
                Intent action = new Intent(context, (Class<?>) cls).setAction("androidx.media3.exoplayer.downloadService.action.RESTART");
                if (oze.a >= 26) {
                    context.startForegroundService(action);
                } else {
                    context.startService(action);
                }
            } catch (IllegalStateException unused2) {
                ez3.j0("Failed to restart (foreground launch restriction)");
            }
        }
    }
}
