package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xg3 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ bh3 Z;
    public final /* synthetic */ int w0;
    public final /* synthetic */ String x0;
    public final /* synthetic */ bg3 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg3(bh3 bh3Var, int i, String str, bg3 bg3Var, Continuation continuation) {
        super(2, continuation);
        this.Z = bh3Var;
        this.w0 = i;
        this.x0 = str;
        this.y0 = bg3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xg3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xg3 xg3Var = new xg3(this.Z, this.w0, this.x0, this.y0, continuation);
        xg3Var.Y = obj;
        return xg3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
            if (i == 0) {
                wx3.H(obj);
                this.Z.x0 = this.w0;
                bh3 bh3Var = this.Z;
                String str = this.x0;
                bg3 bg3Var = this.y0;
                ((ap3) bh3Var.X.getValue()).a.d(bg3Var.a, str, str);
                pk pkVar = (pk) bh3Var.Y.getValue();
                bm9 bm9Var = new bm9(2, bg3Var.a, null, null, null, null, null, null);
                this.X = 1;
                obj = ((gy9) pkVar).K(bm9Var, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            kccVar = (h6b) obj;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (!(kccVar instanceof kcc)) {
            taf.o(this.Z.A0, new qg3(new hge(cic.h2), false));
        } else {
            Throwable thA = mcc.a(kccVar);
            if (!(thA instanceof CancellationException)) {
                udd.s(this.Z.o, "set_main: failed", thA);
            }
        }
        taf.o(this.Z.A0, pg3.a);
        return jue.a;
    }
}
