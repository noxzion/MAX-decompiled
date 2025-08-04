package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;

/* loaded from: classes2.dex */
public final class sxa extends LayerDrawable implements mhe {
    public final Context a;
    public final int b;
    public final int c;

    public sxa(Context context) {
        super(new Drawable[0]);
        this.a = context;
        int iAddLayer = addLayer(new ShapeDrawable(new OvalShape()));
        this.b = iAddLayer;
        int iAddLayer2 = addLayer(new RippleDrawable(ColorStateList.valueOf(-16777216), gq3.b(context, phc.L0), null));
        this.c = iAddLayer2;
        float f = 44;
        setLayerSize(iAddLayer, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        setLayerGravity(iAddLayer, 17);
        float f2 = 24;
        setLayerSize(iAddLayer2, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        setLayerGravity(iAddLayer2, 17);
        onThemeChanged(km4.y0.n(context).g());
    }

    public final void a(int i) {
        Context context = this.a;
        setDrawable(this.c, new RippleDrawable(ColorStateList.valueOf(-16777216), gq3.b(context, i), null));
        onThemeChanged(km4.y0.n(context).g());
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setHotspot(rect.centerX(), rect.centerY());
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        Paint paint = ((ShapeDrawable) getDrawable(this.b)).getPaint();
        s59 s59Var = km4.y0;
        Context context = this.a;
        s59Var.n(context).g().a().o().a.getClass();
        paint.setColor(1543503872);
        RippleDrawable rippleDrawable = (RippleDrawable) getDrawable(this.c);
        rippleDrawable.setColor(ColorStateList.valueOf(s59Var.n(context).g().c().a.b));
        Drawable drawable = rippleDrawable.getDrawable(0);
        s59Var.n(context).g();
        um4.g(drawable, -1);
    }
}
