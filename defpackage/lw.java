package defpackage;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lw extends l5e implements i26 {
    public int X;
    public final /* synthetic */ mw Y;
    public final /* synthetic */ Collection Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw(mw mwVar, Collection collection, Continuation continuation) {
        super(2, continuation);
        this.Y = mwVar;
        this.Z = collection;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lw) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lw(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            mw mwVar = this.Y;
            b29 b29Var = (b29) ((t97) mwVar.k).getValue();
            this.X = 1;
            nec necVar = b29Var.a;
            Object objU = xs7.U(((n3a) necVar.c()).b(), new gec(necVar, mwVar.a, this.Z, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
