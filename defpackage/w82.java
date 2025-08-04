package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w82 extends l5e implements i26 {
    public b92 X;
    public int Y;
    public final /* synthetic */ b92 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ i22 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w82(b92 b92Var, long j, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.Z = b92Var;
        this.w0 = j;
        this.x0 = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new w82(this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        b92 b92Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            b92 b92Var2 = this.Z;
            if (b92Var2.I0.get()) {
                ConcurrentHashMap concurrentHashMap = b92Var2.J0;
                long j = this.w0;
                concurrentHashMap.put(new Long(j), new v82(b92Var2, j, this.x0, 0));
                return jueVar;
            }
            udc udcVarE = b92Var2.e();
            this.X = b92Var2;
            this.Y = 1;
            obj = udcVarE.d(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            b92Var = b92Var2;
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b92Var = this.X;
            wx3.H(obj);
        }
        this.X = null;
        this.Y = 2;
        return b92.j(b92Var, (List) obj, false, this) == pu3Var ? pu3Var : jueVar;
    }
}
