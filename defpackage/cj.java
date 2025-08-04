package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cj extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gj Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(gj gjVar, Continuation continuation) {
        super(2, continuation);
        this.Z = gjVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cj) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cj cjVar = new cj(this.Z, continuation);
        cjVar.Y = obj;
        return cjVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        Object objK;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        gj gjVar = this.Z;
        try {
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (i == 0) {
            wx3.H(obj);
            pk pkVar = gjVar.a;
            dt dtVar = new dt(10, ((lqc) gjVar.c).g.getLong("user.reactionsLastSync", 0L), 0L, 0L);
            this.X = 1;
            objK = ((gy9) pkVar).K(dtVar, this);
            if (objK == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objK = obj;
        }
        kccVar = (vt) objK;
        if (kccVar instanceof kcc) {
            kccVar = null;
        }
        vt vtVar = (vt) kccVar;
        if (vtVar == null) {
            return jueVar;
        }
        ((lqc) gjVar.c).k("user.reactionsLastSync", Long.valueOf(vtVar.c));
        List list = vtVar.o;
        Map map = vtVar.w0;
        this.X = 2;
        return gj.c(gjVar, list, map, this) == pu3Var ? pu3Var : jueVar;
    }
}
