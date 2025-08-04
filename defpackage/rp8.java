package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class rp8 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;

    public rp8(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
    }

    public static xm8 a(rp8 rp8Var, vo8 vo8Var) {
        rp8Var.getClass();
        vo8 vo8Var2 = vo8Var.G0;
        sq8 sq8Var = vo8Var2 != null ? new sq8(vo8Var.E0, vo8Var.F0, a(rp8Var, vo8Var2), vo8Var.H0, vo8Var.I0, vo8Var.N0, vo8Var.O0) : null;
        vo8 vo8Var3 = vo8Var.P0;
        return new xm8(vo8Var, ((di3) rp8Var.a.getValue()).i(vo8Var.Y, true), sq8Var, vo8Var3 != null ? a(rp8Var, vo8Var3) : null, ((n1b) rp8Var.b.getValue()).c(vo8Var), (ir8) rp8Var.c.getValue(), (os8) rp8Var.d.getValue(), (ho2) rp8Var.e.getValue(), 0);
    }

    public final ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(a(this, (vo8) it.next()));
        }
        return arrayList2;
    }
}
