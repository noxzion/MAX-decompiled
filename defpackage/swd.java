package defpackage;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public final class swd extends chd implements ftc {
    public dtc J0;

    public swd(Context context) {
        super(new n7d(context, null));
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        if (pg7Var instanceof ctc) {
            this.J0 = (dtc) pg7Var;
            ((n7d) this.a).setModelItem(((ctc) pg7Var).a);
        }
    }

    @Override // defpackage.ftc
    public final void d(u16 u16Var) {
        View view = this.a;
        if (u16Var != null) {
            a24.Z(view, 300L, new p7d(this, 9, u16Var));
        } else {
            ((n7d) view).setOnClickListener(null);
        }
    }
}
