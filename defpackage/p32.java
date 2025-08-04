package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.BitSet;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.richvector.EnhancedVectorDrawable;

/* loaded from: classes2.dex */
public final class p32 extends ViewGroup implements mhe {
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final View E0;
    public final View F0;
    public final View G0;
    public final BitSet H0;
    public final BitSet I0;
    public final int J0;
    public final int K0;
    public final int L0;
    public final int M0;
    public final int N0;
    public final int O0;
    public final int P0;
    public final int Q0;
    public final int R0;
    public boolean S0;
    public final re T0;
    public long U0;
    public final kte V0;
    public final mz9 a;
    public final TextView b;
    public final dt4 c;
    public final dt4 o;
    public final TextView w0;
    public final np9 x0;
    public final View y0;
    public final t97 z0;

    public p32(Context context) {
        super(context, null, 0, 0);
        mz9 mz9Var = new mz9(context);
        mz9Var.setFocusable(0);
        this.a = mz9Var;
        TextView textView = new TextView(context);
        nte.F.b(textView, yq4.b);
        s59 s59Var = km4.y0;
        textView.setTextColor(s59Var.r(textView).getText().e);
        textView.setSingleLine();
        textView.setFallbackLineSpacing(false);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setFocusable(0);
        this.b = textView;
        dt4 dt4Var = new dt4(context);
        nge ngeVar = nte.H;
        ngeVar.b(dt4Var, yq4.b);
        dt4Var.setTextColor(s59Var.r(dt4Var).getText().f);
        dt4Var.setMaxLines(2);
        dt4Var.setFallbackLineSpacing(false);
        dt4Var.setEllipsize(truncateAt);
        dt4Var.setFocusable(0);
        fja.d(dt4Var);
        this.c = dt4Var;
        dt4 dt4Var2 = new dt4(context);
        ngeVar.b(dt4Var2, yq4.b);
        dt4Var2.setTextColor(s59Var.r(dt4Var2).getText().f);
        dt4Var2.setFallbackLineSpacing(false);
        dt4Var2.setMaxLines(2);
        dt4Var2.setEllipsize(truncateAt);
        dt4Var2.setFocusable(0);
        this.o = dt4Var2;
        TextView textView2 = new TextView(context);
        nte.G.b(textView2, yq4.b);
        textView2.setFallbackLineSpacing(false);
        textView2.setTextColor(s59Var.r(textView2).getText().h);
        textView2.setFocusable(0);
        this.w0 = textView2;
        np9 np9Var = new np9(context);
        np9Var.setFocusable(0);
        this.x0 = np9Var;
        View view = new View(context);
        view.setFocusable(0);
        this.y0 = view;
        final int i = 0;
        this.z0 = ez3.O(3, new s16(this) { // from class: n32
            public final /* synthetic */ p32 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        int i2 = phc.p;
                        p32 p32Var = this.b;
                        Drawable drawableB = gq3.b(p32Var.getContext(), i2);
                        js.D(drawableB, km4.y0.r(p32Var).getIcon().g);
                        return drawableB;
                    case 1:
                        int i3 = phc.k;
                        p32 p32Var2 = this.b;
                        Drawable drawableB2 = gq3.b(p32Var2.getContext(), i3);
                        km4.y0.r(p32Var2);
                        js.D(drawableB2, -16745729);
                        return drawableB2;
                    case 2:
                        int i4 = phc.i;
                        p32 p32Var3 = this.b;
                        Drawable drawableB3 = gq3.b(p32Var3.getContext(), i4);
                        km4.y0.r(p32Var3);
                        js.D(drawableB3, -16745729);
                        return drawableB3;
                    default:
                        return new RippleDrawable(ColorStateList.valueOf(km4.y0.r(this.b).c().a.f), null, new ColorDrawable(-1));
                }
            }
        });
        final int i2 = 1;
        this.A0 = ez3.O(3, new s16(this) { // from class: n32
            public final /* synthetic */ p32 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        int i22 = phc.p;
                        p32 p32Var = this.b;
                        Drawable drawableB = gq3.b(p32Var.getContext(), i22);
                        js.D(drawableB, km4.y0.r(p32Var).getIcon().g);
                        return drawableB;
                    case 1:
                        int i3 = phc.k;
                        p32 p32Var2 = this.b;
                        Drawable drawableB2 = gq3.b(p32Var2.getContext(), i3);
                        km4.y0.r(p32Var2);
                        js.D(drawableB2, -16745729);
                        return drawableB2;
                    case 2:
                        int i4 = phc.i;
                        p32 p32Var3 = this.b;
                        Drawable drawableB3 = gq3.b(p32Var3.getContext(), i4);
                        km4.y0.r(p32Var3);
                        js.D(drawableB3, -16745729);
                        return drawableB3;
                    default:
                        return new RippleDrawable(ColorStateList.valueOf(km4.y0.r(this.b).c().a.f), null, new ColorDrawable(-1));
                }
            }
        });
        final int i3 = 2;
        this.B0 = ez3.O(3, new s16(this) { // from class: n32
            public final /* synthetic */ p32 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        int i22 = phc.p;
                        p32 p32Var = this.b;
                        Drawable drawableB = gq3.b(p32Var.getContext(), i22);
                        js.D(drawableB, km4.y0.r(p32Var).getIcon().g);
                        return drawableB;
                    case 1:
                        int i32 = phc.k;
                        p32 p32Var2 = this.b;
                        Drawable drawableB2 = gq3.b(p32Var2.getContext(), i32);
                        km4.y0.r(p32Var2);
                        js.D(drawableB2, -16745729);
                        return drawableB2;
                    case 2:
                        int i4 = phc.i;
                        p32 p32Var3 = this.b;
                        Drawable drawableB3 = gq3.b(p32Var3.getContext(), i4);
                        km4.y0.r(p32Var3);
                        js.D(drawableB3, -16745729);
                        return drawableB3;
                    default:
                        return new RippleDrawable(ColorStateList.valueOf(km4.y0.r(this.b).c().a.f), null, new ColorDrawable(-1));
                }
            }
        });
        this.C0 = ez3.O(3, new x2(context, 18, this));
        final int i4 = 3;
        this.D0 = ez3.O(3, new s16(this) { // from class: n32
            public final /* synthetic */ p32 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        int i22 = phc.p;
                        p32 p32Var = this.b;
                        Drawable drawableB = gq3.b(p32Var.getContext(), i22);
                        js.D(drawableB, km4.y0.r(p32Var).getIcon().g);
                        return drawableB;
                    case 1:
                        int i32 = phc.k;
                        p32 p32Var2 = this.b;
                        Drawable drawableB2 = gq3.b(p32Var2.getContext(), i32);
                        km4.y0.r(p32Var2);
                        js.D(drawableB2, -16745729);
                        return drawableB2;
                    case 2:
                        int i42 = phc.i;
                        p32 p32Var3 = this.b;
                        Drawable drawableB3 = gq3.b(p32Var3.getContext(), i42);
                        km4.y0.r(p32Var3);
                        js.D(drawableB3, -16745729);
                        return drawableB3;
                    default:
                        return new RippleDrawable(ColorStateList.valueOf(km4.y0.r(this.b).c().a.f), null, new ColorDrawable(-1));
                }
            }
        });
        View view2 = new View(context);
        Drawable drawableB = gq3.b(view2.getContext(), phc.C1);
        js.D(drawableB, s59Var.r(view2).getIcon().g);
        view2.setBackground(drawableB);
        view2.setFocusable(0);
        this.E0 = view2;
        View view3 = new View(context);
        Drawable drawableB2 = gq3.b(view3.getContext(), phc.s1);
        js.D(drawableB2, s59Var.r(view3).getIcon().g);
        view3.setBackground(drawableB2);
        view3.setFocusable(0);
        this.F0 = view3;
        View view4 = new View(context);
        view4.setBackground(new ColorDrawable(-16711936));
        view4.setFocusable(0);
        this.G0 = view4;
        BitSet bitSet = new BitSet(8);
        this.H0 = bitSet;
        BitSet bitSet2 = new BitSet(8);
        this.I0 = bitSet2;
        this.J0 = 1;
        this.K0 = 2;
        this.L0 = 3;
        this.M0 = 4;
        this.N0 = 5;
        this.O0 = 6;
        this.P0 = 7;
        this.Q0 = 8;
        this.R0 = 9;
        this.T0 = new re(8, this);
        kte kteVar = new kte(s59Var.n(context).g(), new hd1(5));
        int iX = a24.X(20 * dh4.c().getDisplayMetrics().density);
        kteVar.setBounds(0, 0, iX, iX);
        kteVar.setCallback(this);
        this.V0 = kteVar;
        setBackground(getRippleDrawable());
        addView(mz9Var);
        addView(textView, -1, -2);
        addView(dt4Var, -1, -2);
        addView(dt4Var2, -1, -2);
        addView(textView2);
        addView(view3);
        addView(np9Var);
        addView(view);
        addView(view2);
        addView(view4);
        float f = 6;
        float f2 = 10;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bitSet.set(0, bitSet.size(), true);
        bitSet2.set(0, bitSet2.size(), false);
    }

    private final RippleDrawable getRippleDrawable() {
        return (RippleDrawable) this.D0.getValue();
    }

    public final boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        dt4 dt4Var = this.c;
        return dt4Var.getPaint().measureText(str) > ((float) dt4Var.getMeasuredWidth());
    }

    public final boolean b(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        TextView textView = this.b;
        return textView.getPaint().measureText(str) > ((float) textView.getMeasuredWidth());
    }

    public final void c(BitSet bitSet, boolean z) {
        bitSet.set(0, z);
    }

    public final void d(CharSequence charSequence, Long l) {
        mz9 mz9Var = this.a;
        mz9Var.setAvatarUrl(null);
        mz9Var.g(new ub0(charSequence == null ? "" : charSequence, l.longValue()), true);
        this.H0.set(0, true);
        this.I0.set(0, (charSequence == null || h0e.c0(charSequence)) ? false : true);
        requestLayout();
    }

    public final void e(BitSet bitSet, boolean z) {
        bitSet.set(this.M0, z);
    }

    public final void f(int i, boolean z) {
        np9 np9Var = this.x0;
        mp9 mp9Var = np9Var.o;
        int i2 = mp9Var.a;
        mp9 mp9VarA = mp9.a(mp9Var, i, false, false, false, 14);
        np9Var.o = mp9VarA;
        if (i2 != i) {
            BitSet bitSet = np9Var.w0;
            int i3 = np9Var.y0;
            boolean z2 = z && bitSet.get(i3);
            t3a t3aVar = np9Var.B0;
            t3aVar.g(mp9VarA.a, z2);
            t3aVar.setAppearance(mp9VarA.d ? o3a.c : o3a.a);
            bitSet.set(i3, mp9VarA.e);
            np9Var.requestLayout();
        }
        BitSet bitSet2 = this.I0;
        int i4 = this.M0;
        bitSet2.set(i4, bitSet2.get(i4) || i > 0);
        e(this.H0, true);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        onThemeChanged(km4.y0.r(this));
        if (this.o.getVisibility() == 0) {
            this.V0.start();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        BitSet bitSet = this.H0;
        bitSet.set(0, bitSet.size(), true);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V0.stop();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        dt4 dt4Var = this.o;
        if (dt4Var.getVisibility() == 0) {
            Rect bottomLineRect = dt4Var.getBottomLineRect();
            if (bottomLineRect.isEmpty()) {
                return;
            }
            bottomLineRect.offset(dt4Var.getLeft(), dt4Var.getTop());
            float f = bottomLineRect.right;
            kte kteVar = this.V0;
            float f2 = bottomLineRect.top;
            int iSave = canvas.save();
            canvas.translate(f - kteVar.getBounds().width(), f2);
            try {
                kteVar.draw(canvas);
                canvas.restoreToCount(iSave);
                kteVar.start();
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int iP;
        int iP2;
        int iC;
        mz9 mz9Var = this.a;
        int measuredHeight = (int) ((((getMeasuredHeight() - (getPaddingBottom() + getPaddingTop())) / 2.0f) + getPaddingTop()) - (mz9Var.getMeasuredWidth() / 2.0f));
        BitSet bitSet = this.I0;
        int iC2 = 0;
        if (bitSet.get(0)) {
            xy6.z(getPaddingStart(), measuredHeight, getPaddingStart() + mz9Var.getMeasuredWidth(), mz9Var.getMeasuredHeight() + measuredHeight, this.a, this);
        }
        float f = 12;
        int iC3 = me4.c(f, dh4.c().getDisplayMetrics().density, mz9Var.getMeasuredWidth() + getPaddingStart());
        boolean z2 = bitSet.get(this.J0);
        TextView textView = this.b;
        if (z2) {
            xy6.z(iC3, getPaddingTop(), textView.getMeasuredWidth() + iC3, textView.getMeasuredHeight() + getPaddingTop(), textView, this);
        }
        View view = this.F0;
        int measuredHeight2 = (int) (((textView.getMeasuredHeight() / 2.0f) + textView.getTop()) - (view.getMeasuredHeight() / 2.0f));
        if (bitSet.get(this.P0)) {
            if (z2) {
                iC = me4.c(4, dh4.c().getDisplayMetrics().density, textView.getMeasuredWidth());
            } else {
                iC = 0;
            }
            int i5 = iC + iC3;
            if (z2) {
                iC2 = me4.c(4, dh4.c().getDisplayMetrics().density, textView.getMeasuredWidth());
            }
            xy6.z(i5, measuredHeight2, view.getMeasuredWidth() + iC3 + iC2, view.getMeasuredHeight() + measuredHeight2, view, this);
        }
        int iC4 = me4.c(f, dh4.c().getDisplayMetrics().density, mz9Var.getMeasuredWidth() + getPaddingStart());
        float f2 = 2;
        int iC5 = me4.c(f2, dh4.c().getDisplayMetrics().density, textView.getBottom());
        if (bitSet.get(this.K0)) {
            dt4 dt4Var = this.c;
            xy6.z(iC4, iC5, dt4Var.getMeasuredWidth() + iC4, this.c.getMeasuredHeight() + iC5, dt4Var, this);
        }
        if (bitSet.get(this.R0)) {
            dt4 dt4Var2 = this.o;
            xy6.z(iC4, iC5, dt4Var2.getMeasuredWidth() + iC4, this.o.getMeasuredHeight() + iC5, dt4Var2, this);
        }
        int measuredWidth2 = getMeasuredWidth() - getPaddingEnd();
        View view2 = this.E0;
        int measuredHeight3 = (int) (((textView.getMeasuredHeight() / 2.0f) + textView.getTop()) - (view2.getMeasuredHeight() / 2.0f));
        int i6 = this.O0;
        if (bitSet.get(i6)) {
            xy6.z(measuredWidth2 - view2.getMeasuredWidth(), measuredHeight3, measuredWidth2, view2.getMeasuredHeight() + measuredHeight3, view2, this);
        }
        if (bitSet.get(i6)) {
            measuredWidth = me4.p(4, dh4.c().getDisplayMetrics().density, measuredWidth2 - view2.getMeasuredWidth());
        } else {
            measuredWidth = getMeasuredWidth() - getPaddingEnd();
        }
        int i7 = measuredWidth;
        TextView textView2 = this.w0;
        int measuredHeight4 = (int) (((textView.getMeasuredHeight() / 2.0f) + textView.getTop()) - (textView2.getMeasuredHeight() / 2.0f));
        int i8 = this.L0;
        if (bitSet.get(i8)) {
            xy6.z(i7 - textView2.getMeasuredWidth(), measuredHeight4, i7, textView2.getMeasuredHeight() + measuredHeight4, textView2, this);
        }
        if (bitSet.get(i8)) {
            iP = me4.p(f2, dh4.c().getDisplayMetrics().density, i7 - textView2.getMeasuredWidth());
        } else {
            iP = i7;
        }
        View view3 = this.y0;
        int measuredHeight5 = (int) (((textView.getMeasuredHeight() / 2.0f) + textView.getTop()) - (view3.getMeasuredHeight() / 2.0f));
        if (bitSet.get(this.N0)) {
            xy6.z(iP - view3.getMeasuredWidth(), measuredHeight5, iP, view3.getMeasuredHeight() + measuredHeight5, view3, this);
        }
        int measuredWidth3 = getMeasuredWidth() - getPaddingEnd();
        int i9 = this.M0;
        boolean z3 = bitSet.get(i9);
        np9 np9Var = this.x0;
        if (z3) {
            int iP3 = me4.p(1, dh4.c().getDisplayMetrics().density, iC5);
            np9 np9Var2 = this.x0;
            xy6.z(measuredWidth3 - np9Var2.getMeasuredWidth(), iP3, measuredWidth3, np9Var.getMeasuredHeight() + iP3, np9Var2, this);
        }
        if (bitSet.get(i9)) {
            iP2 = me4.p(4, dh4.c().getDisplayMetrics().density, measuredWidth3 - np9Var.getMeasuredWidth());
        } else {
            iP2 = measuredWidth3;
        }
        if (bitSet.get(this.Q0)) {
            View view4 = this.G0;
            xy6.z(iP2 - view4.getMeasuredWidth(), iC5, iP2, view4.getMeasuredHeight() + iC5, view4, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0460  */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v29 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r31, int r32) {
        /*
            Method dump skipped, instructions count: 1191
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p32.onMeasure(int, int):void");
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        this.a.onThemeChanged(pdaVar);
        TextView textView = this.b;
        textView.setTextColor(pdaVar.getText().e);
        cfe text = pdaVar.getText();
        dt4 dt4Var = this.c;
        dt4Var.setTextColor(text.f);
        TextView textView2 = this.w0;
        textView2.setTextColor(pdaVar.getText().h);
        this.x0.onThemeChanged(pdaVar);
        js.D(this.E0.getBackground(), pdaVar.getIcon().g);
        js.D(this.F0.getBackground(), pdaVar.getIcon().g);
        t97 t97Var = this.A0;
        t97 t97Var2 = t97Var.a() ? t97Var : null;
        if (t97Var2 != null && (drawable4 = (Drawable) t97Var2.getValue()) != null) {
            js.D(drawable4, -16745729);
        }
        t97 t97Var3 = this.z0;
        if (!t97Var3.a()) {
            t97Var3 = null;
        }
        if (t97Var3 != null && (drawable3 = (Drawable) t97Var3.getValue()) != null) {
            js.D(drawable3, pdaVar.getIcon().g);
        }
        if (!t97Var.a()) {
            t97Var = null;
        }
        if (t97Var != null && (drawable2 = (Drawable) t97Var.getValue()) != null) {
            js.D(drawable2, -16745729);
        }
        t97 t97Var4 = this.B0;
        if (!t97Var4.a()) {
            t97Var4 = null;
        }
        if (t97Var4 != null && (drawable = (Drawable) t97Var4.getValue()) != null) {
            js.D(drawable, -16745729);
        }
        t97 t97Var5 = this.C0;
        if (!t97Var5.a()) {
            t97Var5 = null;
        }
        Drawable drawable5 = t97Var5 != null ? (Drawable) t97Var5.getValue() : null;
        EnhancedVectorDrawable enhancedVectorDrawable = drawable5 instanceof EnhancedVectorDrawable ? (EnhancedVectorDrawable) drawable5 : null;
        if (enhancedVectorDrawable != null) {
            xs7.P(enhancedVectorDrawable, "error", pdaVar.b().a.e);
        }
        getRippleDrawable().setColor(ColorStateList.valueOf(pdaVar.c().a.f));
        CharSequence text2 = textView.getText();
        Spanned spanned = text2 instanceof Spanned ? (Spanned) text2 : null;
        Object[] spans = spanned != null ? spanned.getSpans(0, textView.getText().length(), mhe.class) : null;
        if (spans == null) {
            spans = new mhe[0];
        }
        for (Object obj : spans) {
            mhe mheVar = (mhe) obj;
            mheVar.onThemeChanged(pdaVar);
            tge.b(textView, mheVar);
        }
        CharSequence text3 = dt4Var.getText();
        Spanned spanned2 = text3 instanceof Spanned ? (Spanned) text3 : null;
        Object[] spans2 = spanned2 != null ? spanned2.getSpans(0, dt4Var.getText().length(), mhe.class) : null;
        if (spans2 == null) {
            spans2 = new mhe[0];
        }
        for (Object obj2 : spans2) {
            mhe mheVar2 = (mhe) obj2;
            mheVar2.onThemeChanged(pdaVar);
            tge.b(dt4Var, mheVar2);
        }
        CharSequence text4 = textView2.getText();
        Spanned spanned3 = text4 instanceof Spanned ? (Spanned) text4 : null;
        Object[] spans3 = spanned3 != null ? spanned3.getSpans(0, textView2.getText().length(), mhe.class) : null;
        if (spans3 == null) {
            spans3 = new mhe[0];
        }
        for (Object obj3 : spans3) {
            mhe mheVar3 = (mhe) obj3;
            mheVar3.onThemeChanged(pdaVar);
            tge.b(textView2, mheVar3);
        }
        this.V0.onThemeChanged(pdaVar);
        pda pdaVarR = km4.y0.r(this);
        dt4 dt4Var2 = this.o;
        CharSequence text5 = dt4Var2.getText();
        Spanned spanned4 = text5 instanceof Spanned ? (Spanned) text5 : null;
        Object[] spans4 = spanned4 != null ? spanned4.getSpans(0, dt4Var2.getText().length(), mhe.class) : null;
        if (spans4 == null) {
            spans4 = new mhe[0];
        }
        for (Object obj4 : spans4) {
            mhe mheVar4 = (mhe) obj4;
            mheVar4.onThemeChanged(pdaVarR);
            tge.b(dt4Var2, mheVar4);
        }
        invalidate();
    }

    public final void setAvatar(Uri uri) {
        String string = uri != null ? uri.toString() : null;
        mz9 mz9Var = this.a;
        mz9Var.setAvatarUrl(string);
        mz9Var.g(null, true);
        this.H0.set(0, true);
        this.I0.set(0, uri != null);
        requestLayout();
    }

    public final void setAvatarClickListener(View.OnClickListener onClickListener) {
        a24.Z(this.a, 300L, onClickListener);
    }

    public final void setCall(CharSequence charSequence) {
        BitSet bitSet = this.I0;
        boolean z = charSequence == null || h0e.c0(charSequence);
        int i = this.Q0;
        bitSet.set(i, !z);
        this.H0.set(i, true);
        requestLayout();
    }

    public final void setCallBadge(boolean z) {
        this.a.setCallBadgeVisibility(z);
        c(this.H0, true);
        requestLayout();
    }

    public final void setMention(boolean z) {
        this.x0.c(z);
        BitSet bitSet = this.I0;
        e(bitSet, bitSet.get(this.M0) || z);
        e(this.H0, true);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setMuted(boolean r13) {
        /*
            r12 = this;
            java.util.BitSet r0 = r12.I0
            int r1 = r12.P0
            r0.set(r1, r13)
            java.util.BitSet r2 = r12.H0
            boolean r3 = r2.get(r1)
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L25
            android.view.View r3 = r12.F0
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L1b
            r3 = r5
            goto L1c
        L1b:
            r3 = r4
        L1c:
            boolean r6 = r0.get(r1)
            if (r3 == r6) goto L23
            goto L25
        L23:
            r3 = r4
            goto L26
        L25:
            r3 = r5
        L26:
            r2.set(r1, r3)
            np9 r1 = r12.x0
            mp9 r6 = r1.o
            boolean r3 = r6.d
            r7 = 0
            r11 = 7
            r8 = 0
            r9 = 0
            r10 = r13
            mp9 r6 = defpackage.mp9.a(r6, r7, r8, r9, r10, r11)
            r1.o = r6
            if (r3 == r13) goto L45
            s59 r3 = defpackage.km4.y0
            pda r3 = r3.r(r1)
            r1.b(r13, r3)
        L45:
            int r1 = r12.M0
            boolean r3 = r0.get(r1)
            if (r3 != 0) goto L4f
            if (r13 == 0) goto L50
        L4f:
            r4 = r5
        L50:
            r0.set(r1, r4)
            r2.set(r1, r5)
            r12.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p32.setMuted(boolean):void");
    }

    public final void setOnline(boolean z) {
        this.a.setOnlineBadgeVisibility(z);
        c(this.H0, true);
        requestLayout();
    }

    public final void setPinned(boolean z) {
        this.I0.set(this.O0, z);
        requestLayout();
    }

    public final void setReaction(boolean z) {
        this.x0.d(z);
        BitSet bitSet = this.I0;
        e(bitSet, bitSet.get(this.M0) || z);
        e(this.H0, true);
        requestLayout();
    }

    public final void setStatus(o32 o32Var) {
        Drawable drawable;
        View view = this.y0;
        int iOrdinal = o32Var.ordinal();
        if (iOrdinal == 0) {
            drawable = null;
        } else if (iOrdinal == 1) {
            drawable = (Drawable) this.z0.getValue();
        } else if (iOrdinal == 2) {
            drawable = (Drawable) this.A0.getValue();
        } else if (iOrdinal == 3) {
            drawable = (Drawable) this.B0.getValue();
        } else {
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            drawable = (Drawable) this.C0.getValue();
        }
        view.setBackground(drawable);
        BitSet bitSet = this.I0;
        boolean z = view.getBackground() != null;
        int i = this.N0;
        bitSet.set(i, z);
        this.H0.set(i, (view.getVisibility() == 0) != bitSet.get(i));
        requestLayout();
    }

    public final void setSubtitle(CharSequence charSequence) {
        dt4 dt4Var = this.c;
        CharSequence text = dt4Var.getText();
        BitSet bitSet = this.H0;
        int i = this.K0;
        boolean z = true;
        if (text != charSequence) {
            dt4Var.setText(charSequence);
            bitSet.set(i, true);
        }
        BitSet bitSet2 = this.I0;
        bitSet2.set(i, (charSequence == null || h0e.c0(charSequence) || bitSet2.get(this.R0)) ? false : true);
        if (!bitSet.get(i)) {
            if (bitSet2.get(i) == (dt4Var.getVisibility() == 0)) {
                z = false;
            }
        }
        bitSet.set(i, z);
        pda pdaVarR = km4.y0.r(this);
        CharSequence text2 = dt4Var.getText();
        Spanned spanned = text2 instanceof Spanned ? (Spanned) text2 : null;
        Object[] spans = spanned != null ? spanned.getSpans(0, dt4Var.getText().length(), mhe.class) : null;
        if (spans == null) {
            spans = new mhe[0];
        }
        for (Object obj : spans) {
            mhe mheVar = (mhe) obj;
            mheVar.onThemeChanged(pdaVarR);
            tge.b(dt4Var, mheVar);
        }
        requestLayout();
    }

    public final void setTime(CharSequence charSequence) {
        TextView textView = this.w0;
        CharSequence text = textView.getText();
        BitSet bitSet = this.H0;
        int i = this.L0;
        boolean z = true;
        if (text != charSequence) {
            textView.setText(charSequence);
            bitSet.set(i, true);
        }
        BitSet bitSet2 = this.I0;
        bitSet2.set(i, (charSequence == null || h0e.c0(charSequence)) ? false : true);
        if (!bitSet.get(i)) {
            if (bitSet2.get(i) == (textView.getVisibility() == 0)) {
                z = false;
            }
        }
        bitSet.set(i, z);
        requestLayout();
    }

    public final void setTitle(CharSequence charSequence) {
        TextView textView = this.b;
        CharSequence text = textView.getText();
        BitSet bitSet = this.H0;
        int i = this.J0;
        boolean z = true;
        if (text != charSequence) {
            textView.setText(charSequence);
            bitSet.set(i, true);
        }
        BitSet bitSet2 = this.I0;
        bitSet2.set(i, (charSequence == null || h0e.c0(charSequence)) ? false : true);
        if (!bitSet.get(i)) {
            if (bitSet2.get(i) == (textView.getVisibility() == 0)) {
                z = false;
            }
        }
        bitSet.set(i, z);
        pda pdaVarR = km4.y0.r(this);
        CharSequence text2 = textView.getText();
        Spanned spanned = text2 instanceof Spanned ? (Spanned) text2 : null;
        Object[] spans = spanned != null ? spanned.getSpans(0, textView.getText().length(), mhe.class) : null;
        if (spans == null) {
            spans = new mhe[0];
        }
        for (Object obj : spans) {
            mhe mheVar = (mhe) obj;
            mheVar.onThemeChanged(pdaVarR);
            tge.b(textView, mheVar);
        }
        requestLayout();
    }

    public final void setTyping(CharSequence charSequence) {
        dt4 dt4Var = this.o;
        CharSequence text = dt4Var.getText();
        BitSet bitSet = this.H0;
        int i = this.R0;
        boolean z = true;
        if (text != charSequence) {
            dt4Var.setText(charSequence);
            this.V0.start();
            bitSet.set(i, true);
        }
        BitSet bitSet2 = this.I0;
        bitSet2.set(i, (charSequence == null || h0e.c0(charSequence)) ? false : true);
        dt4 dt4Var2 = this.c;
        CharSequence text2 = dt4Var2.getText();
        bitSet2.set(this.K0, (text2 == null || h0e.c0(text2) || bitSet2.get(i)) ? false : true);
        if (!bitSet.get(i)) {
            if (bitSet2.get(i) == (dt4Var2.getVisibility() == 0)) {
                z = false;
            }
        }
        bitSet.set(i, z);
        pda pdaVarR = km4.y0.r(this);
        CharSequence text3 = dt4Var.getText();
        Spanned spanned = text3 instanceof Spanned ? (Spanned) text3 : null;
        Object[] spans = spanned != null ? spanned.getSpans(0, dt4Var.getText().length(), mhe.class) : null;
        if (spans == null) {
            spans = new mhe[0];
        }
        for (Object obj : spans) {
            mhe mheVar = (mhe) obj;
            mheVar.onThemeChanged(pdaVarR);
            tge.b(dt4Var, mheVar);
        }
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setVerified(boolean r5) {
        /*
            r4 = this;
            android.widget.TextView r0 = r4.b
            float r1 = defpackage.tge.e(r0)
            int r1 = defpackage.xy6.C(r1)
            r2 = 0
            if (r5 == 0) goto L1a
            b1f r3 = defpackage.tge.a(r0)
            if (r3 == 0) goto L16
            int r3 = r3.a
            goto L17
        L16:
            r3 = r2
        L17:
            if (r3 != r1) goto L1a
            return
        L1a:
            if (r5 == 0) goto L36
            b1f r5 = defpackage.tge.a(r0)
            if (r5 == 0) goto L24
            int r2 = r5.a
        L24:
            if (r2 == r1) goto L36
            b1f r5 = new b1f
            android.content.Context r4 = r4.getContext()
            hd1 r2 = new hd1
            r3 = 6
            r2.<init>(r3)
            r5.<init>(r4, r1, r2)
            goto L37
        L36:
            r5 = 0
        L37:
            defpackage.tge.d(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p32.setVerified(boolean):void");
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.V0;
    }
}
