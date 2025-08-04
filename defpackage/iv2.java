package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class iv2 extends l5e implements i26 {
    public mc9 X;
    public int Y;
    public final /* synthetic */ mc9 Z;
    public final /* synthetic */ kv2 w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv2(grd grdVar, Continuation continuation, kv2 kv2Var, long j) {
        super(2, continuation);
        this.Z = grdVar;
        this.w0 = kv2Var;
        this.x0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((iv2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new iv2((grd) this.Z, continuation, this.w0, this.x0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        mc9 mc9Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        long j = this.x0;
        kv2 kv2Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            mc9 mc9Var2 = this.Z;
            this.X = mc9Var2;
            this.Y = 1;
            Comparable comparableD = kv2.d(kv2Var, j, this);
            if (comparableD == pu3Var) {
                return pu3Var;
            }
            obj = comparableD;
            mc9Var = mc9Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mc9Var = this.X;
            wx3.H(obj);
        }
        i22 i22Var = (i22) obj;
        i22 i22Var2 = null;
        if (i22Var == null) {
            ((gy9) ((pk) ((t97) kv2Var.b).getValue())).j(j);
            i22Var = null;
        }
        if (i22Var != null) {
            ((mc9) ((ConcurrentHashMap) kv2Var.Y).computeIfAbsent(new Long(i22Var.a), new jv2(new ty0(3, i22Var)))).setValue(i22Var);
            i22Var2 = i22Var;
        }
        mc9Var.setValue(i22Var2);
        return jue.a;
    }
}
