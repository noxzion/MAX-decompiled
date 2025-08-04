package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ov5 extends l5e implements i26 {
    public Object X;
    public int Y;
    public final /* synthetic */ pv5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov5(pv5 pv5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = pv5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ov5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ov5(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pv5 pv5Var;
        mc9 mc9Var;
        iw5 iw5Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        pv5 pv5Var2 = this.Z;
        if (i == 0) {
            wx3.H(obj);
            b29 b29Var = (b29) dv5.a.getAccessor().c(b29.class);
            Set set = pv5Var2.a;
            this.X = pv5Var2;
            this.Y = 1;
            obj = b29Var.b(set, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            pv5Var = pv5Var2;
        } else {
            if (i != 1) {
                if (i == 2) {
                    mc9Var = (mc9) this.X;
                    wx3.H(obj);
                    iw5Var = (iw5) obj;
                    mc9Var.setValue(iw5Var);
                    return jueVar;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mc9Var = (mc9) this.X;
                wx3.H(obj);
                iw5Var = (iw5) obj;
                mc9Var.setValue(iw5Var);
                return jueVar;
            }
            pv5Var = (pv5) this.X;
            wx3.H(obj);
        }
        pv5Var.o = (List) obj;
        grd grdVar = pv5Var2.m;
        Set set2 = pv5Var2.a;
        int size = set2.size();
        lw5 lw5Var = pv5Var2.b;
        if (size <= 1) {
            vo8 vo8Var = (vo8) o23.X(pv5Var2.o);
            if (vo8Var == null) {
                return jueVar;
            }
            this.X = grdVar;
            this.Y = 3;
            Object objA = lw5Var.a(vo8Var, pv5Var2.d, this);
            if (objA == pu3Var) {
                return pu3Var;
            }
            obj = objA;
            mc9Var = grdVar;
            iw5Var = (iw5) obj;
            mc9Var.setValue(iw5Var);
            return jueVar;
        }
        vo8 vo8Var2 = (vo8) o23.X(pv5Var2.o);
        if (vo8Var2 == null) {
            return jueVar;
        }
        int size2 = set2.size();
        this.X = grdVar;
        this.Y = 2;
        Object objB = lw5Var.b(size2, vo8Var2.x0, this);
        if (objB == pu3Var) {
            return pu3Var;
        }
        obj = objB;
        mc9Var = grdVar;
        iw5Var = (iw5) obj;
        mc9Var.setValue(iw5Var);
        return jueVar;
    }
}
