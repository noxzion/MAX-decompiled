package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e7a extends l5e implements i26 {
    public int X;
    public final /* synthetic */ h7a Y;
    public final /* synthetic */ i22 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7a(h7a h7aVar, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.Y = h7aVar;
        this.Z = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e7a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e7a(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws NumberFormatException {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            zm9 zm9VarA = this.Y.a();
            this.X = 1;
            obj = zm9VarA.b(this.Z, this);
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
