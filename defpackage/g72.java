package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g72 extends l5e implements i26 {
    public AtomicLong X;
    public int Y;
    public final /* synthetic */ n72 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g72(n72 n72Var, Continuation continuation) {
        super(2, continuation);
        this.Z = n72Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g72) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g72(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        AtomicLong atomicLong;
        Object l;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        n72 n72Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            i22 i22VarP = n72Var.p();
            if (i22VarP == null) {
                return jueVar;
            }
            atomicLong = n72Var.l;
            x8c x8cVar = (x8c) n72Var.x.getValue();
            this.X = atomicLong;
            this.Y = 1;
            bv2 bv2Var = (bv2) x8cVar.a.getValue();
            z52 z52Var = z52.b;
            t52 t52VarL = ((aw2) bv2Var).l();
            long j = i22VarP.a;
            t52VarL.c(j, z52Var);
            i22 i22VarF = ((aw2) ((bv2) x8cVar.a.getValue())).f(j, new u1c(2));
            if (i22VarF == null) {
                l = new Long(0L);
            } else {
                ((tt0) x8cVar.c.getValue()).c(new mw2(hr1.o(j), false, false, null, null, 124));
                l = new Long(((gy9) ((pk) x8cVar.b.getValue())).m(j, i22VarF.b.a, null, "", null));
            }
            if (l == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AtomicLong atomicLong2 = this.X;
            wx3.H(obj);
            atomicLong = atomicLong2;
            l = obj;
        }
        atomicLong.set(((Number) l).longValue());
        hcd hcdVar = n72Var.d;
        e9b e9bVar = new e9b(new hge(i8a.W), new Integer(phc.m));
        this.X = null;
        this.Y = 2;
        return hcdVar.a(e9bVar, this) == pu3Var ? pu3Var : jueVar;
    }
}
