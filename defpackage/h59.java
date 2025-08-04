package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h59 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ ou3 Z;
    public final /* synthetic */ r59 w0;
    public long[] x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h59(Object obj, Continuation continuation, ou3 ou3Var, r59 r59Var) {
        super(2, continuation);
        this.Y = obj;
        this.Z = ou3Var;
        this.w0 = r59Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h59) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h59(this.Y, continuation, this.Z, this.w0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        long[] jArr;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            List list = (List) this.Y;
            n1g.k(this.Z);
            long[] jArrT0 = o23.t0(list);
            this.x0 = jArrT0;
            this.X = 1;
            r59 r59Var = this.w0;
            r59Var.getClass();
            Object objF = n1g.f(new q59(r59Var, null, jArrT0), this);
            if (objF == pu3Var) {
                return pu3Var;
            }
            obj = objF;
            jArr = jArrT0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jArr = this.x0;
            wx3.H(obj);
        }
        return new wia(jArr, obj);
    }
}
