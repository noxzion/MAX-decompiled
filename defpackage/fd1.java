package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.view.View;

/* loaded from: classes.dex */
public final class fd1 extends chd {
    public final nfc J0;

    public fd1(Context context, nfc nfcVar) {
        kh3 kh3Var = new kh3(context, null);
        super(kh3Var);
        this.J0 = nfcVar;
        kh3Var.setCustomTheme(qda.a);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        ad1 ad1Var = (ad1) pg7Var;
        View view = this.a;
        kh3 kh3Var = (kh3) view;
        kh3Var.setId(Long.hashCode(ad1Var.x0));
        String str = ad1Var.b;
        kh3Var.setName(str);
        le1 le1Var = ad1Var.a;
        kh3Var.O(le1Var.a, str, ad1Var.c);
        Integer num = ad1Var.w0;
        kh3Var.setMessage(num != null ? kh3Var.getContext().getString(num.intValue()) : null);
        qda qdaVar = qda.a;
        int i = qda.f.a.b;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(-15263716);
        kh3Var.setBackground(new RippleDrawable(ColorStateList.valueOf(i), shapeDrawable, null));
        F(le1Var, ad1Var.o);
        ((kh3) view).setIconInfo(ad1Var.Y ? Integer.valueOf(n1a.I) : null);
        kh3Var.setCustomTheme(qdaVar);
    }

    public final void F(le1 le1Var, boolean z) {
        View view = this.a;
        ((kh3) view).R(Integer.valueOf(n1a.w0), u0a.o, s0a.X, new x2(this, 13, le1Var));
        if (z) {
            view.setOnClickListener(null);
        } else {
            a24.Z(view, 300L, new ub(this, 4, le1Var));
        }
    }
}
