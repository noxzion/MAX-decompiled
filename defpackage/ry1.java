package defpackage;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class ry1 extends fre {
    public boolean a = false;
    public final ViewGroup b;

    public ry1(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // defpackage.fre, defpackage.zqe
    public final void b() {
        kaf.b(this.b, false);
    }

    @Override // defpackage.fre, defpackage.zqe
    public final void c(cre creVar) {
        if (!this.a) {
            kaf.b(this.b, false);
        }
        creVar.E(this);
    }

    @Override // defpackage.fre, defpackage.zqe
    public final void f() {
        kaf.b(this.b, true);
    }

    @Override // defpackage.fre, defpackage.zqe
    public final void g(cre creVar) {
        kaf.b(this.b, false);
        this.a = true;
    }
}
