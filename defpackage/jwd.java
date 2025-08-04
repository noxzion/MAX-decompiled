package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jwd extends l5e implements i26 {
    public gvd X;
    public int Y;
    public final /* synthetic */ lwd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jwd(lwd lwdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = lwdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jwd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jwd(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        gvd gvdVar;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        lwd lwdVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            Long l = (Long) lwdVar.f.get();
            kvd kvdVar = (kvd) lwdVar.b.getValue();
            long jLongValue = l.longValue();
            this.Y = 1;
            obj = kvd.d(kvdVar, null, jLongValue, this, 5);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gvdVar = this.X;
                wx3.H(obj);
                lwdVar.f.updateAndGet(new iwd(gvdVar, 0));
                grd grdVar = lwdVar.d;
                grdVar.m(null, o23.i0((Collection) grdVar.getValue(), (List) obj));
                return jue.a;
            }
            wx3.H(obj);
        }
        gvd gvdVar2 = (gvd) obj;
        phd phdVarC = ((lud) lwdVar.a.getValue()).c(gvdVar2.a);
        this.X = gvdVar2;
        this.Y = 2;
        Object objD = e07.d(phdVarC, this);
        if (objD == pu3Var) {
            return pu3Var;
        }
        obj = objD;
        gvdVar = gvdVar2;
        lwdVar.f.updateAndGet(new iwd(gvdVar, 0));
        grd grdVar2 = lwdVar.d;
        grdVar2.m(null, o23.i0((Collection) grdVar2.getValue(), (List) obj));
        return jue.a;
    }
}
