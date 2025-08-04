package defpackage;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class jr5 extends chd {
    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        xye xyeVar = (xye) pg7Var;
        wye wyeVar = wye.a;
        wye wyeVar2 = xyeVar.b;
        View view = this.a;
        if (wyeVar2 == wyeVar) {
            ((TextView) view).setEnabled(false);
        }
        mge mgeVar = xyeVar.c;
        mgeVar.getClass();
        ((TextView) view).setText(mgeVar.b(view.getContext().getResources()));
    }
}
