package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final /* synthetic */ class cye implements h73, yx7 {
    public final /* synthetic */ dye a;
    public final /* synthetic */ fwe b;

    public /* synthetic */ cye(dye dyeVar, fwe fweVar) {
        this.a = dyeVar;
        this.b = fweVar;
    }

    @Override // defpackage.h73
    public void b(x63 x63Var) {
        ((Map) this.a.b).remove(this.b);
        x63Var.b();
    }

    @Override // defpackage.yx7
    public void c(ex7 ex7Var) {
        wve wveVar = (wve) ((Map) this.a.b).get(this.b);
        if (wveVar != null) {
            if (ex7Var.h()) {
                return;
            }
            ex7Var.a(wveVar);
        } else {
            if (ex7Var.h()) {
                return;
            }
            ex7Var.b();
        }
    }
}
