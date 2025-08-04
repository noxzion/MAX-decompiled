package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;

/* loaded from: classes.dex */
public final class la extends chd {
    public final LayerDrawable J0;
    public final LayerDrawable K0;

    public la(Context context) {
        super(new kh3(context, null));
        Drawable drawableB = gq3.b(context, n1a.t);
        drawableB.setTintList(ColorStateList.valueOf(-13908412));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(439076420);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, drawableB});
        float f = 8;
        layerDrawable.setLayerInset(1, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f));
        this.J0 = layerDrawable;
        Drawable drawableB2 = gq3.b(context, n1a.i0);
        drawableB2.setTintList(ColorStateList.valueOf(-3259817));
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
        shapeDrawable2.getPaint().setColor(701383255);
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{shapeDrawable2, drawableB2});
        layerDrawable2.setLayerInset(1, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        this.K0 = layerDrawable2;
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(aze azeVar) {
        kh3 kh3Var = (kh3) this.a;
        kh3Var.setCustomTheme(qda.a);
        kh3Var.setCallButtonMode(ih3.b);
        kh3Var.setName(azeVar.a.a(kh3Var.getContext()));
        kh3Var.setMessage(null);
        ub0 ub0Var = azeVar.b;
        kh3Var.O(ub0Var.a, ub0Var.b, azeVar.c);
    }
}
