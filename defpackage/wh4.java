package defpackage;

import com.facebook.imagepipeline.producers.DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException;

/* loaded from: classes.dex */
public final class wh4 extends rd4 {
    public final z4b c;
    public final o3e d;
    public final m54 e;

    public wh4(ah0 ah0Var, z4b z4bVar, o3e o3eVar, m54 m54Var) {
        super(ah0Var);
        this.c = z4bVar;
        this.d = o3eVar;
        this.e = m54Var;
    }

    @Override // defpackage.ah0
    public final void h(int i, Object obj) {
        ax4 ax4Var = (ax4) obj;
        z4b z4bVar = this.c;
        ji0 ji0Var = (ji0) z4bVar;
        ji0Var.c.j(z4bVar, "DiskCacheWriteProducer");
        boolean zB = ah0.b(i);
        c5b c5bVar = ji0Var.c;
        ah0 ah0Var = this.b;
        if (!zB && ax4Var != null && (i & 10) == 0) {
            ax4Var.n0();
            if (ax4Var.c != lq6.c) {
                m54 m54Var = this.e;
                m54Var.getClass();
                tr6 tr6Var = ji0Var.a;
                ngd ngdVarO = m54Var.o(tr6Var.b);
                zh4 zh4Var = (zh4) this.d.get();
                ys0 ys0VarM = xie.m(tr6Var, (ys0) zh4Var.d.getValue(), zh4Var.a(), (at6) zh4Var.f.getValue());
                if (ys0VarM != null) {
                    ys0VarM.d(ngdVarO, ax4Var);
                    c5bVar.a(z4bVar, "DiskCacheWriteProducer", null);
                    ah0Var.g(i, ax4Var);
                    return;
                } else {
                    c5bVar.d(z4bVar, "DiskCacheWriteProducer", new DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(tr6Var.a.ordinal()).toString()), null);
                    ah0Var.g(i, ax4Var);
                    return;
                }
            }
        }
        c5bVar.a(z4bVar, "DiskCacheWriteProducer", null);
        ah0Var.g(i, ax4Var);
    }
}
