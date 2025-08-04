package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class nx8 extends taf {
    public final t0c X;
    public final grd Y;
    public final t0c Z;
    public final grd b;
    public final t0c c;
    public final grd o;
    public final l05 w0;
    public final l05 x0;

    public nx8() {
        grd grdVarA = hrd.a(Boolean.FALSE);
        this.b = grdVarA;
        this.c = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.o = grdVarA2;
        this.X = new t0c(grdVarA2);
        grd grdVarA3 = hrd.a(null);
        this.Y = grdVarA3;
        this.Z = new t0c(grdVarA3);
        this.w0 = new l05(0);
        this.x0 = new l05(0);
    }

    public final void q(wia wiaVar) {
        grd grdVar;
        Object value;
        do {
            grdVar = this.o;
            value = grdVar.getValue();
        } while (!grdVar.b(value, wiaVar == null ? null : new fg6(((Number) wiaVar.a).longValue(), (List) wiaVar.b)));
    }
}
