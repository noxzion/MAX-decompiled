package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class rh9 implements y4b {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;
    public final Object d;

    public rh9(y4b y4bVar, mxa mxaVar, Executor executor) {
        y4bVar.getClass();
        this.b = y4bVar;
        this.c = mxaVar;
        executor.getClass();
        this.d = executor;
    }

    public static void e(kl8 kl8Var, int i, ah0 ah0Var) throws Throwable {
        ax4 ax4Var;
        t54 t54VarO0 = e13.o0(kl8Var.n());
        ax4 ax4Var2 = null;
        try {
            ax4Var = new ax4(t54VarO0);
        } catch (Throwable th) {
            th = th;
        }
        try {
            ax4Var.S();
            ah0Var.g(i, ax4Var);
            ax4.d(ax4Var);
            e13.S(t54VarO0);
        } catch (Throwable th2) {
            th = th2;
            ax4Var2 = ax4Var;
            ax4.d(ax4Var2);
            e13.S(t54VarO0);
            throw th;
        }
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        switch (this.a) {
            case 0:
                ((ji0) z4bVar).c.j(z4bVar, "NetworkFetchProducer");
                bm3 bm3Var = (bm3) this.d;
                zb5 zb5VarG = bm3Var.g(ah0Var, z4bVar);
                bm3Var.i(zb5VarG, new afc(this, zb5VarG, false));
                break;
            default:
                c5b c5bVar = ((ji0) z4bVar).c;
                k1b k1bVar = ((ji0) z4bVar).a.q;
                k1bVar.getClass();
                ((y4b) this.b).a(new u9(new l1b(this, ah0Var, c5bVar, k1bVar, z4bVar), 1), z4bVar);
                break;
        }
    }

    public void c(kl8 kl8Var, zb5 zb5Var) throws Throwable {
        int i = kl8Var.c;
        c5b c5bVarA = zb5Var.a();
        z4b z4bVar = zb5Var.b;
        HashMap mapK = !c5bVarA.i(z4bVar, "NetworkFetchProducer") ? null : ((bm3) this.d).k(zb5Var, i);
        c5b c5bVarA2 = zb5Var.a();
        c5bVarA2.a(z4bVar, "NetworkFetchProducer", mapK);
        c5bVarA2.e(z4bVar, "NetworkFetchProducer", true);
        ((ji0) z4bVar).h("network", "default");
        e(kl8Var, 1, zb5Var.a);
    }

    public void d(kl8 kl8Var, zb5 zb5Var) throws Throwable {
        ji0 ji0Var = (ji0) zb5Var.b;
        if (ji0Var.A0.o == null || !ji0Var.f()) {
            return;
        }
        ((bm3) this.d).getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - zb5Var.c >= 100) {
            zb5Var.c = jUptimeMillis;
            zb5Var.a().b(zb5Var.b);
            e(kl8Var, 0, zb5Var.a);
        }
    }

    public rh9(qe4 qe4Var, w66 w66Var, bm3 bm3Var) {
        this.b = qe4Var;
        this.c = w66Var;
        this.d = bm3Var;
    }
}
