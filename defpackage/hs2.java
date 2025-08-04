package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class hs2 extends ccd {
    public String B0 = "";

    @Override // defpackage.ccd, defpackage.ere
    public final void m(ViewGroup viewGroup, View view, View view2, cre creVar, boolean z, k40 k40Var) throws Resources.NotFoundException {
        raa searchView;
        String string = viewGroup.getResources().getString(h2a.q);
        this.B0 = string;
        if (view2 != null && !z && (searchView = ((nea) swb.p(view2, string)).getSearchView()) != null) {
            int i = raa.M0;
            searchView.c(true);
        }
        super.m(viewGroup, view, view2, creVar, z, k40Var);
    }

    @Override // defpackage.ccd
    public final void o() {
        String str = this.B0;
        this.Z.put(str, str);
    }

    @Override // defpackage.ccd
    public final kre p(View view, boolean z) {
        kre kreVar = new kre();
        kreVar.R(new gs2(view, this, z));
        return kreVar;
    }
}
