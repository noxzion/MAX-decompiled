package defpackage;

import android.os.CancellationSignal;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a1d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b1d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1d(b1d b1dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = b1dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a1d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a1d(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            d0d d0dVar = this.Y.a;
            if (d0dVar == null) {
                d0dVar = null;
            }
            in7 in7Var = (in7) d0dVar.w.getValue();
            this.X = 1;
            dsd dsdVarA = in7Var.b().a();
            dsdVarA.getClass();
            pec pecVarA = pec.a(0, "\n            SELECT id FROM events\n            WHERE status = 0 AND isCritical = 1\n        ");
            obj = r1g.g(dsdVarA.a, new CancellationSignal(), new csd(dsdVarA, pecVarA, 3), this);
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
