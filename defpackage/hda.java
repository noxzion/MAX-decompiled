package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public final class hda extends TabLayout implements mhe {
    public final ida q1;
    public final t97 r1;

    public hda(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q1 = (ida) jda.a.getValue();
        this.r1 = ez3.O(3, new qk8(16, this));
        super.setSelectedTabIndicator(getIndicatorDrawable());
        km4.y0.r(this);
        super.setSelectedTabIndicatorColor(-16745729);
        super.setTabIndicatorFullWidth(false);
        setBackgroundColor(0);
        setTabRippleColor(null);
        setClipToPadding(false);
        float f = 4;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), getPaddingBottom());
        ct0.J(m7c.a(TabLayout.class), this, "requestedTabMinWidth", 0);
    }

    private final GradientDrawable getIndicatorDrawable() {
        return (GradientDrawable) this.r1.getValue();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        pdaVar.h();
        super.setSelectedTabIndicatorColor(-16745729);
        km4.d(km4.y0.n(getContext()), this);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            layoutParams.height = a24.X(40 * dh4.c().getDisplayMetrics().density);
        }
        super.setLayoutParams(layoutParams);
    }
}
