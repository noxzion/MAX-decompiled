package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zy0 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ bz0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy0(bz0 bz0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = bz0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zy0 zy0Var = (zy0) n((kb) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zy0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zy0 zy0Var = new zy0(this.Y, continuation);
        zy0Var.X = obj;
        return zy0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kb kbVar = (kb) this.X;
        bz0 bz0Var = this.Y;
        bz0Var.getClass();
        uh1 uh1Var = null;
        if (kbVar instanceof ya) {
            ya yaVar = (ya) kbVar;
            if (!yaVar.a) {
                uh1Var = wh1.w;
            } else if (!yaVar.b) {
                uh1Var = wh1.v;
            }
        } else if (kbVar instanceof ab) {
            ab abVar = (ab) kbVar;
            if (!abVar.a) {
                uh1Var = wh1.u;
            } else if (!abVar.b) {
                uh1Var = wh1.t;
            }
        } else if (kbVar instanceof eb) {
            eb ebVar = (eb) kbVar;
            if (!ebVar.a) {
                uh1Var = wh1.s;
            } else if (!ebVar.b) {
                uh1Var = wh1.r;
            }
        } else if (kbVar instanceof db) {
            db dbVar = (db) kbVar;
            dbVar.getClass();
            if (!dbVar.a) {
                uh1Var = wh1.x;
            }
        } else if (kbVar instanceof ib) {
            ib ibVar = (ib) kbVar;
            ibVar.getClass();
            uh1Var = ibVar.a ? wh1.A : wh1.B;
        }
        if (uh1Var != null) {
            taf.o(bz0Var.x0, uh1Var);
        }
        return jue.a;
    }
}
