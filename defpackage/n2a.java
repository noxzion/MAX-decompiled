package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.richvector.EnhancedVectorDrawable;

/* loaded from: classes2.dex */
public final class n2a extends ConstraintLayout implements mhe {
    public static final int Z0 = a24.X(16 * dh4.c().getDisplayMetrics().density);
    public static final int a1 = a24.X(12 * dh4.c().getDisplayMetrics().density);
    public static final int b1 = a24.X(24 * dh4.c().getDisplayMetrics().density);
    public static final int c1 = a24.X(56 * dh4.c().getDisplayMetrics().density);
    public static final int d1 = 52;
    public final int K0;
    public final int L0;
    public final int M0;
    public final t97 N0;
    public final t97 O0;
    public final t97 P0;
    public final t97 Q0;
    public final LayerDrawable R0;
    public final t97 S0;
    public final View T0;
    public final ho6 U0;
    public final GradientDrawable V0;
    public final t97 W0;
    public final t97 X0;
    public m2a Y0;

    public n2a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K0 = getContext().getResources().getDimensionPixelSize(k9a.c);
        this.L0 = getContext().getResources().getDimensionPixelSize(k9a.d);
        this.M0 = getContext().getResources().getDimensionPixelSize(k9a.b);
        ez3.O(3, new cc3(context, 27));
        this.N0 = ez3.O(3, new l2a(context, this, 0));
        this.O0 = ez3.O(3, new l2a(context, this, 1));
        this.P0 = ez3.O(3, new cc3(context, 28));
        this.Q0 = ez3.O(3, new l2a(context, this, 2));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
        gradientDrawable.setColors(new int[]{452984831, 16777215}, new float[]{0.0f, 1.0f});
        gradientDrawable.setGradientType(0);
        this.R0 = new LayerDrawable(new Drawable[]{gradientDrawable, gq3.b(getContext(), phc.H)});
        this.S0 = ez3.O(3, new l2a(context, this, 3));
        View view = new View(context);
        view.setId(View.generateViewId());
        re3 re3Var = new re3(1, 1);
        re3Var.i = 0;
        re3Var.v = 0;
        re3Var.l = 0;
        re3Var.t = 0;
        view.setLayoutParams(re3Var);
        this.T0 = view;
        ho6 ho6Var = new ho6(context, new qq9(5));
        ho6Var.setId(View.generateViewId());
        re3 re3Var2 = new re3(0, a24.X(100 * dh4.c().getDisplayMetrics().density));
        re3Var2.i = 0;
        re3Var2.l = 0;
        ho6Var.setLayoutParams(re3Var2);
        ho6Var.setInitialRadius$common_release(dh4.c().getDisplayMetrics().density * 42.0f);
        this.U0 = ho6Var;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.BL_TR);
        this.V0 = gradientDrawable2;
        this.W0 = ez3.O(3, new cc3(context, 29));
        this.X0 = ez3.O(3, new l2a(this, context));
        this.Y0 = m2a.a;
        setClipToOutline(true);
        setOutlineProvider(new eu3(getContext().getResources().getDimensionPixelSize(k9a.a)));
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            float f = 82;
            layoutParams.height = a24.X(dh4.c().getDisplayMetrics().density * f);
            setMaxHeight(a24.X(f * dh4.c().getDisplayMetrics().density));
        } else {
            float f2 = 82;
            layoutParams = new ViewGroup.LayoutParams(-1, a24.X(dh4.c().getDisplayMetrics().density * f2));
            setMaxHeight(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        }
        setLayoutParams(layoutParams);
        setBackground(gradientDrawable2);
        jjd.f(this, view, null);
        jjd.f(this, ho6Var, null);
        onThemeChanged(km4.y0.n(context).g());
    }

    private final Drawable getChevronDrawable() {
        return (Drawable) this.X0.getValue();
    }

    private final EnhancedVectorDrawable getCloseBadgeDrawable() {
        return (EnhancedVectorDrawable) this.W0.getValue();
    }

    public static ImageView w(n2a n2aVar, Context context) {
        ImageView imageView = new ImageView(context);
        imageView.setId(qhc.l);
        imageView.setImageDrawable(n2aVar.getCloseBadgeDrawable());
        float f = 24;
        re3 re3Var = new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        re3Var.i = 0;
        re3Var.v = 0;
        int i = n2aVar.L0;
        re3Var.setMarginEnd(i);
        ((ViewGroup.MarginLayoutParams) re3Var).topMargin = i;
        imageView.setLayoutParams(re3Var);
        return imageView;
    }

    public final void A() {
        ho6 ho6Var = this.U0;
        ViewGroup.LayoutParams layoutParams = ho6Var.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        re3 re3Var = (re3) layoutParams;
        if (this.S0.a()) {
            re3Var.t = this.T0.getId();
            re3Var.setMarginStart(-a24.X(((d1 / 2) + 24) * dh4.c().getDisplayMetrics().density));
        }
        ho6Var.setLayoutParams(re3Var);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave;
        Drawable chevronDrawable = getChevronDrawable();
        if (chevronDrawable == null) {
            return;
        }
        int iOrdinal = this.Y0.ordinal();
        if (iOrdinal == 0) {
            t97 t97Var = this.N0;
            Layout layout = ((TextView) t97Var.getValue()).getLayout();
            if (layout != null) {
                int i = Z0;
                chevronDrawable.setBounds(0, 0, i, i);
                int lineCount = layout.getLineCount() - 1;
                float lineRight = layout.getLineRight(lineCount);
                int lineTop = layout.getLineTop(lineCount);
                int lineBottom = layout.getLineBottom(lineCount) - lineTop;
                float x = ((TextView) t97Var.getValue()).getX();
                float y = ((TextView) t97Var.getValue()).getY();
                iSave = canvas.save();
                canvas.translate(Math.min(lineRight + x, x + ((TextView) t97Var.getValue()).getWidth()), ((lineBottom - i) / 2.0f) + y + lineTop);
                try {
                    chevronDrawable.draw(canvas);
                    return;
                } finally {
                }
            }
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        t97 t97Var2 = this.O0;
        Layout layout2 = ((TextView) t97Var2.getValue()).getLayout();
        if (layout2 != null) {
            int i2 = a1;
            chevronDrawable.setBounds(0, 0, i2, i2);
            int lineCount2 = layout2.getLineCount() - 1;
            float lineRight2 = layout2.getLineRight(lineCount2);
            int lineTop2 = layout2.getLineTop(lineCount2);
            int lineBottom2 = layout2.getLineBottom(lineCount2) - lineTop2;
            float x2 = ((TextView) t97Var2.getValue()).getX();
            float y2 = ((TextView) t97Var2.getValue()).getY();
            iSave = canvas.save();
            canvas.translate(Math.min(lineRight2 + x2, x2 + ((TextView) t97Var2.getValue()).getWidth()), ((lineBottom2 - i2) / 2.0f) + y2 + lineTop2);
            try {
                chevronDrawable.draw(canvas);
            } finally {
            }
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        t97 t97Var = this.N0;
        if (t97Var.a()) {
            TextView textView = (TextView) t97Var.getValue();
            pdaVar.getText();
            textView.setTextColor(-1);
        }
        t97 t97Var2 = this.O0;
        if (t97Var2.a()) {
            TextView textView2 = (TextView) t97Var2.getValue();
            pdaVar.getText();
            textView2.setTextColor(r1g.G(-1, 0.7f));
        }
        EnhancedVectorDrawable closeBadgeDrawable = getCloseBadgeDrawable();
        xs7.P(closeBadgeDrawable, "cross", pdaVar.getIcon().h);
        xs7.P(closeBadgeDrawable, "circle_background", pdaVar.b().a.c);
        Drawable chevronDrawable = getChevronDrawable();
        if (chevronDrawable != null) {
            chevronDrawable.setTint(pdaVar.getIcon().f);
        }
    }

    public final void setBannerClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    public final void setChevronAppearance(m2a m2aVar) {
        this.Y0 = m2aVar;
        invalidate();
    }

    public final void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        ((ImageView) this.Q0.getValue()).setOnClickListener(onClickListener);
    }

    public final void setCloseButtonVisibility(boolean z) {
        t97 t97Var = this.Q0;
        if (z || t97Var.a()) {
            ImageView imageView = (ImageView) t97Var.getValue();
            imageView.setVisibility(z ? 0 : 8);
            jjd.f(this, imageView, null);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        A();
    }

    public final void setSubtitle(String str) {
        t97 t97Var = this.O0;
        if (str != null && !h0e.c0(str)) {
            TextView textView = (TextView) t97Var.getValue();
            textView.setText(str);
            textView.setVisibility(0);
            jjd.f(this, textView, null);
            y();
            return;
        }
        if (t97Var.a()) {
            TextView textView2 = (TextView) t97Var.getValue();
            textView2.setVisibility(8);
            textView2.setText((CharSequence) null);
            y();
        }
    }

    public final void setTitle(String str) {
        t97 t97Var = this.N0;
        if (str != null && !h0e.c0(str)) {
            TextView textView = (TextView) t97Var.getValue();
            textView.setText(str);
            textView.setVisibility(0);
            jjd.f(this, textView, null);
            y();
            return;
        }
        if (t97Var.a()) {
            TextView textView2 = (TextView) t97Var.getValue();
            textView2.setText((CharSequence) null);
            textView2.setVisibility(8);
            y();
        }
    }

    public final void x(Drawable drawable, int i, int i2) {
        t97 t97Var = this.S0;
        t97 t97Var2 = this.P0;
        ho6 ho6Var = this.U0;
        if (drawable == null) {
            if (t97Var2.a()) {
                ((FrameLayout) t97Var.getValue()).setVisibility(8);
                ImageView imageView = (ImageView) t97Var2.getValue();
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
                ho6Var.setIcon$common_release((Drawable) null);
                y();
                return;
            }
            return;
        }
        FrameLayout frameLayout = (FrameLayout) t97Var.getValue();
        frameLayout.setVisibility(0);
        ImageView imageView2 = (ImageView) t97Var2.getValue();
        int i3 = b1;
        int i4 = c1;
        if (i > i4) {
            i = i4;
        } else if (i < i3) {
            i = i3;
        }
        if (i2 > i4) {
            i2 = i4;
        } else if (i2 < i3) {
            i2 = i3;
        }
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        imageView2.setLayoutParams(layoutParams);
        imageView2.setVisibility(0);
        imageView2.setImageDrawable(drawable);
        ho6Var.setIcon$common_release(drawable);
        jjd.f(this, frameLayout, null);
        jjd.f(this, imageView2, null);
        y();
    }

    public final void y() {
        int id;
        int id2;
        int id3;
        t97 t97Var = this.N0;
        boolean zA = t97Var.a();
        t97 t97Var2 = this.O0;
        t97 t97Var3 = this.S0;
        int i = this.M0;
        int id4 = -1;
        if (zA) {
            View view = (View) t97Var.getValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            re3 re3Var = (re3) layoutParams;
            if (ek8.L(t97Var3)) {
                id2 = ((FrameLayout) t97Var3.getValue()).getId();
            } else {
                re3Var.v = 0;
                id2 = -1;
            }
            re3Var.u = id2;
            if (ek8.L(t97Var2)) {
                ((ViewGroup.MarginLayoutParams) re3Var).topMargin = i;
                id3 = ((TextView) t97Var2.getValue()).getId();
            } else {
                ((ViewGroup.MarginLayoutParams) re3Var).topMargin = 0;
                re3Var.l = 0;
                id3 = -1;
            }
            re3Var.k = id3;
            view.setLayoutParams(re3Var);
        }
        if (t97Var2.a()) {
            View view2 = (View) t97Var2.getValue();
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            re3 re3Var2 = (re3) layoutParams2;
            if (ek8.L(t97Var)) {
                ((ViewGroup.MarginLayoutParams) re3Var2).topMargin = this.K0;
                ((ViewGroup.MarginLayoutParams) re3Var2).bottomMargin = i;
                id = ((TextView) t97Var.getValue()).getId();
            } else {
                ((ViewGroup.MarginLayoutParams) re3Var2).topMargin = 0;
                ((ViewGroup.MarginLayoutParams) re3Var2).bottomMargin = 0;
                re3Var2.i = 0;
                id = -1;
            }
            re3Var2.j = id;
            if (ek8.L(t97Var3)) {
                id4 = ((FrameLayout) t97Var3.getValue()).getId();
            } else {
                re3Var2.v = 0;
            }
            re3Var2.u = id4;
            view2.setLayoutParams(re3Var2);
        }
        A();
    }
}
