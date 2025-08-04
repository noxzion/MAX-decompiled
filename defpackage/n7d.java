package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class n7d extends ConstraintLayout implements mhe, gdc {
    public static final /* synthetic */ k77[] d1 = {new hc9(n7d.class, "modelItem", "getModelItem()Lone/me/sdk/sections/SettingsItem;"), c3d.g(m7c.a, n7d.class, "themeDepended", "getThemeDepended()Lone/me/sdk/sections/ui/recyclerview/settingsitem/SettingsItemContent$Companion$ThemeDependedType;")};
    public final t97 K0;
    public final TextView L0;
    public final t97 M0;
    public final ImageView N0;
    public final t97 O0;
    public final LinearLayout P0;
    public final LinearLayout Q0;
    public final t97 R0;
    public final t97 S0;
    public final t97 T0;
    public final t97 U0;
    public final t97 V0;
    public k7d W0;
    public final ShapeDrawable X0;
    public final RippleDrawable Y0;
    public d7d Z0;
    public final m7d a1;
    public final m7d b1;
    public boolean c1;

    public n7d(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        final int i = 1;
        this.K0 = ez3.O(3, new s16() { // from class: h7d
            @Override // defpackage.s16
            public final Object invoke() throws Resources.NotFoundException {
                switch (i) {
                    case 0:
                        t3a t3aVar = new t3a(context);
                        t3aVar.setId(caa.j);
                        LinearLayout linearLayout = this.Q0;
                        re3 re3Var = new re3(-2, -2);
                        re3Var.setMarginEnd(a24.X(6 * dh4.c().getDisplayMetrics().density));
                        linearLayout.addView(t3aVar, re3Var);
                        return t3aVar;
                    case 1:
                        return n7d.x(context, this);
                    case 2:
                        return n7d.w(context, this);
                    case 3:
                        return n7d.y(context, this);
                    case 4:
                        return n7d.A(context, this);
                    case 5:
                        eda edaVar = new eda(context, null);
                        edaVar.setChecked(false);
                        edaVar.setShowText(false);
                        this.Q0.addView(edaVar);
                        return edaVar;
                    default:
                        b9a b9aVar = new b9a(context, null);
                        float f = 28;
                        b9aVar.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        b9aVar.b(b9aVar.isChecked(), km4.y0.r(b9aVar));
                        b9aVar.setChecked(false);
                        this.Q0.addView(b9aVar);
                        return b9aVar;
                }
            }
        });
        TextView textView = new TextView(context);
        textView.setId(caa.g);
        textView.setLayoutParams(new re3(-2, -2));
        nte.i.b(textView, yq4.b);
        textView.setPadding(0, 0, 0, 0);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.L0 = textView;
        final int i2 = 2;
        this.M0 = ez3.O(3, new s16() { // from class: h7d
            @Override // defpackage.s16
            public final Object invoke() throws Resources.NotFoundException {
                switch (i2) {
                    case 0:
                        t3a t3aVar = new t3a(context);
                        t3aVar.setId(caa.j);
                        LinearLayout linearLayout = this.Q0;
                        re3 re3Var = new re3(-2, -2);
                        re3Var.setMarginEnd(a24.X(6 * dh4.c().getDisplayMetrics().density));
                        linearLayout.addView(t3aVar, re3Var);
                        return t3aVar;
                    case 1:
                        return n7d.x(context, this);
                    case 2:
                        return n7d.w(context, this);
                    case 3:
                        return n7d.y(context, this);
                    case 4:
                        return n7d.A(context, this);
                    case 5:
                        eda edaVar = new eda(context, null);
                        edaVar.setChecked(false);
                        edaVar.setShowText(false);
                        this.Q0.addView(edaVar);
                        return edaVar;
                    default:
                        b9a b9aVar = new b9a(context, null);
                        float f = 28;
                        b9aVar.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        b9aVar.b(b9aVar.isChecked(), km4.y0.r(b9aVar));
                        b9aVar.setChecked(false);
                        this.Q0.addView(b9aVar);
                        return b9aVar;
                }
            }
        });
        ImageView imageView = new ImageView(context);
        imageView.setId(caa.f);
        float f = 36;
        imageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        me4.o(6, dh4.c().getDisplayMetrics().density, imageView);
        this.N0 = imageView;
        this.O0 = ez3.O(3, new t2a(context, 28));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(caa.i);
        linearLayout.setLayoutParams(new re3(a24.X(0 * dh4.c().getDisplayMetrics().density), -1));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(8388627);
        this.P0 = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setId(caa.d);
        linearLayout2.setLayoutParams(new re3(-2, -2));
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setOnTouchListener(new cg3(new GestureDetector(context, new tz(16, this)), 8));
        this.Q0 = linearLayout2;
        final int i3 = 3;
        this.R0 = ez3.O(3, new s16() { // from class: h7d
            @Override // defpackage.s16
            public final Object invoke() throws Resources.NotFoundException {
                switch (i3) {
                    case 0:
                        t3a t3aVar = new t3a(context);
                        t3aVar.setId(caa.j);
                        LinearLayout linearLayout3 = this.Q0;
                        re3 re3Var = new re3(-2, -2);
                        re3Var.setMarginEnd(a24.X(6 * dh4.c().getDisplayMetrics().density));
                        linearLayout3.addView(t3aVar, re3Var);
                        return t3aVar;
                    case 1:
                        return n7d.x(context, this);
                    case 2:
                        return n7d.w(context, this);
                    case 3:
                        return n7d.y(context, this);
                    case 4:
                        return n7d.A(context, this);
                    case 5:
                        eda edaVar = new eda(context, null);
                        edaVar.setChecked(false);
                        edaVar.setShowText(false);
                        this.Q0.addView(edaVar);
                        return edaVar;
                    default:
                        b9a b9aVar = new b9a(context, null);
                        float f2 = 28;
                        b9aVar.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        b9aVar.b(b9aVar.isChecked(), km4.y0.r(b9aVar));
                        b9aVar.setChecked(false);
                        this.Q0.addView(b9aVar);
                        return b9aVar;
                }
            }
        });
        final int i4 = 4;
        this.S0 = ez3.O(3, new s16() { // from class: h7d
            @Override // defpackage.s16
            public final Object invoke() throws Resources.NotFoundException {
                switch (i4) {
                    case 0:
                        t3a t3aVar = new t3a(context);
                        t3aVar.setId(caa.j);
                        LinearLayout linearLayout3 = this.Q0;
                        re3 re3Var = new re3(-2, -2);
                        re3Var.setMarginEnd(a24.X(6 * dh4.c().getDisplayMetrics().density));
                        linearLayout3.addView(t3aVar, re3Var);
                        return t3aVar;
                    case 1:
                        return n7d.x(context, this);
                    case 2:
                        return n7d.w(context, this);
                    case 3:
                        return n7d.y(context, this);
                    case 4:
                        return n7d.A(context, this);
                    case 5:
                        eda edaVar = new eda(context, null);
                        edaVar.setChecked(false);
                        edaVar.setShowText(false);
                        this.Q0.addView(edaVar);
                        return edaVar;
                    default:
                        b9a b9aVar = new b9a(context, null);
                        float f2 = 28;
                        b9aVar.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        b9aVar.b(b9aVar.isChecked(), km4.y0.r(b9aVar));
                        b9aVar.setChecked(false);
                        this.Q0.addView(b9aVar);
                        return b9aVar;
                }
            }
        });
        final int i5 = 5;
        this.T0 = ez3.O(3, new s16() { // from class: h7d
            @Override // defpackage.s16
            public final Object invoke() throws Resources.NotFoundException {
                switch (i5) {
                    case 0:
                        t3a t3aVar = new t3a(context);
                        t3aVar.setId(caa.j);
                        LinearLayout linearLayout3 = this.Q0;
                        re3 re3Var = new re3(-2, -2);
                        re3Var.setMarginEnd(a24.X(6 * dh4.c().getDisplayMetrics().density));
                        linearLayout3.addView(t3aVar, re3Var);
                        return t3aVar;
                    case 1:
                        return n7d.x(context, this);
                    case 2:
                        return n7d.w(context, this);
                    case 3:
                        return n7d.y(context, this);
                    case 4:
                        return n7d.A(context, this);
                    case 5:
                        eda edaVar = new eda(context, null);
                        edaVar.setChecked(false);
                        edaVar.setShowText(false);
                        this.Q0.addView(edaVar);
                        return edaVar;
                    default:
                        b9a b9aVar = new b9a(context, null);
                        float f2 = 28;
                        b9aVar.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        b9aVar.b(b9aVar.isChecked(), km4.y0.r(b9aVar));
                        b9aVar.setChecked(false);
                        this.Q0.addView(b9aVar);
                        return b9aVar;
                }
            }
        });
        final int i6 = 6;
        this.U0 = ez3.O(3, new s16() { // from class: h7d
            @Override // defpackage.s16
            public final Object invoke() throws Resources.NotFoundException {
                switch (i6) {
                    case 0:
                        t3a t3aVar = new t3a(context);
                        t3aVar.setId(caa.j);
                        LinearLayout linearLayout3 = this.Q0;
                        re3 re3Var = new re3(-2, -2);
                        re3Var.setMarginEnd(a24.X(6 * dh4.c().getDisplayMetrics().density));
                        linearLayout3.addView(t3aVar, re3Var);
                        return t3aVar;
                    case 1:
                        return n7d.x(context, this);
                    case 2:
                        return n7d.w(context, this);
                    case 3:
                        return n7d.y(context, this);
                    case 4:
                        return n7d.A(context, this);
                    case 5:
                        eda edaVar = new eda(context, null);
                        edaVar.setChecked(false);
                        edaVar.setShowText(false);
                        this.Q0.addView(edaVar);
                        return edaVar;
                    default:
                        b9a b9aVar = new b9a(context, null);
                        float f2 = 28;
                        b9aVar.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        b9aVar.b(b9aVar.isChecked(), km4.y0.r(b9aVar));
                        b9aVar.setChecked(false);
                        this.Q0.addView(b9aVar);
                        return b9aVar;
                }
            }
        });
        final int i7 = 0;
        this.V0 = ez3.O(3, new s16() { // from class: h7d
            @Override // defpackage.s16
            public final Object invoke() throws Resources.NotFoundException {
                switch (i7) {
                    case 0:
                        t3a t3aVar = new t3a(context);
                        t3aVar.setId(caa.j);
                        LinearLayout linearLayout3 = this.Q0;
                        re3 re3Var = new re3(-2, -2);
                        re3Var.setMarginEnd(a24.X(6 * dh4.c().getDisplayMetrics().density));
                        linearLayout3.addView(t3aVar, re3Var);
                        return t3aVar;
                    case 1:
                        return n7d.x(context, this);
                    case 2:
                        return n7d.w(context, this);
                    case 3:
                        return n7d.y(context, this);
                    case 4:
                        return n7d.A(context, this);
                    case 5:
                        eda edaVar = new eda(context, null);
                        edaVar.setChecked(false);
                        edaVar.setShowText(false);
                        this.Q0.addView(edaVar);
                        return edaVar;
                    default:
                        b9a b9aVar = new b9a(context, null);
                        float f2 = 28;
                        b9aVar.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        b9aVar.b(b9aVar.isChecked(), km4.y0.r(b9aVar));
                        b9aVar.setChecked(false);
                        this.Q0.addView(b9aVar);
                        return b9aVar;
                }
            }
        });
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.X0 = shapeDrawable;
        RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(km4.y0.r(this).c().a.f), null, shapeDrawable);
        this.Y0 = rippleDrawable;
        this.Z0 = d7d.b;
        e7d.U.getClass();
        this.a1 = new m7d(t6d.b, this);
        this.b1 = new m7d(this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setMinHeight(a24.X(48 * dh4.c().getDisplayMetrics().density));
        setBackground(rippleDrawable);
        addView(imageView);
        addView(linearLayout);
        addView(linearLayout2);
        linearLayout.addView(textView);
        G();
    }

    public static AppCompatImageView A(Context context, n7d n7dVar) {
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setId(caa.c);
        appCompatImageView.setImageDrawable(gq3.b(appCompatImageView.getContext(), phc.G0));
        appCompatImageView.setImageTintList(ColorStateList.valueOf(n7dVar.getCurrentTheme().getIcon().i));
        n7dVar.Q0.addView(appCompatImageView);
        return appCompatImageView;
    }

    public static final void C(n7d n7dVar, e7d e7dVar) throws Resources.NotFoundException {
        n7dVar.getClass();
        n7dVar.setTitle(e7dVar.getTitle());
        Integer numB = e7dVar.b();
        n7dVar.setStartIcon(numB != null ? gq3.b(n7dVar.getContext(), numB.intValue()) : null);
        n7dVar.setDescription(e7dVar.c());
        n7dVar.setCounter(e7dVar.d());
        mge mgeVarE = e7dVar.e();
        n7dVar.setUpperText(mgeVarE != null ? mgeVarE.a(n7dVar.getContext()) : null);
        n7dVar.setEndView(e7dVar.f());
        n7dVar.setStartIconPadding(e7dVar.q());
        e7dVar.getItemId();
        n7dVar.setType(n7dVar.getModelItem().getType());
        n7dVar.setAvatar(e7dVar.s());
        n7dVar.G();
        n7dVar.requestLayout();
        n7dVar.invalidate();
    }

    public static void F(LinearLayout linearLayout, t97 t97Var) {
        if (t97Var.a()) {
            if (((View) t97Var.getValue()).getVisibility() == 0) {
                ek8.d(linearLayout, (View) t97Var.getValue(), -1);
            } else {
                linearLayout.removeView((View) t97Var.getValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final pda getCurrentTheme() {
        int iOrdinal = getThemeDepended().ordinal();
        if (iOrdinal == 0) {
            return km4.y0.r(this);
        }
        if (iOrdinal == 1) {
            return qda.a;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void setAvatar(r6d r6dVar) {
        mz9 mz9Var = (mz9) this.O0.getValue();
        mz9Var.setVisibility(r6dVar != null ? 0 : 8);
        mz9Var.setAvatarUrl(r6dVar != null ? r6dVar.a : null);
        mz9Var.g(r6dVar != null ? r6dVar.b : null, true);
        ek8.d(this, mz9Var, null);
    }

    private final void setupCounter(v6d v6dVar) {
        boolean zF = hhd.f(v6dVar, u6d.a);
        t97 t97Var = this.V0;
        if (zF) {
            t3a t3aVar = (t3a) t97Var.getValue();
            t3aVar.setVisibility(0);
            t3aVar.setAppearance(o3a.o);
            t3aVar.h();
            return;
        }
        if (v6dVar != null) {
            throw new NoWhenBranchMatchedException();
        }
        if (t97Var.a()) {
            ((t3a) t97Var.getValue()).setVisibility(8);
        }
    }

    private final void setupDescription(CharSequence charSequence) {
        TextView textView = (TextView) this.M0.getValue();
        textView.setVisibility(charSequence != null ? 0 : 8);
        textView.setText(charSequence);
        textView.setPadding(textView.getPaddingLeft(), a24.X(2 * dh4.c().getDisplayMetrics().density), textView.getPaddingRight(), textView.getPaddingBottom());
        ek8.d(this.P0, textView, null);
    }

    private final void setupEndText(CharSequence charSequence) {
        t97 t97Var = this.T0;
        if (t97Var.a()) {
            ((eda) t97Var.getValue()).setVisibility(8);
        }
        t97 t97Var2 = this.S0;
        if (t97Var2.a()) {
            ((AppCompatImageView) t97Var2.getValue()).setVisibility(8);
        }
        t97 t97Var3 = this.U0;
        if (t97Var3.a()) {
            ((b9a) t97Var3.getValue()).setVisibility(8);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.R0.getValue();
        appCompatTextView.setId(caa.n);
        appCompatTextView.setText(charSequence);
        appCompatTextView.setVisibility(0);
        appCompatTextView.setCompoundDrawablesRelative(null, null, null, null);
    }

    private final void setupUpperText(CharSequence charSequence) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.K0.getValue();
        appCompatTextView.setVisibility(charSequence != null ? 0 : 8);
        appCompatTextView.setText(charSequence);
        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), a24.X(2 * dh4.c().getDisplayMetrics().density));
        ek8.d(this.P0, appCompatTextView, 0);
    }

    public static AppCompatTextView w(Context context, n7d n7dVar) {
        int i;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(caa.b);
        appCompatTextView.setLayoutParams(new re3(-2, -2));
        nte.m.b(appCompatTextView, yq4.b);
        appCompatTextView.setMaxLines(2);
        int iOrdinal = n7dVar.Z0.ordinal();
        if (iOrdinal != 0) {
            i = iOrdinal != 3 ? n7dVar.getCurrentTheme().getText().f : n7dVar.getCurrentTheme().c().c.h;
        } else {
            n7dVar.getCurrentTheme().getText();
            i = -16745729;
        }
        appCompatTextView.setTextColor(i);
        appCompatTextView.setPadding(0, a24.X(2 * dh4.c().getDisplayMetrics().density), 0, 0);
        n7dVar.P0.addView(appCompatTextView);
        return appCompatTextView;
    }

    public static AppCompatTextView x(Context context, n7d n7dVar) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(caa.h);
        appCompatTextView.setLayoutParams(new re3(-2, -2));
        nte.o.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(n7dVar.getCurrentTheme().getText().f);
        n7dVar.P0.addView(appCompatTextView, 0);
        return appCompatTextView;
    }

    public static AppCompatTextView y(Context context, n7d n7dVar) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(caa.e);
        nte.l.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(l7d.$EnumSwitchMapping$0[n7dVar.Z0.ordinal()] == 1 ? n7dVar.getCurrentTheme().c().c.h : n7dVar.getCurrentTheme().getText().f);
        LinearLayout linearLayout = n7dVar.Q0;
        re3 re3Var = new re3(-2, -2);
        re3Var.setMarginEnd(a24.X(6 * dh4.c().getDisplayMetrics().density));
        linearLayout.addView(appCompatTextView, re3Var);
        return appCompatTextView;
    }

    public final void G() {
        int id;
        bf3 bf3VarP = a06.p(this);
        t97 t97Var = this.O0;
        if (ek8.L(t97Var)) {
            id = ((mz9) t97Var.getValue()).getId();
            og0 og0Var = new og0(((mz9) t97Var.getValue()).getId(), 4, bf3VarP);
            og0Var.D(0).e(a24.X(12 * dh4.c().getDisplayMetrics().density));
            og0Var.G(0);
            og0Var.e(0);
        } else {
            ImageView imageView = this.N0;
            id = imageView.getId();
            og0 og0Var2 = new og0(imageView.getId(), 4, bf3VarP);
            og0Var2.D(0).e(a24.X(12 * dh4.c().getDisplayMetrics().density));
            og0Var2.G(0);
            og0Var2.e(0);
        }
        og0 og0Var3 = new og0(this.P0.getId(), 4, bf3VarP);
        hw9 hw9VarC = og0Var3.C(id);
        float f = 12;
        hw9VarC.e(a24.X(dh4.c().getDisplayMetrics().density * f));
        float f2 = 10;
        og0Var3.G(0).e(a24.X(dh4.c().getDisplayMetrics().density * f2));
        hr1.q(f2, dh4.c().getDisplayMetrics().density, og0Var3.e(0));
        LinearLayout linearLayout = this.Q0;
        og0Var3.q(linearLayout.getId()).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        og0 og0Var4 = new og0(linearLayout.getId(), 4, bf3VarP);
        og0Var4.p(0).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        og0Var4.G(0);
        og0Var4.e(0);
        bf3VarP.a(this);
    }

    public final e7d getModelItem() {
        k77 k77Var = d1[0];
        return (e7d) this.a1.b;
    }

    public final j7d getThemeDepended() {
        k77 k77Var = d1[1];
        return (j7d) this.b1.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        pda currentTheme = getCurrentTheme();
        this.Y0.setColor(ColorStateList.valueOf(currentTheme.c().a.f));
        t97 t97Var = this.T0;
        if (t97Var.a()) {
            ((eda) t97Var.getValue()).onThemeChanged(currentTheme);
        }
        t97 t97Var2 = this.U0;
        if (t97Var2.a()) {
            ((b9a) t97Var2.getValue()).onThemeChanged(currentTheme);
        }
        t97 t97Var3 = this.V0;
        if (t97Var3.a()) {
            ((t3a) t97Var3.getValue()).f(currentTheme);
        }
        t97 t97Var4 = this.R0;
        if (t97Var4.a()) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) t97Var4.getValue();
            appCompatTextView.setTextColor(currentTheme.getText().f);
            qge.f(appCompatTextView, ColorStateList.valueOf(currentTheme.getIcon().i));
        }
        t97 t97Var5 = this.S0;
        if (t97Var5.a()) {
            ((AppCompatImageView) t97Var5.getValue()).setImageTintList(ColorStateList.valueOf(currentTheme.getIcon().i));
        }
        t97 t97Var6 = this.K0;
        if (t97Var6.a()) {
            ((AppCompatTextView) t97Var6.getValue()).setTextColor(currentTheme.getText().f);
        }
        int iOrdinal = getModelItem().getType().ordinal();
        t97 t97Var7 = this.M0;
        TextView textView = this.L0;
        ImageView imageView = this.N0;
        if (iOrdinal == 0) {
            textView.setTextColor(-16745729);
            if (t97Var7.a()) {
                ((TextView) t97Var7.getValue()).setTextColor(-16745729);
            }
            if (this.c1) {
                imageView.setImageTintList(null);
                return;
            } else {
                imageView.setImageTintList(ColorStateList.valueOf(-16745729));
                return;
            }
        }
        if (iOrdinal == 1) {
            textView.setTextColor(currentTheme.getText().e);
            if (t97Var7.a()) {
                ((TextView) t97Var7.getValue()).setTextColor(currentTheme.getText().f);
            }
            if (this.c1) {
                imageView.setImageTintList(null);
                return;
            } else {
                imageView.setImageTintList(ColorStateList.valueOf(currentTheme.getIcon().f));
                return;
            }
        }
        if (iOrdinal == 2) {
            textView.setTextColor(currentTheme.getText().b);
            if (t97Var7.a()) {
                ((TextView) t97Var7.getValue()).setTextColor(currentTheme.getText().f);
            }
            if (this.c1) {
                imageView.setImageTintList(null);
                return;
            } else {
                imageView.setImageTintList(ColorStateList.valueOf(currentTheme.getIcon().c));
                return;
            }
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            textView.setTextColor(currentTheme.getText().e);
            if (t97Var7.a()) {
                ((TextView) t97Var7.getValue()).setTextColor(currentTheme.getText().f);
            }
            imageView.setImageTintList(null);
            return;
        }
        textView.setTextColor(currentTheme.c().c.h);
        if (t97Var7.a()) {
            ((TextView) t97Var7.getValue()).setTextColor(currentTheme.c().c.h);
        }
        if (this.c1) {
            imageView.setImageTintList(null);
        } else {
            imageView.setImageTintList(ColorStateList.valueOf(currentTheme.c().b.f));
        }
    }

    public final void setCounter(v6d v6dVar) {
        setupCounter(v6dVar);
        requestLayout();
        invalidate();
    }

    public final void setDescription(mge mgeVar) {
        setupDescription(mgeVar != null ? mgeVar.a(getContext()) : null);
        requestLayout();
        invalidate();
    }

    public final void setDisableStartIconText(boolean z) {
        this.c1 = z;
        ImageView imageView = this.N0;
        if (z) {
            imageView.setImageTintList(null);
        } else {
            getCurrentTheme().getIcon();
            imageView.setImageTintList(ColorStateList.valueOf(-16745729));
        }
        requestLayout();
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setEndView(defpackage.b7d r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n7d.setEndView(b7d):void");
    }

    public final void setItemId(long j) {
    }

    public final void setModelItem(e7d e7dVar) {
        this.a1.o1(this, d1[0], e7dVar);
    }

    public final void setOnSwitchCheckedListener(i26 i26Var) {
        if (i26Var != null) {
            setOnSwitchListener(new wwc(23, i26Var));
        } else {
            setOnSwitchListener(null);
        }
    }

    public final void setOnSwitchListener(final k7d k7dVar) {
        t97 t97Var = this.T0;
        if (t97Var.a()) {
            this.W0 = k7dVar;
            if (k7dVar == null) {
                ((eda) t97Var.getValue()).setOnCheckedChangeListener(null);
            } else {
                ((eda) t97Var.getValue()).setOnCheckedChangeListener(null);
                ((eda) t97Var.getValue()).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: i7d
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        if (compoundButton.isPressed()) {
                            n7d n7dVar = this.a;
                            if (n7dVar.getModelItem().f() instanceof z6d) {
                                b7d b7dVarF = n7dVar.getModelItem().f();
                                z6d z6dVar = b7dVarF instanceof z6d ? (z6d) b7dVarF : null;
                                if (z6dVar == null || z6dVar.a != z) {
                                    b7d b7dVarF2 = n7dVar.getModelItem().f();
                                    z6d z6dVar2 = b7dVarF2 instanceof z6d ? (z6d) b7dVarF2 : null;
                                    if (z6dVar2 != null) {
                                        z6dVar2.a = z;
                                    }
                                }
                            }
                            k7dVar.A(n7dVar.getModelItem().getItemId(), z);
                        }
                    }
                });
            }
        }
    }

    @Override // defpackage.gdc
    public void setRippleMask(Shape shape) {
        this.X0.setShape(shape);
    }

    public final void setStartIcon(int i) {
        ImageView imageView = this.N0;
        imageView.setImageDrawable(gq3.b(getContext(), i));
        imageView.setVisibility(0);
        requestLayout();
        invalidate();
    }

    public final void setStartIconPadding(int i) {
        this.N0.setPadding(i, i, i, i);
    }

    public final void setThemeDepended(j7d j7dVar) {
        this.b1.o1(this, d1[1], j7dVar);
    }

    public final void setTitle(mge mgeVar) {
        this.L0.setText(mgeVar != null ? mgeVar.a(getContext()) : null);
        requestLayout();
        invalidate();
    }

    public final void setType(d7d d7dVar) {
        if (this.Z0 == d7dVar) {
            return;
        }
        this.Z0 = d7dVar;
        onThemeChanged(km4.y0.r(this));
        requestLayout();
        invalidate();
    }

    public final void setUpperText(mge mgeVar) {
        setupUpperText(mgeVar != null ? mgeVar.a(getContext()) : null);
        requestLayout();
        invalidate();
    }

    public final void setDescription(CharSequence charSequence) {
        setupDescription(charSequence);
        requestLayout();
        invalidate();
    }

    public final void setTitle(CharSequence charSequence) {
        this.L0.setText(charSequence);
        requestLayout();
        invalidate();
    }

    public final void setUpperText(CharSequence charSequence) {
        setupUpperText(charSequence);
        requestLayout();
        invalidate();
    }

    public final void setStartIcon(Drawable drawable) {
        ImageView imageView = this.N0;
        imageView.setImageDrawable(drawable);
        imageView.setVisibility(drawable != null ? 0 : 8);
        requestLayout();
        invalidate();
    }
}
