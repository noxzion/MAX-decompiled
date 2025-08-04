package defpackage;

import com.facebook.imagepipeline.producers.DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class vh4 implements y4b {
    public final /* synthetic */ int a;
    public final o3e b;
    public final m54 c;
    public final y4b d;

    public /* synthetic */ vh4(o3e o3eVar, m54 m54Var, y4b y4bVar, int i) {
        this.a = i;
        this.b = o3eVar;
        this.c = m54Var;
        this.d = y4bVar;
    }

    public static Map c(wz6 wz6Var, z4b z4bVar, boolean z, int i) {
        if (wz6Var.i(z4bVar, "DiskCacheProducer")) {
            return z ? at6.b("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i)) : at6.a("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        switch (this.a) {
            case 0:
                ji0 ji0Var = (ji0) z4bVar;
                tr6 tr6Var = ji0Var.a;
                if (!tr6Var.d(16)) {
                    d(ah0Var, z4bVar);
                    break;
                } else {
                    c5b c5bVar = ji0Var.c;
                    c5bVar.j(z4bVar, "DiskCacheProducer");
                    m54 m54Var = this.c;
                    m54Var.getClass();
                    ngd ngdVarO = m54Var.o(tr6Var.b);
                    zh4 zh4Var = (zh4) this.b.get();
                    ys0 ys0VarM = xie.m(tr6Var, (ys0) zh4Var.d.getValue(), zh4Var.a(), (at6) zh4Var.f.getValue());
                    if (ys0VarM != null) {
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        ys0VarM.b(ngdVarO, atomicBoolean).continueWith(new th4(this, (wz6) c5bVar, z4bVar, ah0Var));
                        ji0Var.a(new uh4(0, atomicBoolean));
                        break;
                    } else {
                        c5bVar.d(z4bVar, "DiskCacheProducer", new DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(tr6Var.a.ordinal()).toString()), null);
                        d(ah0Var, z4bVar);
                        break;
                    }
                }
            default:
                ji0 ji0Var2 = (ji0) z4bVar;
                if (ji0Var2.X.a < 2) {
                    if (ji0Var2.a.d(32)) {
                        ah0Var = new wh4(ah0Var, z4bVar, this.b, this.c);
                    }
                    this.d.a(ah0Var, z4bVar);
                    break;
                } else {
                    ji0Var2.h("disk", "nil-result_write");
                    ah0Var.g(1, null);
                    break;
                }
        }
    }

    public void d(ah0 ah0Var, z4b z4bVar) {
        ji0 ji0Var = (ji0) z4bVar;
        if (ji0Var.X.a < 2) {
            this.d.a(ah0Var, z4bVar);
        } else {
            ji0Var.h("disk", "nil-result_read");
            ah0Var.g(1, null);
        }
    }
}
