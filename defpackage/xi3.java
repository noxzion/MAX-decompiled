package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xi3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hj3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi3(hj3 hj3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xi3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xi3(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        hj3 hj3Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ap3 ap3Var = (ap3) hj3Var.o.getValue();
            this.X = 1;
            obj = ap3Var.b(hj3Var.n, this);
            if (obj == pu3Var) {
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
        }
        tf3 tf3Var = (tf3) obj;
        if (tf3Var == null) {
            return jueVar;
        }
        AtomicLong atomicLong = hj3Var.l;
        gy9 gy9Var = (gy9) ((pk) hj3Var.z.getValue());
        atomicLong.set(sce.d(gy9Var.A(), new a9c(((j2b) gy9Var.z()).a.n(), tf3Var.a.c.e), false, 0, 12));
        hcd hcdVar = hj3Var.d;
        e9b e9bVar = new e9b(new hge(i8a.W), new Integer(phc.m));
        this.X = 2;
        return hcdVar.a(e9bVar, this) == pu3Var ? pu3Var : jueVar;
    }
}
