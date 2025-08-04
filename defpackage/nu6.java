package defpackage;

import android.os.SystemClock;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nu6 extends l5e implements i26 {
    public long X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ bv6 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu6(bv6 bv6Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = bv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nu6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nu6 nu6Var = new nu6(this.w0, continuation);
        nu6Var.Z = obj;
        return nu6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        long j;
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        bv6 bv6Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Z;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            udd.q(bv6.I0, "prefetch " + bv6Var.B0.get() + ": start load real albums");
            mu6 mu6Var = new mu6(bv6Var, null);
            this.Z = ou3Var2;
            this.X = jElapsedRealtime;
            this.Y = 1;
            Object objF = n1g.f(mu6Var, this);
            if (objF == pu3Var) {
                return pu3Var;
            }
            j = jElapsedRealtime;
            obj = objF;
            ou3Var = ou3Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.X;
            ou3Var = (ou3) this.Z;
            wx3.H(obj);
        }
        List list = (List) obj;
        boolean zA = n1g.A(ou3Var);
        jue jueVar = jue.a;
        if (!zA) {
            return jueVar;
        }
        bv6Var.z0.m(null, new i05(list));
        udd.q(bv6.I0, "prefetch " + bv6Var.B0.get() + ": finish load real albums, time = " + (SystemClock.elapsedRealtime() - j) + "ms");
        return jueVar;
    }
}
