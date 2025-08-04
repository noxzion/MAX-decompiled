package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g7a extends l5e implements i26 {
    public int X;
    public final /* synthetic */ h7a Y;
    public final /* synthetic */ tf3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7a(h7a h7aVar, tf3 tf3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = h7aVar;
        this.Z = tf3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g7a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g7a(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws NumberFormatException {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            zm9 zm9VarA = this.Y.a();
            this.X = 1;
            obj = zm9VarA.c(this.Z, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
