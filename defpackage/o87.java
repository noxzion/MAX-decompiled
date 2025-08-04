package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes2.dex */
public final class o87 extends TabLayout implements mhe {
    public final t97 q1;

    public o87(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q1 = ez3.O(3, new fs5(29));
        setSelectedTabIndicator(getIndicatorDrawable());
        s59 s59Var = km4.y0;
        setSelectedTabIndicatorColor(s59Var.r(this).b().a.g);
        setTabIndicatorFullWidth(false);
        afa.a(this, new vp6(4, this, this));
        setTabIndicatorAnimationMode(1);
        setTabTextColors(TabLayout.f(s59Var.r(this).getText().e, s59Var.r(this).getText().f));
        setBackgroundColor(0);
        setTabRippleColor(null);
        setClipToPadding(false);
        int iX = a24.X(2 * dh4.c().getDisplayMetrics().density);
        ct0.J(m7c.a(TabLayout.class), this, "tabPaddingStart", Integer.valueOf(iX));
        ct0.J(m7c.a(TabLayout.class), this, "tabPaddingEnd", Integer.valueOf(iX));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GradientDrawable getIndicatorDrawable() {
        return (GradientDrawable) this.q1.getValue();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setSelectedTabIndicatorColor(pdaVar.b().a.g);
        s59 s59Var = km4.y0;
        setTabTextColors(TabLayout.f(s59Var.r(this).getText().e, s59Var.r(this).getText().f));
        km4.d(s59Var.n(getContext()), this);
    }
}
