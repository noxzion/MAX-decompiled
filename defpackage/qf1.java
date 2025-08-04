package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class qf1 extends taf {
    public final grd A0;
    public final t0c B0;
    public final t0c C0;
    public final l05 D0;
    public final t97 X;
    public final t97 Y;
    public final grd Z;
    public final String b;
    public final boolean c;
    public final List o;
    public final grd w0;
    public final t0c x0;
    public final grd y0;
    public final t0c z0;

    public qf1(String str, boolean z, List list) {
        bh1 bh1Var = bh1.a;
        r7e r7eVarD = bh1Var.getAccessor().d(w6a.class);
        r7e r7eVarD2 = bh1Var.getAccessor().d(iq1.class);
        this.b = str;
        this.c = z;
        this.o = list;
        this.X = r7eVarD;
        this.Y = r7eVarD2;
        grd grdVarA = hrd.a(new of1(null, gz6.a, null));
        this.Z = grdVarA;
        grd grdVarA2 = hrd.a(new hge(r1a.n0));
        this.w0 = grdVarA2;
        this.x0 = new t0c(grdVarA2);
        grd grdVarA3 = hrd.a(r());
        this.y0 = grdVarA3;
        this.z0 = new t0c(grdVarA3);
        grd grdVarA4 = hrd.a(hw4.a);
        this.A0 = grdVarA4;
        this.B0 = new t0c(grdVarA4);
        uv uvVar = new uv(grdVarA, 21);
        Boolean bool = Boolean.FALSE;
        this.C0 = ez3.d0(uvVar, this.a, ucd.a, bool);
        this.D0 = new l05(0);
    }

    public static ArrayList q(boolean z) {
        List listB;
        if (z) {
            uxb.b.getClass();
            listB = p23.B(uxb.w0, uxb.x0, uxb.y0, uxb.z0, uxb.A0, uxb.B0);
        } else {
            uxb.b.getClass();
            listB = p23.B(uxb.c, uxb.o, uxb.X, uxb.Y, uxb.Z, uxb.B0);
        }
        ArrayList arrayList = new ArrayList(q23.H(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(hwf.u((uxb) it.next(), false));
        }
        return arrayList;
    }

    public final List r() {
        Integer num = ((of1) this.Z.getValue()).a;
        boolean z = false;
        boolean z2 = num == null;
        oxb oxbVar = z2 ? oxb.b : oxb.a;
        int i = o1a.y0;
        int i2 = o1a.x0;
        int i3 = o1a.w0;
        t97 t97Var = this.X;
        rxb rxbVar = new rxb(i, oxbVar, ((w6a) t97Var.getValue()).j.e("😍"), z2 || (num != null && num.intValue() == i));
        rxb rxbVar2 = new rxb(i2, oxbVar, ((w6a) t97Var.getValue()).j.e("😐"), z2 || (num != null && num.intValue() == i2));
        CharSequence charSequenceE = ((w6a) t97Var.getValue()).j.e("😡");
        if (z2 || (num != null && num.intValue() == i3)) {
            z = true;
        }
        return p23.B(rxbVar, rxbVar2, new rxb(i3, oxbVar, charSequenceE, z));
    }
}
