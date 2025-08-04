package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ymf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ anf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ymf(anf anfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = anfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ymf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ymf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        anf anfVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            xff xffVar = (xff) anfVar.Y.getValue();
            this.X = 1;
            xffVar.getClass();
            if (r1g.h(xffVar.a, new uff(xffVar, anfVar.b, anfVar.c), this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        k77[] k77VarArr = anf.D0;
        anfVar.q();
        return jue.a;
    }
}
