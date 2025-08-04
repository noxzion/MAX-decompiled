package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class v07 extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(t07 t07Var) {
        Drawable drawableB;
        u07 u07Var = (u07) this.a;
        CharSequence charSequenceA = t07Var.b.a(u07Var.getContext());
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        u07Var.setText(charSequenceA);
        Integer num = t07Var.c;
        if (num != null) {
            drawableB = gq3.b(u07Var.getContext(), num.intValue());
        } else {
            drawableB = null;
        }
        u07Var.setIcon(drawableB);
    }
}
