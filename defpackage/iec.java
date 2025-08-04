package defpackage;

import android.os.CancellationSignal;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class iec extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nec Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iec(nec necVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = necVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((iec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new iec(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        nec necVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            cw8 cw8VarD = necVar.d();
            this.X = 1;
            cw8VarD.getClass();
            pec pecVarA = pec.a(1, "SELECT * FROM messages WHERE id = ?");
            pecVarA.j(1, this.Z);
            obj = r1g.g(cw8VarD.a, new CancellationSignal(), new aw8(cw8VarD, pecVarA, 0), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return (vo8) obj;
            }
            wx3.H(obj);
        }
        jp8 jp8Var = (jp8) obj;
        if (jp8Var == null) {
            return null;
        }
        this.X = 2;
        obj = necVar.h(jp8Var, this);
        if (obj == pu3Var) {
            return pu3Var;
        }
        return (vo8) obj;
    }
}
