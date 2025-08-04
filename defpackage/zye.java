package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class zye extends chd implements p27 {
    public za6 J0;

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        xye xyeVar = (xye) pg7Var;
        View view = this.a;
        yye yyeVar = (yye) view;
        yyeVar.setType(xyeVar.b);
        mge mgeVar = xyeVar.c;
        mgeVar.getClass();
        CharSequence charSequenceB = mgeVar.b(view.getContext().getResources());
        if (charSequenceB == null) {
            charSequenceB = "";
        }
        yyeVar.setTitle(charSequenceB);
    }

    @Override // defpackage.chd
    public final void D() {
        this.J0 = null;
    }
}
