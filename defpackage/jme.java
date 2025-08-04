package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes2.dex */
public final class jme extends PopupWindow implements mhe {
    public pfe A0;
    public final t97 B0;
    public final int X;
    public final int Y;
    public final ImageView Z;
    public final View a;
    public final s16 b;
    public final s16 c;
    public final s16 o;
    public final TextView w0;
    public final TextView x0;
    public final ImageView y0;
    public final Handler z0;

    public /* synthetic */ jme(Context context, View view, s16 s16Var, s16 s16Var2, int i, int i2, int i3) {
        this(context, view, s16Var, (i3 & 8) != 0 ? new ce5(1, s16Var) : s16Var2, (i3 & 16) != 0 ? new ce5(2, s16Var) : null, (i3 & 32) != 0 ? 2 : i, (i3 & 64) != 0 ? 2 : i2);
    }

    public static void b(jme jmeVar, View view, boolean z, hme hmeVar, int i) {
        hme hmeVar2 = (i & 4) != 0 ? null : hmeVar;
        jmeVar.getClass();
        int i2 = qhc.P0;
        Object tag = view.getTag(i2);
        if (tag == null) {
            if ((view.getVisibility() == 0) == z) {
                if (hmeVar2 != null) {
                    hmeVar2.invoke();
                    return;
                }
                return;
            }
        }
        boolean zF = hhd.f(tag, "fade_in");
        boolean zF2 = hhd.f(tag, "fade_out");
        if (zF && z) {
            return;
        }
        if (!zF2 || z) {
            String str = z ? "fade_in" : "fade_out";
            view.animate().cancel();
            view.clearAnimation();
            Animation animation = view.getAnimation();
            if (animation != null) {
                animation.setAnimationListener(null);
            }
            float alpha = view.getAlpha();
            float f = z ? 1.0f : 0.0f;
            float f2 = z ? dh4.c().getDisplayMetrics().density * 24.0f : dh4.c().getDisplayMetrics().density * 0.0f;
            float f3 = z ? dh4.c().getDisplayMetrics().density * 0.0f : dh4.c().getDisplayMetrics().density * 24.0f;
            if (z) {
                view.setTranslationY(f2);
            }
            view.animate().setDuration(150L).alpha(f).translationY(f3).setInterpolator(z ? new DecelerateInterpolator() : new AccelerateInterpolator()).setListener(new ime(view, i2, str, alpha, f, z, f3, hmeVar2)).start();
        }
    }

    public final void a() {
        View contentView = getContentView();
        if (contentView != null) {
            b(this, contentView, false, new hme(this, 0), 2);
        }
    }

    public final void c(Integer num) {
        ImageView imageView = this.Z;
        imageView.setVisibility(num != null ? 0 : 8);
        s16 s16Var = this.o;
        imageView.setImageTintList(s16Var != null ? ColorStateList.valueOf(((Number) s16Var.invoke()).intValue()) : null);
        if (num != null) {
            imageView.setImageResource(num.intValue());
        }
        TextView textView = this.w0;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = num != null ? a24.X(8 * dh4.c().getDisplayMetrics().density) : 0;
        textView.setLayoutParams(marginLayoutParams);
    }

    public final void d(mge mgeVar) {
        TextView textView = this.w0;
        textView.setText(mgeVar.a(textView.getContext()));
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        try {
            pfe pfeVar = this.A0;
            if (pfeVar != null) {
                this.z0.removeCallbacks(pfeVar);
            }
        } catch (Exception e) {
            udd.S(jme.class.getName(), e.getMessage(), e);
        }
        this.A0 = null;
    }

