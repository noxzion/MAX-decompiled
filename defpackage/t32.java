package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t32 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ o42 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(o42 o42Var, Continuation continuation) {
        super(2, continuation);
        this.Z = o42Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((t32) n((i22) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        t32 t32Var = new t32(this.Z, continuation);
        t32Var.Y = obj;
        return t32Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            i22 i22Var = (i22) this.Y;
            if (i22Var.H() && !i22Var.x()) {
                hcd hcdVar = this.Z.e;
                v03 v03Var = v03.b;
                this.X = 1;
                if (hcdVar.a(v03Var, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
