package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zi2 extends l5e implements i26 {
    public rj5 X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ fj2 w0;
    public final /* synthetic */ Set x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi2(fj2 fj2Var, Set set, Continuation continuation) {
        super(2, continuation);
        this.w0 = fj2Var;
        this.x0 = set;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zi2) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zi2 zi2Var = new zi2(this.w0, this.x0, continuation);
        zi2Var.Z = obj;
        return zi2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [rj5] */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        rj5 rj5Var;
        rj5 rj5Var2;
        pu3 pu3Var = pu3.a;
        ?? r1 = this.Y;
        try {
            try {
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable unused) {
        }
        if (r1 == 0) {
            wx3.H(obj);
            rj5Var = (rj5) this.Z;
            fj2 fj2Var = this.w0;
            Set set = this.x0;
            eb5 eb5Var = (eb5) fj2Var.c.getValue();
            List listS0 = o23.s0(set);
            this.Z = rj5Var;
            this.X = rj5Var;
            this.Y = 1;
            obj = eb5Var.b(listS0, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            rj5Var2 = rj5Var;
        } else {
            if (r1 != 1) {
                if (r1 == 2) {
                    wx3.H(obj);
                } else {
                    if (r1 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            }
            rj5Var = this.X;
            rj5Var2 = (rj5) this.Z;
            try {
                wx3.H(obj);
            } catch (Throwable unused2) {
                r1 = rj5Var2;
                hw4 hw4Var = hw4.a;
                this.Z = null;
                this.X = null;
                this.Y = 3;
                if (r1.a(hw4Var, this) == pu3Var) {
                    return pu3Var;
                }
                return jue.a;
            }
        }
        this.Z = rj5Var2;
        this.X = null;
        this.Y = 2;
        if (rj5Var.a(obj, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
