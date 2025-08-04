package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pv extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fw Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(fw fwVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = fwVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pv) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pv(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        Object obj2;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        long j = this.Z;
        fw fwVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            o8c o8cVar = fwVar.k;
            this.X = 1;
            obj = fw.b(fwVar, o8cVar, j, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        if (((Number) obj).intValue() >= 0) {
            grd grdVar = fwVar.C;
            tu tuVar = new tu(j, true);
            do {
                value = grdVar.getValue();
                uu uuVar = (uu) value;
                obj2 = uuVar instanceof ru ? (ru) uuVar : null;
                if (obj2 == null) {
                    obj2 = tuVar;
                }
            } while (!grdVar.b(value, obj2));
        }
        return jue.a;
    }
}
