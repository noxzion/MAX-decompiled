package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;

/* loaded from: classes2.dex */
public final class eda extends SwitchCompat implements mhe {
    public final t97 l1;
    public final t97 m1;

    public eda(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l1 = ez3.O(3, new my9(23));
        this.m1 = ez3.O(3, new my9(24));
        setThumbDrawable(f(getThumbStateDrawable()));
        setTrackDrawable(f(getTrackThumbDrawable()));
        setSwitchMinWidth(a24.X(51 * dh4.c().getDisplayMetrics().density));
        setEnforceSwitchWidth(false);
        setSplitTrack(false);
        setShowText(false);
        setBackground(null);
        onThemeChanged(km4.y0.r(this));
    }

    public static StateListDrawable f(f7e f7eVar) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled, R.attr.state_checked}, f7eVar.a);
        stateListDrawable.addState(new int[]{R.attr.state_enabled, -16842912}, f7eVar.b);
        stateListDrawable.addState(new int[]{-16842910, -16842912}, f7eVar.d);
        stateListDrawable.addState(new int[]{-16842910, R.attr.state_checked}, f7eVar.c);
        return stateListDrawable;
    }

    private final f7e getThumbStateDrawable() {
        return (f7e) this.l1.getValue();
    }

    private final f7e getTrackThumbDrawable() {
        return (f7e) this.m1.getValue();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int iX = a24.X((((int) ((getThumbPosition() + 0.2f) * r1)) + 20) * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(((int) ((1 - getThumbPosition()) * 6)) * dh4.c().getDisplayMetrics().density);
        int iP = me4.p(4, dh4.c().getDisplayMetrics().density, getWidth() - iX);
        int i = getThumbDrawable().getBounds().left + iX2;
        int i2 = (i > iP ? iP : i) + iX;
        int height = (getHeight() / 2) - (iX / 2);
        int i3 = iX + height;
        Drawable thumbDrawable = getThumbDrawable();
        if (i <= iP) {
            iP = i;
        }
        thumbDrawable.setBounds(iP, height, i2, i3);
        super.onDraw(canvas);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        GradientDrawable gradientDrawable = getThumbStateDrawable().a;
        pdaVar.getIcon();
        gradientDrawable.setColor(ColorStateList.valueOf(-1));
        getThumbStateDrawable().b.setColor(ColorStateList.valueOf(pdaVar.getIcon().i));
        GradientDrawable gradientDrawable2 = getTrackThumbDrawable().a;
        pdaVar.b().a.getClass();
        gradientDrawable2.setColor(ColorStateList.valueOf(-16745729));
        GradientDrawable gradientDrawable3 = getTrackThumbDrawable().a;
        float f = 2;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        pdaVar.b().a.getClass();
        gradientDrawable3.setStroke(iX, ColorStateList.valueOf(-16745729));
        getTrackThumbDrawable().b.setColor(ColorStateList.valueOf(0));
        getTrackThumbDrawable().b.setStroke(a24.X(f * dh4.c().getDisplayMetrics().density), ColorStateList.valueOf(pdaVar.h().j));
        getTrackThumbDrawable().c.setColor(ColorStateList.valueOf(pdaVar.c().a.r));
        getTrackThumbDrawable().d.setColor(ColorStateList.valueOf(pdaVar.c().a.l));
    }
}
