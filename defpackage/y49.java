package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.richvector.EnhancedVectorDrawable;

/* loaded from: classes2.dex */
public final class y49 extends ConstraintLayout implements mhe {
    public x49 K0;
    public final ImageView L0;
    public final TextView M0;
    public final TextView N0;
    public final ImageView O0;
    public final ImageView P0;
    public final fd7 Q0;

    public y49(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        pz4 pz4Var = w49.x0;
        int iS = ju7.S(q23.H(pz4Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS < 16 ? 16 : iS);
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            Object next = u1Var.next();
            linkedHashMap.put(next, Integer.valueOf(((w49) next).a));
        }
        x49 x49Var = x49.a;
        this.K0 = x49Var;
        ImageView imageView = new ImageView(getContext());
        w49 w49Var = w49.b;
        imageView.setId(w49Var.a);
        float f = 40;
        re3 re3Var = new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f));
        re3Var.t = 0;
        float f2 = 4;
        re3Var.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f2));
        re3Var.i = 0;
        re3Var.l = 0;
        imageView.setLayoutParams(re3Var);
        imageView.setBackground(getSelectableItemOvalBackground());
        s59 s59Var = km4.y0;
        s59Var.r(imageView);
        imageView.setColorFilter(-16745729);
        me4.o(8, dh4.c().getDisplayMetrics().density, imageView);
        imageView.setImageResource(snb.ic_play_24_filled);
        this.L0 = imageView;
        TextView textView = new TextView(getContext());
        w49 w49Var2 = w49.c;
        textView.setId(w49Var2.a);
        re3 re3Var2 = new re3(0, -2);
        int i = w49Var2.a;
        textView.setId(i);
        re3Var2.i = 0;
        int i2 = w49Var.a;
        re3Var2.s = i2;
        w49 w49Var3 = w49.X;
        re3Var2.u = w49Var3.a;
        w49 w49Var4 = w49.o;
        re3Var2.k = w49Var4.a;
        re3Var2.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f2));
        float f3 = 6;
        ((ViewGroup.MarginLayoutParams) re3Var2).topMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
        textView.setLayoutParams(re3Var2);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        nte.p.b(textView, yq4.b);
        textView.setTextColor(s59Var.r(textView).getText().e);
        this.M0 = textView;
        TextView textView2 = new TextView(getContext());
        textView2.setId(w49Var4.a);
        re3 re3Var3 = new re3(0, -2);
        re3Var3.j = i;
        ((ViewGroup.MarginLayoutParams) re3Var3).topMargin = a24.X(3 * dh4.c().getDisplayMetrics().density);
        re3Var3.s = i2;
        re3Var3.setMarginStart(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        int i3 = w49Var3.a;
        re3Var3.u = i3;
        re3Var3.l = 0;
        ((ViewGroup.MarginLayoutParams) re3Var3).bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
        textView2.setLayoutParams(re3Var3);
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        nte.r.b(textView2, yq4.b);
        textView2.setTextColor(s59Var.r(textView2).getText().f);
        this.N0 = textView2;
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setId(i3);
        re3 re3Var4 = new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f));
        w49 w49Var5 = w49.Y;
        re3Var4.u = w49Var5.a;
        re3Var4.i = 0;
        re3Var4.l = 0;
        int iX = a24.X(f3 * dh4.c().getDisplayMetrics().density);
        imageView2.setPadding(iX, iX, iX, iX);
        imageView2.setLayoutParams(re3Var4);
        imageView2.setBackground(getSelectableItemOvalBackground());
        w(imageView2, x49Var);
        this.O0 = imageView2;
        ImageView imageView3 = new ImageView(getContext());
        imageView3.setId(w49Var5.a);
        re3 re3Var5 = new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        re3Var5.v = 0;
        re3Var5.i = 0;
        re3Var5.l = 0;
        int iX2 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        imageView3.setPadding(iX2, iX2, iX2, iX2);
        imageView3.setLayoutParams(re3Var5);
        imageView3.setImageResource(snb.cross_16);
        imageView3.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView3).getIcon().i));
        imageView3.setBackground(getSelectableItemOvalBackground());
        this.P0 = imageView3;
        fd7 fd7Var = new fd7(getContext(), null, wlb.linearProgressIndicatorStyle, fd7.E0);
        gd7 gd7Var = (gd7) fd7Var.a;
        wc7 wc7Var = new wc7(gd7Var);
        wc7Var.b = 300.0f;
        Context context2 = fd7Var.getContext();
        fd7Var.setIndeterminateDrawable(new pv6(context2, gd7Var, wc7Var, gd7Var.h == 0 ? new xc7(gd7Var) : new zc7(context2, gd7Var)));
        fd7Var.setProgressDrawable(new df4(fd7Var.getContext(), gd7Var, wc7Var));
        fd7Var.setId(w49.Z.a);
        float f4 = 2;
        re3 re3Var6 = new re3(-1, a24.X(dh4.c().getDisplayMetrics().density * f4));
        re3Var6.l = 0;
        fd7Var.setLayoutParams(re3Var6);
        fd7Var.setTrackCornerRadius(a24.X(10 * dh4.c().getDisplayMetrics().density));
        fd7Var.setTrackThickness(a24.X(f4 * dh4.c().getDisplayMetrics().density));
        fd7Var.setMin(0);
        fd7Var.setMax(1000);
        fd7Var.setProgress(0);
        fd7Var.setTrackColor(0);
        s59Var.r(fd7Var).b().a.getClass();
        fd7Var.setIndicatorColor(-16745729);
        this.Q0 = fd7Var;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        addView(imageView);
        addView(textView);
        addView(textView2);
        addView(imageView2);
        addView(imageView3);
        addView(fd7Var);
    }

    private final Drawable getSelectableItemOvalBackground() {
        return new RippleDrawable(ColorStateList.valueOf(km4.y0.r(this).c().a.c), null, new ShapeDrawable(new OvalShape()));
    }

    public final ImageView getCloseButton() {
        return this.P0;
    }

    public final ImageView getPlaybackButton() {
        return this.L0;
    }

    public final x49 getPlaybackSpeed() {
        return this.K0;
    }

    public final ImageView getPlaybackSpeedButton() {
        return this.O0;
    }

    public final fd7 getProgress() {
        return this.Q0;
    }

    public final TextView getSubtitle() {
        return this.N0;
    }

    public final TextView getTitle() {
        return this.M0;
    }

    public final View getTooltipAnchor() {
        return this.O0;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        ImageView imageView = this.L0;
        imageView.setBackground(getSelectableItemOvalBackground());
        s59 s59Var = km4.y0;
        s59Var.r(imageView);
        imageView.setColorFilter(-16745729);
        this.M0.setTextColor(s59Var.r(this).getText().e);
        this.N0.setTextColor(s59Var.r(this).getText().f);
        ImageView imageView2 = this.O0;
        Drawable drawable = imageView2.getDrawable();
        EnhancedVectorDrawable enhancedVectorDrawable = drawable instanceof EnhancedVectorDrawable ? (EnhancedVectorDrawable) drawable : null;
        if (enhancedVectorDrawable != null) {
            xs7.P(enhancedVectorDrawable, "border", s59Var.r(imageView2).getIcon().g);
            xs7.P(enhancedVectorDrawable, "text", s59Var.r(imageView2).getIcon().i);
        }
        imageView2.setBackground(getSelectableItemOvalBackground());
        ImageView imageView3 = this.P0;
        imageView3.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView3).getIcon().i));
        imageView3.setBackground(getSelectableItemOvalBackground());
        s59Var.r(this).b().a.getClass();
        this.Q0.setIndicatorColor(-16745729);
    }

    public final void setIsPlaying(boolean z) {
        this.L0.setImageResource(z ? snb.ic_pause_24_filled : snb.ic_play_24_filled);
    }

    public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.P0;
        if (onClickListener == null) {
            imageView.setOnClickListener(null);
        } else {
            a24.Z(imageView, 1000L, onClickListener);
        }
    }

    public final void setOnPlaybackClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.L0;
        if (onClickListener == null) {
            imageView.setOnClickListener(null);
        } else {
            a24.Z(imageView, 200L, onClickListener);
        }
    }

    public final void setOnPlaybackSpeedClick(u16 u16Var) {
        ImageView imageView = this.O0;
        if (u16Var == null) {
            imageView.setOnClickListener(null);
        } else {
            a24.Z(imageView, 200L, new xv5(u16Var, 17, this));
        }
    }

    public final void setPlaybackSpeed(x49 x49Var) {
        w(this.O0, x49Var);
    }

    public final void setProgress(float f) {
        fd7 fd7Var = this.Q0;
        fd7Var.setProgress(gwf.j((int) ((f * (fd7Var.getMax() - fd7Var.getMin())) + fd7Var.getMin()), fd7Var.getMin(), fd7Var.getMax()));
    }

    public final void setSubtitle(CharSequence charSequence) {
        this.N0.setText(charSequence);
    }

    public final void setTitle(CharSequence charSequence) {
        this.M0.setText(charSequence);
    }

    public final void w(ImageView imageView, x49 x49Var) {
        int i;
        int iOrdinal = x49Var.ordinal();
        if (iOrdinal == 0) {
            i = snb.speed_1x;
        } else if (iOrdinal == 1) {
            i = snb.speed_1_5x;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = snb.speed_2x;
        }
        EnhancedVectorDrawable enhancedVectorDrawable = new EnhancedVectorDrawable(imageView.getContext(), i);
        s59 s59Var = km4.y0;
        xs7.P(enhancedVectorDrawable, "border", s59Var.r(imageView).getIcon().g);
        xs7.P(enhancedVectorDrawable, "text", s59Var.r(imageView).getIcon().i);
        imageView.setImageDrawable(enhancedVectorDrawable);
        this.K0 = x49Var;
    }
}
