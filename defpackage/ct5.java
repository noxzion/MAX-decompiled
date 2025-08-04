package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ct5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ft5 Z;
    public final /* synthetic */ t97 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct5(ft5 ft5Var, t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ft5Var;
        this.w0 = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ct5) n((List) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ct5 ct5Var = new ct5(this.Z, this.w0, continuation);
        ct5Var.Y = obj;
        return ct5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        bs bsVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        ft5 ft5Var = this.Z;
        if (i != 0) {
            if (i == 1) {
                wx3.H(obj);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bsVar = (bs) this.Y;
            wx3.H(obj);
            ft5Var.B0.setValue(bsVar);
            return jueVar;
        }
        wx3.H(obj);
        List<ep5> list = (List) this.Y;
        if (list.size() == 1 && hhd.f(((ep5) o23.V(list)).a, "all.chat.folder")) {
            grd grdVar = ft5Var.w0;
            hw4 hw4Var = hw4.a;
            this.X = 1;
            grdVar.m(null, hw4Var);
            return jueVar == pu3Var ? pu3Var : jueVar;
        }
        bs bsVar2 = new bs((Collection) ft5Var.B0.getValue());
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        for (ep5 ep5Var : list) {
            boolean zF = hhd.f(ep5Var.a, "all.chat.folder");
            String str = ep5Var.a;
            if (!zF) {
                if (ep5Var.z0.contains(new Long(ft5Var.b))) {
                    bsVar2.add(str);
                }
            }
            arrayList.add(new xye(ep5Var, hhd.f(str, "all.chat.folder") ? wye.a : wye.b, new lge(((v6a) this.w0.getValue()).a(ep5Var.b, ep5Var.C0, 2, false, 0, true))));
        }
        if (((Set) ft5Var.A0.get()) == null) {
            ft5Var.A0.updateAndGet(new at5(list, 0, ft5Var));
        }
        this.Y = bsVar2;
        this.X = 2;
        ft5Var.w0.m(null, arrayList);
        if (jueVar == pu3Var) {
            return pu3Var;
        }
        bsVar = bsVar2;
        ft5Var.B0.setValue(bsVar);
        return jueVar;
    }
}
