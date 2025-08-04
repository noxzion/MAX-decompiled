package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class gs2 implements zqe {
    public final /* synthetic */ View a;
    public final /* synthetic */ hs2 b;
    public final /* synthetic */ boolean c;

    public gs2(View view, hs2 hs2Var, boolean z) {
        this.a = view;
        this.b = hs2Var;
        this.c = z;
    }

    @Override // defpackage.zqe
    public final void a(cre creVar) {
        View view = this.a;
        if (view == null) {
            return;
        }
        nea neaVar = (nea) swb.p(view, this.b.B0);
        if (this.c) {
            raa searchView = neaVar.getSearchView();
            if (searchView != null) {
                searchView.d();
                return;
            }
            return;
        }
        raa searchView2 = neaVar.getSearchView();
        if (searchView2 != null) {
            searchView2.b();
        }
    }

    @Override // defpackage.zqe
    public final void b() {
    }

    @Override // defpackage.zqe
    public final void c(cre creVar) {
    }

    @Override // defpackage.zqe
    public final void f() {
    }

    @Override // defpackage.zqe
    public final void g(cre creVar) {
    }
}
