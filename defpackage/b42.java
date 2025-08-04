package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b42 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ o42 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b42(int i, o42 o42Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i;
        this.Z = o42Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b42) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b42(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            if (this.Y == f8a.A0) {
                hcd hcdVar = this.Z.f;
                k77[] k77VarArr = o42.x;
                d6b d6bVar = new d6b(new hge(i8a.y2), new hge(i8a.x2), p23.B(new kc3(f8a.E0, new hge(i8a.u2), 3, false), new kc3(f8a.e, new hge(i8a.v2), 2, false)));
                this.X = 1;
                if (hcdVar.a(d6bVar, this) == pu3Var) {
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
