package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes2.dex */
public abstract class ih0 extends LinearLayout implements mhe {
    public ih0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        int iX = a24.X(14 * dh4.c().getDisplayMetrics().density);
        setPadding(iX, iX, iX, iX);
        s59 s59Var = km4.y0;
        ax6 ax6Var = new ax6(dh4.c().getDisplayMetrics().density * 2.0f, dh4.c().getDisplayMetrics().density * 24.0f, s59Var.r(this).a().o().d.a);
        ax6Var.h.o1(ax6Var, ax6.j[0], new GradientDrawable(GradientDrawable.Orientation.TL_BR, s59Var.r(this).a().o().a.l));
        setBackground(ax6Var);
    }

    public void onThemeChanged(pda pdaVar) {
        Drawable background = getBackground();
        ax6 ax6Var = background instanceof ax6 ? (ax6) background : null;
        if (ax6Var != null) {
            s59 s59Var = km4.y0;
            int i = s59Var.r(this).a().o().d.a;
            k77[] k77VarArr = ax6.j;
            ax6Var.i.o1(ax6Var, k77VarArr[1], Integer.valueOf(i));
            ax6Var.h.o1(ax6Var, k77VarArr[0], new GradientDrawable(GradientDrawable.Orientation.TL_BR, s59Var.r(this).a().o().a.l));
        }
    }
}
