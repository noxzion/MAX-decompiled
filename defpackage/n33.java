package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n33 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ pj5[] Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ AtomicInteger w0;
    public final /* synthetic */ i02 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n33(pj5[] pj5VarArr, int i, AtomicInteger atomicInteger, us0 us0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = pj5VarArr;
        this.Z = i;
        this.w0 = atomicInteger;
        this.x0 = us0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n33) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new n33(this.Y, this.Z, this.w0, (us0) this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        AtomicInteger atomicInteger = this.w0;
        i02 i02Var = this.x0;
        try {
            if (i == 0) {
                wx3.H(obj);
                pj5[] pj5VarArr = this.Y;
                int i2 = this.Z;
                pj5 pj5Var = pj5VarArr[i2];
                m33 m33Var = new m33(i2, 0, i02Var);
                this.X = 1;
                if (pj5Var.c(m33Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                i02Var.i(null);
            }
            return jue.a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                i02Var.i(null);
            }
        }
    }
}
