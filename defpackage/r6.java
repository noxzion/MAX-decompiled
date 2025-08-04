package defpackage;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public final class r6 extends w9b {
    public r6(Context context) {
        super(new n7d(context, null));
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        ((n7d) this.a).setModelItem(((b7) pg7Var).b);
    }

    @Override // defpackage.chd
    public final void D() {
        View view = this.a;
        ((n7d) view).setOnClickListener(null);
        ((n7d) view).setOnSwitchListener(null);
    }
}
