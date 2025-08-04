package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vk8 extends l5e implements i26 {
    public i22 X;
    public int Y;
    public final /* synthetic */ cl8 Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk8(cl8 cl8Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Z = cl8Var;
        this.w0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vk8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vk8(this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        i22 i22VarT;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        cl8 cl8Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            udd.q(cl8Var.N0, "load members with read status");
            i22VarT = cl8Var.t();
            if (i22VarT == null) {
                return jueVar;
            }
            this.X = i22VarT;
            this.Y = 1;
            if (cl8.r(cl8Var, i22VarT, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                cl8.q(cl8Var);
                return jueVar;
            }
            i22VarT = this.X;
            wx3.H(obj);
        }
        if (!this.w0) {
            return jueVar;
        }
        this.X = null;
        this.Y = 2;
        if (cl8.s(cl8Var, i22VarT, this) == pu3Var) {
            return pu3Var;
        }
        cl8.q(cl8Var);
        return jueVar;
    }
}
