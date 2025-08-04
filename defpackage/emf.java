package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class emf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kmf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emf(kmf kmfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = kmfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((emf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new emf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            kmf kmfVar = this.Y;
            j02 j02VarV = ez3.V((us0) kmfVar.G0.X);
            bw bwVar = new bw(14, kmfVar);
            this.X = 1;
            if (j02VarV.c(bwVar, this) == pu3Var) {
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
