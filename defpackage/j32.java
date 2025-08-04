package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class j32 extends View implements mhe {
    public final t97 a;
    public final t97 b;

    public j32(Context context) {
        super(context, null);
        final int i = 0;
        t97 t97VarO = ez3.O(3, new s16(this) { // from class: h32
            public final /* synthetic */ j32 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.s16
            public final Object invoke() {
                j32 j32Var = this.b;
                s59 s59Var = km4.y0;
                switch (i) {
                    case 0:
                        Integer numValueOf = Integer.valueOf(s59Var.r(j32Var).h().j);
                        Integer numValueOf2 = Integer.valueOf(a24.X(1 * dh4.c().getDisplayMetrics().density));
                        float f = dh4.c().getDisplayMetrics().density * 12.0f;
                        return swb.M(null, numValueOf, numValueOf2, new float[]{f, f, f, f, f, f, f, f});
                    default:
                        s59Var.r(j32Var);
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1728053248);
                        InsetDrawable insetDrawable = new InsetDrawable(gq3.b(j32Var.getContext(), phc.m), a24.X(4 * dh4.c().getDisplayMetrics().density));
                        js.D(insetDrawable, -1);
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, insetDrawable, j32Var.a.getValue()});
                        layerDrawable.setLayerGravity(0, 17);
                        layerDrawable.setLayerGravity(1, 17);
                        layerDrawable.setLayerGravity(2, 17);
                        int iX = a24.X(28 * dh4.c().getDisplayMetrics().density);
                        layerDrawable.setLayerSize(0, iX, iX);
                        layerDrawable.setLayerSize(1, iX, iX);
                        float f2 = 64;
                        layerDrawable.setLayerSize(2, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                        return layerDrawable;
                }
            }
        });
        this.a = t97VarO;
        final int i2 = 1;
        this.b = ez3.O(3, new s16(this) { // from class: h32
            public final /* synthetic */ j32 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.s16
            public final Object invoke() {
                j32 j32Var = this.b;
                s59 s59Var = km4.y0;
                switch (i2) {
                    case 0:
                        Integer numValueOf = Integer.valueOf(s59Var.r(j32Var).h().j);
                        Integer numValueOf2 = Integer.valueOf(a24.X(1 * dh4.c().getDisplayMetrics().density));
                        float f = dh4.c().getDisplayMetrics().density * 12.0f;
                        return swb.M(null, numValueOf, numValueOf2, new float[]{f, f, f, f, f, f, f, f});
                    default:
                        s59Var.r(j32Var);
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1728053248);
                        InsetDrawable insetDrawable = new InsetDrawable(gq3.b(j32Var.getContext(), phc.m), a24.X(4 * dh4.c().getDisplayMetrics().density));
                        js.D(insetDrawable, -1);
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, insetDrawable, j32Var.a.getValue()});
                        layerDrawable.setLayerGravity(0, 17);
                        layerDrawable.setLayerGravity(1, 17);
                        layerDrawable.setLayerGravity(2, 17);
                        int iX = a24.X(28 * dh4.c().getDisplayMetrics().density);
                        layerDrawable.setLayerSize(0, iX, iX);
                        layerDrawable.setLayerSize(1, iX, iX);
                        float f2 = 64;
                        layerDrawable.setLayerSize(2, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                        return layerDrawable;
                }
            }
        });
        float f = 64;
        setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        setClipToOutline(true);
        setOutlineProvider(new i32(this, 0));
        setForeground((Drawable) t97VarO.getValue());
    }

    private final LayerDrawable getSelectedIndicatorIcon() {
        return (LayerDrawable) this.b.getValue();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        t97 t97Var = this.a;
        if (t97Var.a()) {
            ((GradientDrawable) t97Var.getValue()).setStroke(a24.X(1 * dh4.c().getDisplayMetrics().density), pdaVar.h().j);
        }
        Paint paint = ((ShapeDrawable) getSelectedIndicatorIcon().getDrawable(0)).getPaint();
        pdaVar.b();
        paint.setColor(-1728053248);
        js.D(getSelectedIndicatorIcon().getDrawable(1), -1);
    }

    public final void setBackgroundPreview(Drawable drawable) {
        setBackground(drawable);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        setForeground(z ? getSelectedIndicatorIcon() : (Drawable) this.a.getValue());
        super.setSelected(z);
    }
}
