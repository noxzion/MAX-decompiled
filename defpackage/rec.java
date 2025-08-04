package defpackage;

import android.os.CancellationSignal;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rec extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zec Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rec(zec zecVar, Continuation continuation) {
        super(2, continuation);
        this.Y = zecVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rec(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            dsd dsdVarA = this.Y.a();
            this.X = 1;
            dsdVarA.getClass();
            pec pecVarA = pec.a(0, "SELECT COUNT(*) FROM events");
            obj = r1g.g(dsdVarA.a, new CancellationSignal(), new csd(dsdVarA, pecVarA, 0), this);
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
