package defpackage;

import android.os.CancellationSignal;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vec extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zec Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vec(zec zecVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = zecVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vec(this.Y, this.Z, continuation);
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
            pec pecVarA = pec.a(1, "SELECT * FROM events WHERE id = ?");
            pecVarA.j(1, this.Z);
            obj = r1g.g(dsdVarA.a, new CancellationSignal(), new csd(dsdVarA, pecVarA, 1), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        rqd rqdVar = (rqd) obj;
        if (rqdVar == null) {
            return null;
        }
        long j = rqdVar.a;
        return new on7(rqdVar.b, j, rqdVar.c, rqdVar.d);
    }
}
