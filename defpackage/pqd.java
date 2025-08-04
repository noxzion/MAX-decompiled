package defpackage;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pqd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ zqd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pqd(zqd zqdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = zqdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ((pqd) n((rj5) obj, (Continuation) obj2)).o(jue.a);
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pqd pqdVar = new pqd(this.Z, continuation);
        pqdVar.Y = obj;
        return pqdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            of9 of9Var = new of9(new i7c(), (rj5) this.Y);
            this.X = 1;
            if (this.Z.c(of9Var, this) == pu3Var) {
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
