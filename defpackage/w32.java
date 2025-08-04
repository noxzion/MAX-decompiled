package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w32 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ o42 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w32(o42 o42Var, Continuation continuation) {
        super(2, continuation);
        this.Y = o42Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w32) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new w32(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            o42 o42Var = this.Y;
            hcd hcdVar = o42Var.f;
            k77[] k77VarArr = o42.x;
            lg7 lg7VarC = hwf.c();
            sz1 sz1Var = (sz1) o42Var.i.getValue();
            if ((sz1Var != null ? sz1Var.b : null) == rz1.c) {
                lg7VarC.add(new pq3(f8a.A0, new hge(i8a.N1), Integer.valueOf(j9a.J), Integer.valueOf(phc.N1), Integer.valueOf(j9a.F)));
            }
            e6b e6bVar = new e6b(hwf.a(lg7VarC));
            this.X = 1;
            if (hcdVar.a(e6bVar, this) == pu3Var) {
                return pu3Var;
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
