package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fcf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ k26 Z;
    public final /* synthetic */ View w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcf(k26 k26Var, View view, Continuation continuation) {
        super(2, continuation);
        this.Z = k26Var;
        this.w0 = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fcf) n((pda) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fcf fcfVar = new fcf(this.Z, this.w0, continuation);
        fcfVar.Y = obj;
        return fcfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            pda pdaVar = (pda) this.Y;
            this.X = 1;
            if (this.Z.invoke(this.w0, pdaVar, this) == pu3Var) {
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
