package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ks5 extends l5e implements i26 {
    public xye X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ os5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks5(os5 os5Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = os5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ks5) n((List) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ks5 ks5Var = new ks5(this.w0, continuation);
        ks5Var.Z = obj;
        return ks5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Object objU;
        List<ep5> list;
        xye xyeVar;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        os5 os5Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            List list2 = (List) this.Z;
            xye xyeVar2 = new xye(null, wye.c, new hge(f5a.m));
            v72 v72Var = os5Var.b;
            this.Z = list2;
            this.X = xyeVar2;
            this.Y = 1;
            b92 b92Var = (b92) v72Var;
            b92Var.getClass();
            objU = xs7.U(b92Var.Y, new i82(b92Var, null), this);
            if (objU == pu3Var) {
                return pu3Var;
            }
            list = list2;
            xyeVar = xyeVar2;
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xyeVar = this.X;
            List list3 = (List) this.Z;
            wx3.H(obj);
            list = list3;
            objU = obj;
        }
        Iterable<ep5> iterable = (Iterable) objU;
        ArrayList arrayList = new ArrayList(q23.H(iterable, 10));
        for (ep5 ep5Var : iterable) {
            wye wyeVar = wye.o;
            CharSequence charSequence = ep5Var != null ? ep5Var.b : null;
            if (charSequence == null) {
                charSequence = "";
            }
            arrayList.add(new xye(ep5Var, wyeVar, new lge(charSequence)));
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        for (ep5 ep5Var2 : list) {
            arrayList2.add(new xye(ep5Var2, hhd.f(ep5Var2.a, "all.chat.folder") ? wye.a : wye.b, new lge(((v6a) os5Var.o.getValue()).a(ep5Var2.b, ep5Var2.C0, 2, false, 0, true))));
        }
        arrayList2.add(xyeVar);
        arrayList2.addAll(arrayList);
        grd grdVar = os5Var.X;
        this.Z = null;
        this.X = null;
        this.Y = 2;
        grdVar.m(null, arrayList2);
        return jueVar == pu3Var ? pu3Var : jueVar;
    }
}
