package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bl8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ cl8 Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl8(cl8 cl8Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = cl8Var;
        this.Z = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bl8) n((ii8) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bl8 bl8Var = new bl8(this.Y, this.Z, continuation);
        bl8Var.X = obj;
        return bl8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ii8 ii8Var = (ii8) this.X;
        k77[] k77VarArr = cl8.O0;
        cl8 cl8Var = this.Y;
        i22 i22VarT = cl8Var.t();
        jue jueVar = jue.a;
        if (i22VarT == null) {
            return jueVar;
        }
        if (hhd.f(ii8Var, gi8.a)) {
            qod qodVarN = taf.n(cl8Var, ((n3a) cl8Var.Z).a(), null, new zk8(cl8Var, i22VarT, null), 2);
            cl8Var.G0.o1(cl8Var, cl8.O0[1], qodVarN);
        } else {
            if (!hhd.f(ii8Var, hi8.a)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!this.Z) {
                return jueVar;
            }
            qod qodVarN2 = taf.n(cl8Var, ((n3a) cl8Var.Z).a(), null, new al8(cl8Var, i22VarT, null), 2);
            cl8Var.H0.o1(cl8Var, cl8.O0[2], qodVarN2);
        }
        return jueVar;
    }
}
