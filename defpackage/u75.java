package defpackage;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u75 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ v75 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u75(v75 v75Var, Continuation continuation) {
        super(2, continuation);
        this.Y = v75Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ((u75) n((ou3) obj, (Continuation) obj2)).o(jue.a);
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new u75(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = v75.i;
            v75 v75Var = this.Y;
            t0c t0cVar = v75Var.b().X;
            bw bwVar = new bw(6, v75Var);
            this.X = 1;
            if (t0cVar.a.c(bwVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        throw new KotlinNothingValueException();
    }
}
