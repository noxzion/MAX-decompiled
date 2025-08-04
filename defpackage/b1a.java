package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class b1a extends LinearLayout implements mhe {
    public static final /* synthetic */ k77[] x0 = {new hc9(b1a.class, "customTheme", "getCustomTheme()Lone/me/sdk/design/OneMeTheme;"), c3d.g(m7c.a, b1a.class, "mode", "getMode()Lone/me/sdk/uikit/common/buttontool/OneMeButtonTool$Mode;"), new hc9(b1a.class, "appearance", "getAppearance()Lone/me/sdk/uikit/common/buttontool/OneMeButtonTool$Appearance;")};
    public final t97 a;
    public final t97 b;
    public final a1a c;
    public final a1a o;
    public final a1a w0;

    public b1a(Context context) {
        super(context, null);
        this.a = ez3.O(3, new cc3(context, 25));
        this.b = ez3.O(3, new cc3(context, 26));
        this.c = new a1a(this, 0);
        this.o = new a1a(this, 1);
        this.w0 = new a1a(this, 2);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setGravity(17);
        c(this, getAppearance());
        setClipToOutline(true);
        setOutlineProvider(new eu3(a24.X(16 * dh4.c().getDisplayMetrics().density)));
        setClickable(true);
        setOrientation(1);
        addView(getIconView());
    }

    private final pda getCurrentTheme() {
        pda customTheme = getCustomTheme();
        return customTheme == null ? km4.y0.r(this) : customTheme;
    }

    private final ImageView getIconView() {
        return (ImageView) this.a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatTextView getTextView() {
        return (AppCompatTextView) this.b.getValue();
    }

    public final void b() {
        invalidate();
        requestLayout();
    }

    public final void c(View view, x0a x0aVar) {
        RippleDrawable rippleDrawable;
        int iOrdinal = x0aVar.ordinal();
        s59 s59Var = km4.y0;
        if (iOrdinal == 0) {
            s59Var.r(view);
            rippleDrawable = new RippleDrawable(ColorStateList.valueOf(getCurrentTheme().c().a.f), new ColorDrawable(getCurrentTheme().b().f), new ColorDrawable(-65536));
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            rippleDrawable = new RippleDrawable(ColorStateList.valueOf(s59Var.r(view).c().a.c), new ColorDrawable(getCurrentTheme().c().a.c), new ColorDrawable(-65536));
        }
        view.setBackground(rippleDrawable);
    }

    public final x0a getAppearance() {
        k77 k77Var = x0[2];
        return (x0a) this.w0.b;
    }

    public final pda getCustomTheme() {
        k77 k77Var = x0[0];
        return (pda) this.c.b;
    }

    public final y0a getMode() {
        k77 k77Var = x0[1];
        return (y0a) this.o.b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMax = Math.max(getMeasuredHeight(), a24.X(60 * dh4.c().getDisplayMetrics().density));
        if (getMeasuredWidth() < iMax) {
            setMeasuredDimension(iMax, iMax);
        } else {
            setMeasuredDimension(getMeasuredWidth(), iMax);
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        getIconView().setImageTintList(ColorStateList.valueOf(getCurrentTheme().getIcon().f));
        Drawable background = getIconView().getBackground();
        if (background != null) {
            background.setTint(getCurrentTheme().getIcon().f);
        }
        c(this, getAppearance());
        getTextView().setTextColor(getCurrentTheme().getText().e);
    }

    public final void setAppearance(x0a x0aVar) {
        this.w0.o1(this, x0[2], x0aVar);
    }

    public final void setCustomTheme(pda pdaVar) {
        this.c.o1(this, x0[0], pdaVar);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setAlpha(z ? 1.0f : 0.48f);
    }

    public final void setIcon(Drawable drawable) {
        if (getIconView().getDrawable() == drawable) {
            return;
        }
        if (drawable != null) {
            drawable.setTint(km4.y0.r(this).getIcon().f);
        }
        getIconView().setImageDrawable(drawable);
        b();
    }

    public final void setMode(y0a y0aVar) {
        this.o.o1(this, x0[1], y0aVar);
    }

    public final void setText(CharSequence charSequence) {
        if (getMode() != y0a.b || hhd.f(getTextView().getText(), charSequence)) {
            return;
        }
        getTextView().setText(charSequence);
        if (getTextView().getParent() == null) {
            addView(getTextView());
        }
        b();
    }

    public final void setIcon(int i) {
        setIcon(gq3.b(getContext(), i));
    }

    public final void setText(int i) {
        setText(getContext().getString(i));
    }
}
