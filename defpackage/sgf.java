package defpackage;

import android.os.CancellationSignal;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sgf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zgf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sgf(zgf zgfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = zgfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sgf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sgf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            zgf zgfVar = this.Y;
            xff xffVarA = zgf.a(zgfVar);
            this.X = 1;
            xffVarA.getClass();
            pec pecVarA = pec.a(2, "SELECT token FROM webapp_biometry WHERE user_id = ? AND bot_id = ?");
            pecVarA.j(1, zgfVar.a);
            pecVarA.j(2, zgfVar.b);
            obj = r1g.g(xffVarA.a, new CancellationSignal(), new vff(xffVarA, pecVarA, 2), this);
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
