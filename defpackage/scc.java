package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes2.dex */
public final /* synthetic */ class scc implements j26, tn1 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ scc(vj4 vj4Var, y4e y4eVar, kje kjeVar, nb0 nb0Var, z90 z90Var) {
        this.a = vj4Var;
        this.b = y4eVar;
        this.c = kjeVar;
        this.o = nb0Var;
        this.X = z90Var;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        return ((ms9) obj).h(new bd4((u16) this.a, (ge0) this.c, (i26) this.o, (qmc) this.X, (u16) this.b));
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        Surface surface;
        vj4 vj4Var = (vj4) this.a;
        y4e y4eVar = (y4e) this.b;
        kje kjeVar = (kje) this.c;
        nb0 nb0Var = (nb0) this.o;
        z90 z90Var = (z90) this.X;
        vj4Var.getClass();
        zq4 zq4Var = y4eVar.c;
        kb0 kb0VarB = t2f.b(z90Var, zq4Var, nb0Var);
        mb0 mb0Var = z90Var.a;
        Size size = y4eVar.b;
        Range range = y4eVar.d;
        g90 g90Var = kb0VarB.c;
        ib0 ib0Var = (ib0) (g90Var != null ? new h2d(kb0VarB.a, kjeVar, mb0Var, size, g90Var, zq4Var, range) : new p3f(kb0VarB.a, kjeVar, mb0Var, size, zq4Var, range)).get();
        try {
            hs1 hs1Var = (hs1) vj4Var.e;
            Executor executor = (Executor) vj4Var.c;
            hs1Var.getClass();
            xx4 xx4Var = new xx4(executor, ib0Var);
            vj4Var.f = xx4Var;
            ex4 ex4Var = xx4Var.f;
            if (ex4Var instanceof wx4) {
                wx4 wx4Var = (wx4) ex4Var;
                Executor executor2 = (Executor) vj4Var.d;
                cwe cweVar = new cwe(vj4Var, sn1Var, y4eVar, 2);
                synchronized (wx4Var.a) {
                    wx4Var.o = cweVar;
                    executor2.getClass();
                    wx4Var.X = executor2;
                    surface = wx4Var.b;
                }
                if (surface != null) {
                    try {
                        ((ryc) executor2).execute(new ii4(cweVar, 17, surface));
                    } catch (RejectedExecutionException unused) {
                        String str = wx4Var.Y.a;
                    }
                }
            } else {
                sn1Var.d(new AssertionError("The EncoderInput of video isn't a SurfaceInput."));
            }
        } catch (InvalidConfigException e) {
            sn1Var.d(e);
        }
        return "ConfigureVideoEncoderFuture " + vj4Var;
    }

    public /* synthetic */ scc(u16 u16Var, ge0 ge0Var, i26 i26Var, qmc qmcVar, u16 u16Var2) {
        this.a = u16Var;
        this.c = ge0Var;
        this.o = i26Var;
        this.X = qmcVar;
        this.b = u16Var2;
    }
}
