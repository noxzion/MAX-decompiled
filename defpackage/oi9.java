package defpackage;

import android.net.Uri;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class oi9 extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(mi9 mi9Var) {
        OneMeDraweeView oneMeDraweeView = (OneMeDraweeView) this.a;
        oneMeDraweeView.setId(Long.hashCode(mi9Var.a));
        ur6 ur6VarD = ur6.d(Uri.parse(mi9Var.b));
        float f = 64;
        ur6VarD.d = new hbc(0.0f, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), 12);
        tr6 tr6VarA = ur6VarD.a();
        int i = OneMeDraweeView.F0;
        oneMeDraweeView.o(tr6VarA, null);
    }
}
