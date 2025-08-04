package defpackage;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class dre implements zqe {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ ere c;

    public dre(ere ereVar, ViewGroup viewGroup, lde ldeVar) {
        this.c = ereVar;
        this.a = viewGroup;
        this.b = ldeVar;
    }

    @Override // defpackage.zqe
    public final void a(cre creVar) {
        this.a.removeCallbacks(this.b);
    }

    @Override // defpackage.zqe
    public final void b() {
    }

    @Override // defpackage.zqe
    public final void c(cre creVar) {
        ere ereVar = this.c;
        ereVar.Y.q();
        ereVar.Y = null;
    }

    @Override // defpackage.zqe
    public final void f() {
    }

    @Override // defpackage.zqe
    public final void g(cre creVar) {
        ere ereVar = this.c;
        ereVar.Y.q();
        ereVar.Y = null;
    }
}
