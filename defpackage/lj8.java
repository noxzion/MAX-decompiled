package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class lj8 extends taf {
    public final l05 X;
    public final l05 Y;
    public final grd Z;
    public final u16 b;
    public final o94 c;
    public final s16 o;
    public final t0c w0;
    public final grd x0;
    public final t0c y0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [o94] */
    public lj8(u16 u16Var, h9 h9Var, int i) {
        this(u16Var, (i & 2) != 0 ? (o94) ej8.a.getAccessor().c(o94.class) : h9Var, new ib7(24));
    }

    public final void q() {
        this.Z.setValue(null);
    }

    public final boolean r() {
        return this.w0.a.getValue() != null;
    }

    public final void s(List list) {
        taf.o(this.Y, new bj8(list));
    }

    public final void t(long j, boolean z) {
        grd grdVar;
        Object value;
        Set setV0;
        if (!r()) {
            taf.o(this.X, new gj8(j));
            return;
        }
        if (z) {
            do {
                grdVar = this.Z;
                value = grdVar.getValue();
                Set set = (Set) value;
                setV0 = set != null ? o23.v0(set) : new LinkedHashSet();
                if (setV0.contains(Long.valueOf(j))) {
                    setV0.remove(Long.valueOf(j));
                } else {
                    setV0.add(Long.valueOf(j));
                }
            } while (!grdVar.b(value, setV0));
        }
    }

    public final void u(String str) {
        this.x0.setValue(str);
    }

    public lj8(u16 u16Var, o94 o94Var, s16 s16Var) {
        this.b = u16Var;
        this.c = o94Var;
        this.o = s16Var;
        this.X = new l05(0);
        this.Y = new l05(0);
        grd grdVarA = hrd.a(null);
        this.Z = grdVarA;
        this.w0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.x0 = grdVarA2;
        this.y0 = new t0c(grdVarA2);
    }
}