    public final void e(Point point, int i, long j) {
        pfe pfeVar = this.A0;
        Handler handler = this.z0;
        if (pfeVar != null) {
            handler.removeCallbacks(pfeVar);
            this.A0 = null;
        }
        showAtLocation(this.a, i, point.x - (getWidth() / 2), point.y);
        View contentView = getContentView();
        if (contentView != null) {
            b(this, contentView, true, null, 6);
        }
        pfe pfeVar2 = new pfe(1, this);
        handler.postDelayed(pfeVar2, j);
        this.A0 = pfeVar2;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        s16 s16Var = this.b;
        pda pdaVar2 = (pda) s16Var.invoke();
        ImageView imageView = this.Z;
        s16 s16Var2 = this.o;
        imageView.setImageTintList(s16Var2 != null ? ColorStateList.valueOf(((Number) s16Var2.invoke()).intValue()) : null);
        this.w0.setTextColor(ColorStateList.valueOf(pdaVar2.getText().e));
        ((eme) this.B0.getValue()).onThemeChanged(pdaVar);
        ImageView imageView2 = this.y0;
        ((pda) s16Var.invoke()).getIcon();
        imageView2.setImageTintList(ColorStateList.valueOf(-1));
    }

    public jme(Context context, View view, s16 s16Var, s16 s16Var2, s16 s16Var3, int i, int i2) {
        this.a = view;
        this.b = s16Var;
        this.c = s16Var2;
        this.o = s16Var3;
        this.X = i;
        this.Y = i2;
        this.z0 = new Handler(Looper.getMainLooper());
        t97 t97VarO = ez3.O(3, new hme(this, 1));
        this.B0 = t97VarO;
        pda pdaVar = (pda) s16Var.invoke();
        setHeight(-2);
        setWidth(-2);
        setOutsideTouchable(false);
        ImageView imageView = new ImageView(context);
        imageView.setId(qhc.R0);
        imageView.setLayoutParams(new re3(-2, -2));
        imageView.setVisibility(8);
        this.Z = imageView;
        TextView textView = new TextView(context);
        textView.setId(qhc.T0);
        textView.setLayoutParams(new re3(-1, -2));
        textView.setGravity(17);
        textView.setMaxLines(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(ColorStateList.valueOf(pdaVar.getText().e));
        nte.o.b(textView, yq4.b);
        this.w0 = textView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setId(qhc.Q0);
        float f = 20;
        imageView2.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        imageView2.setImageResource(phc.i0);
        ((pda) s16Var.invoke()).getClass();
        imageView2.setImageTintList(ColorStateList.valueOf(-1));
        a24.Z(imageView2, 300L, new wfc(11, this));
        imageView2.setVisibility(8);
        this.y0 = imageView2;
        TextView textView2 = new TextView(context);
        textView2.setId(qhc.S0);
        textView2.setLayoutParams(new re3(-1, -2));
        textView2.setGravity(17);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setTextColor(ColorStateList.valueOf(pdaVar.getText().f));
        nte.r.b(textView2, yq4.b);
        textView2.setVisibility(8);
        this.x0 = textView2;
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        float f2 = 10;
        float f3 = 12;
        constraintLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f2) + (i == 1 ? a24.X(8 * dh4.c().getDisplayMetrics().density) : 0), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density) + (i == 2 ? a24.X(8 * dh4.c().getDisplayMetrics().density) : 0));
        constraintLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        constraintLayout.setBackground((eme) t97VarO.getValue());
        constraintLayout.addView(imageView2);
        constraintLayout.addView(imageView);
        constraintLayout.addView(textView);
        constraintLayout.addView(textView2);
        constraintLayout.setVisibility(8);
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = imageView2.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 7, 0, 7);
        int id2 = imageView.getId();
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 7, 0, 7);
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 4, textView.getId(), 3);
        bf3VarP.g(id2).d.W = 2;
        int id3 = textView.getId();
        bf3VarP.d(id3, 3, imageView.getId(), 4);
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 7, imageView2.getId(), 6);
        bf3VarP.d(id3, 4, textView2.getId(), 3);
        int id4 = textView2.getId();
        bf3VarP.d(id4, 3, textView.getId(), 4);
        new hw9(bf3VarP, 3, id4, 4).e(a24.X(4 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id4, 7, textView.getId(), 7);
        bf3VarP.d(id4, 6, textView.getId(), 6);
        bf3VarP.d(id4, 4, 0, 4);
        bf3VarP.a(constraintLayout);
        setContentView(constraintLayout);
    }
}
