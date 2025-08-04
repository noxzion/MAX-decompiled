package defpackage;

import android.os.CancellationSignal;
import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o9d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t9d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9d(t9d t9dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = t9dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o9d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new o9d(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            t9d t9dVar = this.Y;
            xff xffVar = (xff) t9dVar.B0.getValue();
            long jS = ((lqc) t9dVar.t()).s();
            this.X = 1;
            xffVar.getClass();
            pec pecVarA = pec.a(1, "SELECT * FROM webapp_biometry WHERE user_id = ?");
            pecVarA.j(1, jS);
            obj = r1g.g(xffVar.a, new CancellationSignal(), new vff(xffVar, pecVarA, 0), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return Boolean.valueOf(!((Collection) obj).isEmpty());
    }
}
