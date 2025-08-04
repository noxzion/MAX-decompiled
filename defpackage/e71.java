package defpackage;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class e71 extends taf {
    public final t97 X;
    public final t97 Y = ez3.O(3, new c6(21, this));
    public final grd Z;
    public final t97 b;
    public final nxc c;
    public final we1 o;
    public final grd w0;
    public final grd x0;
    public final grd y0;
    public final grd z0;

    public e71(t97 t97Var, t97 t97Var2, nxc nxcVar, we1 we1Var) {
        this.b = t97Var2;
        this.c = nxcVar;
        this.o = we1Var;
        this.X = t97Var;
        grd grdVarA = hrd.a(new c71());
        this.Z = grdVarA;
        this.w0 = grdVarA;
        grd grdVarA2 = hrd.a(new sp1(hw4.a, false, false));
        this.x0 = grdVarA2;
        this.y0 = grdVarA2;
        grd grdVarA3 = hrd.a(Boolean.FALSE);
        this.z0 = grdVarA3;
        ez3.N(new ck5(grdVarA3, new b71(this, null), 5), this.a);
    }

    public final void q(long j, wg6 wg6Var) {
        grd grdVar;
        Object value;
        c71 c71Var;
        LinkedHashMap linkedHashMap;
        do {
            grdVar = this.Z;
            value = grdVar.getValue();
            c71Var = (c71) value;
            linkedHashMap = new LinkedHashMap(c71Var.b);
            if (linkedHashMap.containsKey(Long.valueOf(j))) {
            }
        } while (!grdVar.b(value, new c71(linkedHashMap, c71Var.a)));
    }
}
