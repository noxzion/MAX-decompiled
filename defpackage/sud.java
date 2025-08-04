package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class sud extends chd {
    public final ShapeDrawable J0;
    public Drawable K0;
    public final int L0;
    public final int M0;
    public final int N0;
    public final int O0;
    public ix1 P0;

    public sud(Context context, ShapeDrawable shapeDrawable, gw2 gw2Var) {
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        float f = 36;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        oneMeDraweeView.setPadding(iX, iX, iX, iX);
        oneMeDraweeView.setLayoutParams(layoutParams);
        ((y66) oneMeDraweeView.getHierarchy()).h(jlc.h);
        super(oneMeDraweeView);
        this.J0 = shapeDrawable;
        this.L0 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        this.M0 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        this.N0 = a24.X(16 * dh4.c().getDisplayMetrics().density);
        this.O0 = a24.X(14 * dh4.c().getDisplayMetrics().density);
        urd.B(new wua(this, context, (Continuation) null), oneMeDraweeView);
        a24.Z(oneMeDraweeView, 300L, new p7d(this, 8, gw2Var));
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        ix1 ix1Var = (ix1) pg7Var;
        this.P0 = ix1Var;
        hud hudVar = ix1Var.b;
        String str = hudVar.c;
        View view = this.a;
        if (str == null || str.length() == 0) {
            Integer num = ix1Var.o;
            if (num != null) {
                ((OneMeDraweeView) view).setImageResource(num.intValue());
            }
        } else {
            ((OneMeDraweeView) view).setImageURI(str);
        }
        G(hudVar.Z);
        F(hudVar.Y);
    }

    public final void F(int i) {
        View view = this.a;
        if (i != 5) {
            ((y66) ((OneMeDraweeView) view).getHierarchy()).k(null);
            return;
        }
        if (this.K0 == null) {
            this.K0 = H();
        }
        ((y66) ((OneMeDraweeView) view).getHierarchy()).k(this.K0);
    }

    public final void G(boolean z) {
        View view = this.a;
        if (z) {
            ((OneMeDraweeView) view).setBackground(this.J0);
        } else {
            ((OneMeDraweeView) view).setBackground(null);
        }
        ix1 ix1Var = this.P0;
        if ((ix1Var != null ? ix1Var.o : null) == null) {
            ((OneMeDraweeView) view).setImageTintList(null);
            return;
        }
        OneMeDraweeView oneMeDraweeView = (OneMeDraweeView) view;
        s59 s59Var = km4.y0;
        oneMeDraweeView.setImageTintList(ColorStateList.valueOf(z ? s59Var.r(view).getIcon().f : s59Var.r(view).getIcon().i));
    }

    public final LayerDrawable H() {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        s59 s59Var = km4.y0;
        View view = this.a;
        js.D(shapeDrawable, s59Var.r(view).b().a.g);
        Drawable drawableB = gq3.b(((OneMeDraweeView) view).getContext(), w5a.a);
        js.D(drawableB, s59Var.r(view).getIcon().h);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, drawableB});
        int i = this.M0;
        layerDrawable.setLayerSize(0, i, i);
        int i2 = this.L0;
        layerDrawable.setLayerSize(1, i2, i2);
        int i3 = this.O0;
        layerDrawable.setLayerInset(0, i3, i3, 0, 0);
        int i4 = this.N0;
        layerDrawable.setLayerInset(1, i4, i4, 0, 0);
        return layerDrawable;
    }
}
