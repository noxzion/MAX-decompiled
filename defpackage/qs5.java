package defpackage;

import androidx.recyclerview.widget.b;
import java.util.List;
import one.me.sdk.arch.Widget;

/* loaded from: classes.dex */
public final class qs5 extends lx3 {
    public static final oa2 E0 = new oa2();
    public final rr3 A0;
    public final b B0;
    public final ps5 C0;
    public List D0;

    public qs5(rr3 rr3Var, b bVar, ps5 ps5Var) {
        super(rr3Var, 0);
        this.A0 = rr3Var;
        this.B0 = bVar;
        this.C0 = ps5Var;
        this.D0 = hw4.a;
    }

    @Override // defpackage.lx3
    public final void E(sgc sgcVar, int i) {
        if (sgcVar.n()) {
            return;
        }
        Widget widgetT = this.C0.t(((dr5) this.D0.get(i)).a, this.B0);
        widgetT.setTargetController(this.A0);
        widgetT.setRetainViewMode(qr3.b);
        sgcVar.R(new vgc(widgetT, null, null, null, false, -1));
    }

    public final void M(List list) {
        if (this.D0.isEmpty() && (!list.isEmpty())) {
            this.D0 = list;
            p(0, list.size());
        } else {
            ug4 ug4VarE = iu7.e(new l61(2, this.D0, list));
            this.D0 = list;
            ug4VarE.a(new c9(0, this));
        }
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.D0.size();
    }

    @Override // defpackage.lx3, defpackage.f6c
    public final long k(int i) {
        dr5 dr5Var = (dr5) o23.Y(i, this.D0);
        return (dr5Var != null ? dr5Var.a : null) != null ? r0.hashCode() : 0;
    }
}
