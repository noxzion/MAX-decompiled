package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ila extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pc7 Z;
    public final /* synthetic */ ob7 w0;
    public final /* synthetic */ i26 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ila(pc7 pc7Var, ob7 ob7Var, i26 i26Var, Continuation continuation) {
        super(2, continuation);
        this.Z = pc7Var;
        this.w0 = ob7Var;
        this.x0 = i26Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ila) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ila ilaVar = new ila(this.Z, this.w0, this.x0, continuation);
        ilaVar.Y = obj;
        return ilaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        tb7 tb7Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tb7Var = (tb7) this.Y;
            try {
                wx3.H(obj);
                tb7Var.a();
                return obj;
            } catch (Throwable th) {
                th = th;
                tb7Var.a();
                throw th;
            }
        }
        wx3.H(obj);
        g37 g37Var = (g37) ((ou3) this.Y).getCoroutineContext().get(xhd.c);
        if (g37Var == null) {
            throw new IllegalStateException("when[State] methods should have a parent job".toString());
        }
        hla hlaVar = new hla();
        tb7 tb7Var2 = new tb7(this.Z, this.w0, hlaVar.a, g37Var);
        try {
            i26 i26Var = this.x0;
            this.Y = tb7Var2;
            this.X = 1;
            obj = xs7.U(hlaVar, i26Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            tb7Var = tb7Var2;
            tb7Var.a();
            return obj;
        } catch (Throwable th2) {
            th = th2;
            tb7Var = tb7Var2;
            tb7Var.a();
            throw th;
        }
    }
}
