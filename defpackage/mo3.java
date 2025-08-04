package defpackage;

import android.view.View;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class mo3 extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(lo3 lo3Var) {
        p4a p4aVar = (p4a) this.a;
        lo3Var.getClass();
        p4aVar.setIcon(phc.J0);
        p4aVar.setTitle(new hge(q2a.r));
        p4aVar.setSubtitle(new hge(lo3Var.a));
    }

    public final void G(Integer num, s16 s16Var) {
        View view = this.a;
        if (num != null) {
            p4a p4aVar = (p4a) view;
            p4aVar.x(p4aVar.getContext().getString(num.intValue()), new q6(7, s16Var));
        } else {
            OneMeButton oneMeButton = ((p4a) view).N0;
            oneMeButton.setText((CharSequence) null);
            oneMeButton.setOnClickListener(null);
            oneMeButton.setVisibility(8);
        }
    }
}
