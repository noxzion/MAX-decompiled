package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public class p4a extends ConstraintLayout implements mhe {
    public static final /* synthetic */ k77[] P0;
    public final ImageView K0;
    public final TextView L0;
    public final TextView M0;
    public final OneMeButton N0;
    public final yj O0;

    static {
        hc9 hc9Var = new hc9(p4a.class, "customTheme", "getCustomTheme()Lone/me/sdk/design/OneMeTheme;");
        m7c.a.getClass();
        P0 = new k77[]{hc9Var};
    }

    public p4a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ImageView imageView = new ImageView(context);
        imageView.setId(wqb.oneme_empty_view_icon);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setElevation(dh4.c().getDisplayMetrics().density * 8.0f);
        s59 s59Var = km4.y0;
        imageView.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView).getIcon().b));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, oyb.a(s59Var.n(context).g()));
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        this.K0 = imageView;
        TextView textView = new TextView(context);
        textView.setId(wqb.oneme_empty_view_title);
        nte.c.b(textView, yq4.b);
        this.L0 = textView;
        TextView textView2 = new TextView(context);
        textView2.setId(wqb.oneme_empty_view_subtitle);
        textView2.setMaxLines(4);
        textView2.setTextAlignment(4);
        textView2.setGravity(17);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        nte.m.b(textView2, yq4.b);
        textView2.setVisibility(8);
        this.M0 = textView2;
        OneMeButton oneMeButton = new OneMeButton(context, null);
        oneMeButton.setId(wqb.oneme_empty_view_main_action);
        oneMeButton.setVisibility(8);
        oneMeButton.setAppearance(s0a.o);
        this.N0 = oneMeButton;
        this.O0 = new yj(20, this);
        float f = 80;
        addView(imageView, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        addView(textView, -2, -2);
        addView(textView2, 0, -2);
        addView(oneMeButton, -2, -2);
        onThemeChanged(s59Var.n(context).g());
        urd.B(new z9((Object) context, (Continuation) null, 26, false), this);
        setBackground(new jdd(context));
        float f2 = 32;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f2);
        bf3 bf3VarP = a06.p(this);
        int id = imageView.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 4, 0, 4);
        bf3VarP.g(id).d.x = 0.4f;
        int id2 = textView.getId();
        bf3VarP.d(id2, 3, imageView.getId(), 4);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id2, 4));
        bf3VarP.d(id2, 6, 0, 6);
        new hw9(bf3VarP, 6, id2, 4).e(iX);
        bf3VarP.d(id2, 7, 0, 7);
        new hw9(bf3VarP, 7, id2, 4).e(iX);
        int id3 = textView2.getId();
        bf3VarP.d(id3, 3, textView.getId(), 4);
        hr1.q(8, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        new hw9(bf3VarP, 6, id3, 4).e(iX);
        bf3VarP.d(id3, 7, 0, 7);
        new hw9(bf3VarP, 7, id3, 4).e(iX);
        int id4 = oneMeButton.getId();
        bf3VarP.d(id4, 3, textView2.getId(), 4);
        hr1.q(24, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id4, 4));
        bf3VarP.d(id4, 6, 0, 6);
        new hw9(bf3VarP, 6, id4, 4).e(iX);
        bf3VarP.d(id4, 7, 0, 7);
        new hw9(bf3VarP, 7, id4, 4).e(iX);
        bf3VarP.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final pda getCurrentTheme() {
        pda customTheme = getCustomTheme();
        return customTheme == null ? km4.y0.r(this) : customTheme;
    }

    public final pda getCustomTheme() {
        k77 k77Var = P0[0];
        return (pda) this.O0.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        onThemeChanged(getCurrentTheme());
        jdd background = getBackground();
        if (background != null) {
            background.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jdd background = getBackground();
        if (background != null) {
            background.stop();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int top = this.K0.getTop();
            jdd background = getBackground();
            if (background != null) {
                background.a(top);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        jdd background = getBackground();
        if (background != null) {
            background.setPadding(0, 0, 0, getPaddingBottom());
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        jdd background = getBackground();
        if (background != null) {
            background.onThemeChanged(getCurrentTheme());
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(getCurrentTheme().getIcon().b);
        ImageView imageView = this.K0;
        imageView.setImageTintList(colorStateListValueOf);
        ((GradientDrawable) imageView.getBackground()).setColors(oyb.a(getCurrentTheme()));
        this.L0.setTextColor(getCurrentTheme().getText().e);
        this.M0.setTextColor(getCurrentTheme().getText().f);
        this.N0.setCustomTheme(getCustomTheme());
    }

    public final void setCustomTheme(pda pdaVar) {
        this.O0.o1(this, P0[0], pdaVar);
    }

    public final void setIcon(int i) {
        this.K0.setImageResource(i);
    }

    public final void setSubtitle(mge mgeVar) {
        TextView textView = this.M0;
        textView.setText(mgeVar.a(textView.getContext()));
        CharSequence text = textView.getText();
        textView.setVisibility((text == null || text.length() == 0) ^ true ? 0 : 8);
    }

    public final void setTitle(mge mgeVar) {
        TextView textView = this.L0;
        textView.setText(mgeVar.a(textView.getContext()));
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        jdd background = getBackground();
        return background != null && background.b(drawable);
    }

    public final void x(String str, View.OnClickListener onClickListener) {
        OneMeButton oneMeButton = this.N0;
        oneMeButton.setVisibility(0);
        oneMeButton.setText(str);
        a24.Z(oneMeButton, 300L, onClickListener);
    }

    @Override // android.view.View
    public jdd getBackground() {
        Drawable background = super.getBackground();
        if (background instanceof jdd) {
            return (jdd) background;
        }
        return null;
    }
}
