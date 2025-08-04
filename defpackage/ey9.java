package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class ey9 extends FrameLayout implements mhe {
    public static final /* synthetic */ k77[] c;
    public final yj a;
    public final TextView b;

    static {
        hc9 hc9Var = new hc9(ey9.class, "appearance", "getAppearance()Lone/me/pinbars/unknowncontact/OneMeActionButton$Appearance;");
        m7c.a.getClass();
        c = new k77[]{hc9Var};
    }

    public ey9(Context context) {
        super(context, null);
        this.a = new yj(this);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        nte.B.b(textView, yq4.b);
        textView.setGravity(17);
        this.b = textView;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        float f = 40;
        setMinimumHeight(a24.X(dh4.c().getDisplayMetrics().density * f));
        setMinimumWidth(a24.X(f * dh4.c().getDisplayMetrics().density));
        setClipToOutline(true);
        setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 12.0f));
        float f2 = 16;
        float f3 = 10;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        addView(textView);
        onThemeChanged(km4.y0.r(this));
    }

    private final RippleDrawable getBackgroundDrawable() {
        int i = km4.y0.r(this).c().a.f;
        return new RippleDrawable(ColorStateList.valueOf(i), null, new ColorDrawable(-1));
    }

    public final dy9 getAppearance() {
        k77 k77Var = c[0];
        return (dy9) this.a.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        int i;
        int iOrdinal = getAppearance().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = isEnabled() ? pdaVar.getText().b : pdaVar.c().c.f;
        } else if (isEnabled()) {
            pdaVar.getText();
            i = -16745729;
        } else {
            i = pdaVar.c().c.j;
        }
        this.b.setTextColor(i);
        setBackground(getBackgroundDrawable());
        invalidate();
    }

    public final void setAppearance(dy9 dy9Var) {
        this.a.o1(this, c[0], dy9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        onThemeChanged(km4.y0.r(this));
    }

    public final void setText(int i) {
        this.b.setText(i);
    }
}
