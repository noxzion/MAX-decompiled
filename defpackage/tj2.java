package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public final class tj2 extends LinearLayout {
    public final vfe a;
    public final vfe b;
    public final on8 c;
    public final on8 o;

    public tj2(Context context) {
        super(context, null);
        vfe vfeVar = new vfe(context);
        this.a = vfeVar;
        vfe vfeVar2 = new vfe(context);
        this.b = vfeVar2;
        s59 s59Var = km4.y0;
        this.c = new on8(s59Var.r(this).a().c().a.l, s59Var.r(this).a().f().a.l, true, 1, true, true, 384);
        this.o = new on8(s59Var.r(this).a().c().a.l, s59Var.r(this).a().f().a.l, false, 1, true, true, 384);
        setOrientation(1);
        setGravity(16);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388611;
        float f = 16;
        layoutParams.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        addView(vfeVar, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
        layoutParams2.setMarginEnd(a24.X(dh4.c().getDisplayMetrics().density * f));
        layoutParams2.bottomMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
        layoutParams2.gravity = 8388613;
        addView(vfeVar2, layoutParams2);
    }

    public final void setBackgroundPreview(Drawable drawable) {
        setBackground(drawable);
    }
}
