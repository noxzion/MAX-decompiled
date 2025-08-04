package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.List;

/* loaded from: classes2.dex */
public final class ubd extends ViewGroup implements i04, yxc, wfe, jg6, i0c, zq8, mha, vxc, jf7 {
    public boolean A0;
    public final t97 B0;
    public final t97 C0;
    public final zxc D0;
    public xz2 E0;
    public final ts8 F0;
    public final t97 G0;
    public final t97 H0;
    public final t97 I0;
    public final t97 J0;
    public final h04 K0;
    public final nzb a;
    public final uq8 b;
    public final nha c;
    public final txc o;
    public final u16 w0;
    public dr0 x0;
    public final Paint y0;
    public final Rect z0;

    public ubd(final Context context, h87 h87Var) {
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        nha nhaVar = new nha();
        txc txcVar = new txc();
        super(context);
        this.a = nzbVar;
        this.b = uq8Var;
        this.c = nhaVar;
        this.o = txcVar;
        this.w0 = h87Var;
        s59 s59Var = km4.y0;
        this.x0 = s59Var.r(this).a().a(true);
        Paint paint = new Paint(1);
        paint.setColor(getInternalBubbleBackgroundColor());
        this.y0 = paint;
        this.z0 = new Rect();
        final int i = 0;
        this.B0 = ez3.O(3, new s16(this) { // from class: sbd
            public final /* synthetic */ ubd b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i2 = i;
                ubd ubdVar = this.b;
                switch (i2) {
                    case 0:
                        return ubd.b(ubdVar);
                    default:
                        return ubd.i(ubdVar);
                }
            }
        });
        final int i2 = 1;
        this.C0 = ez3.O(3, new s16(this) { // from class: sbd
            public final /* synthetic */ ubd b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = i2;
                ubd ubdVar = this.b;
                switch (i22) {
                    case 0:
                        return ubd.b(ubdVar);
                    default:
                        return ubd.i(ubdVar);
                }
            }
        });
        this.D0 = new zxc(this);
        ts8 ts8Var = new ts8(context);
        ts8Var.setId(a7a.N);
        ts8Var.setLinkLongClickListener(new sic(10, this));
        ts8Var.setOnLongClickListener(new wk0(8, this));
        final int i3 = 0;
        ts8Var.setSingleClickAction(new Runnable(this) { // from class: tbd
            public final /* synthetic */ ubd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        ((View) this.b.getParent()).performClick();
                        break;
                    default:
                        ((View) this.b.getParent()).performClick();
                        break;
                }
            }
        });
        final int i4 = 1;
        ts8Var.setTryToSingleClickAction(new Runnable(this) { // from class: tbd
            public final /* synthetic */ ubd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        ((View) this.b.getParent()).performClick();
                        break;
                    default:
                        ((View) this.b.getParent()).performClick();
                        break;
                }
            }
        });
        this.F0 = ts8Var;
        this.G0 = ez3.O(3, new s16() { // from class: rbd
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        xp6 xp6Var = new xp6(context);
                        this.addView(xp6Var, new ViewGroup.LayoutParams(-2, -2));
                        return xp6Var;
                    case 1:
                        return ubd.a(context, this);
                    case 2:
                        return ubd.h(context, this);
                    default:
                        return ubd.d(context, this);
                }
            }
        });
        final int i5 = 2;
        this.H0 = ez3.O(3, new s16() { // from class: rbd
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        xp6 xp6Var = new xp6(context);
                        this.addView(xp6Var, new ViewGroup.LayoutParams(-2, -2));
                        return xp6Var;
                    case 1:
                        return ubd.a(context, this);
                    case 2:
                        return ubd.h(context, this);
                    default:
                        return ubd.d(context, this);
                }
            }
        });
        final int i6 = 3;
        this.I0 = ez3.O(3, new s16() { // from class: rbd
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        xp6 xp6Var = new xp6(context);
                        this.addView(xp6Var, new ViewGroup.LayoutParams(-2, -2));
                        return xp6Var;
                    case 1:
                        return ubd.a(context, this);
                    case 2:
                        return ubd.h(context, this);
                    default:
                        return ubd.d(context, this);
                }
            }
        });
        final int i7 = 0;
        this.J0 = ez3.O(3, new s16() { // from class: rbd
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        xp6 xp6Var = new xp6(context);
                        this.addView(xp6Var, new ViewGroup.LayoutParams(-2, -2));
                        return xp6Var;
                    case 1:
                        return ubd.a(context, this);
                    case 2:
                        return ubd.h(context, this);
                    default:
                        return ubd.d(context, this);
                }
            }
        });
        h04 h04Var = new h04(context);
        h04Var.setBackgroundEnabled$message_list_release(false);
        this.K0 = h04Var;
        nzbVar.b = this;
        uq8Var.b = this;
        txcVar.b = this;
        addView(ts8Var, new ViewGroup.LayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
        setClipChildren(true);
        setClickable(true);
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        lu7 lu7Var = on8.y;
        pda pdaVarR = s59Var.r(this);
        lu7Var.getClass();
        setBackground(lu7.g(pdaVarR));
        setTransitionGroup(true);
    }

    public static AppCompatTextView a(Context context, ubd ubdVar) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        nge ngeVar = nte.a;
        jp2.k.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(ubdVar.getAdditionalTextColor());
        appCompatTextView.setEmojiCompatEnabled(false);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        ubdVar.addView(appCompatTextView, new ViewGroup.LayoutParams(-2, -2));
        return appCompatTextView;
    }

    public static RippleDrawable b(ubd ubdVar) {
        float f = dh4.c().getDisplayMetrics().density * 12.0f;
        int internalBubbleBackgroundContentColor = ubdVar.getInternalBubbleBackgroundContentColor();
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = f;
        }
        return new RippleDrawable(ColorStateList.valueOf(internalBubbleBackgroundContentColor), null, new ShapeDrawable(new RoundRectShape(fArr, null, null)));
    }

    public static AppCompatTextView d(Context context, ubd ubdVar) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        nge ngeVar = nte.a;
        jp2.f.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(ubdVar.getAdditionalTextColor());
        appCompatTextView.setEmojiCompatEnabled(false);
        appCompatTextView.setMaxLines(5);
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        ubdVar.addView(appCompatTextView, new ViewGroup.LayoutParams(-2, -2));
        return appCompatTextView;
    }

    private final int getAdditionalTextColor() {
        return this.x0.b.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShapeDrawable getBorderDrawable() {
        return (ShapeDrawable) this.C0.getValue();
    }

    private final int getInternalBubbleBackgroundBorderColor() {
        return this.x0.d.c;
    }

    private final int getInternalBubbleBackgroundColor() {
        return this.x0.a.h;
    }

    private final int getInternalBubbleBackgroundContentColor() {
        km4.y0.r(this).c().a.getClass();
        return -1907998;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RippleDrawable getRippleDrawable() {
        return (RippleDrawable) this.B0.getValue();
    }

    private final int getTitleColor() {
        return this.x0.b.d;
    }

    public static AppCompatTextView h(Context context, ubd ubdVar) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        nge ngeVar = nte.a;
        jp2.i.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(ubdVar.getTitleColor());
        appCompatTextView.setEmojiCompatEnabled(false);
        appCompatTextView.setMaxLines(3);
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        ubdVar.addView(appCompatTextView, new ViewGroup.LayoutParams(-2, -2));
        return appCompatTextView;
    }

    public static ShapeDrawable i(ubd ubdVar) {
        float f = dh4.c().getDisplayMetrics().density * 12.0f;
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = f;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(ubdVar.getInternalBubbleBackgroundBorderColor());
        shapeDrawable.getPaint().setStrokeWidth(dh4.c().getDisplayMetrics().density * 1.0f);
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        return shapeDrawable;
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        this.b.c(dr0Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        RippleDrawable rippleDrawable = getRippleDrawable();
        Rect rect = this.z0;
        rippleDrawable.setBounds(rect);
        getRippleDrawable().draw(canvas);
        getBorderDrawable().setBounds(rect);
        getBorderDrawable().draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getRippleDrawable().setState(getDrawableState());
        getBorderDrawable().setState(getDrawableState());
        invalidate();
    }

    @Override // defpackage.jg6
    public final void e(List list, i26 i26Var) {
        ts8 ts8Var = this.F0;
        CharSequence text = ts8Var.getText();
        if (text == null) {
            return;
        }
        if (list == null || list.isEmpty() || i26Var == null) {
            ts8.f(ts8Var);
        } else {
            ts8Var.g((List) i26Var.invoke(text.toString(), list));
        }
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.a.f(yr8Var, z);
    }

    @Override // defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        this.K0.c(charSequence, z);
    }

    public int getAliasWidthWithPaddings() {
        return this.o.h0();
    }

    public boolean getDependOnOutsideView() {
        return this.c.a;
    }

    public xz2 getOnLinkLongClickListener() {
        return this.E0;
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        this.a.k(dr0Var, z);
    }

    @Override // defpackage.zq8
    public final void l() {
        this.b.l();
    }

    public final void n(dr0 dr0Var) {
        this.x0 = dr0Var;
        t97 t97Var = this.H0;
        if (t97Var.a()) {
            ((AppCompatTextView) t97Var.getValue()).setTextColor(getTitleColor());
        }
        t97 t97Var2 = this.G0;
        if (t97Var2.a()) {
            ((AppCompatTextView) t97Var2.getValue()).setTextColor(getAdditionalTextColor());
        }
        t97 t97Var3 = this.I0;
        if (t97Var3.a()) {
            ((AppCompatTextView) t97Var3.getValue()).setTextColor(getAdditionalTextColor());
        }
        this.y0.setColor(getInternalBubbleBackgroundColor());
        getRippleDrawable().setColor(ColorStateList.valueOf(getInternalBubbleBackgroundContentColor()));
        getBorderDrawable().getPaint().setColor(getInternalBubbleBackgroundBorderColor());
        setDateTextColor(dr0Var.b.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = this.z0;
        if (rect.isEmpty()) {
            return;
        }
        float f = dh4.c().getDisplayMetrics().density * 12.0f;
        canvas.drawRoundRect(new RectF(rect), f, f, this.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iK;
        int measuredHeight;
        float f = 10;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        float f2 = 8;
        int iX2 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        int iX3 = a24.X(f2 * dh4.c().getDisplayMetrics().density);
        zxc zxcVar = this.D0;
        if (ek8.L(zxcVar.b)) {
            zxcVar.c(iX, iX3);
            iK = me4.c(4, dh4.c().getDisplayMetrics().density, zxcVar.a() + iX3);
        } else {
            iK = iX;
        }
        txc txcVar = this.o;
        if (ek8.L((t97) txcVar.c) && ek8.L(zxcVar.b)) {
            txcVar.T((getMeasuredWidth() - iX) - txcVar.L(), ((zxcVar.a() / 2) - (txcVar.K() / 2)) + iX3);
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.T(iX, iK);
            iK += uq8Var.K();
        }
        ts8 ts8Var = this.F0;
        n1g.D(ts8Var, iX, iK, 0, 12);
        int iX4 = a24.X(6 * dh4.c().getDisplayMetrics().density) + ts8Var.getMeasuredHeight() + iK + iX2;
        int i5 = iX + iX2;
        t97 t97Var = this.G0;
        if (ek8.L(t97Var)) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) t97Var.getValue();
            n1g.D(appCompatTextView, i5, iX4, 0, 12);
            measuredHeight = appCompatTextView.getMeasuredHeight() + iX4;
        } else {
            measuredHeight = iX4;
        }
        t97 t97Var2 = this.H0;
        if (ek8.L(t97Var2)) {
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) t97Var2.getValue();
            n1g.D(appCompatTextView2, i5, measuredHeight, 0, 12);
            measuredHeight += appCompatTextView2.getMeasuredHeight();
        }
        t97 t97Var3 = this.I0;
        if (ek8.L(t97Var3)) {
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) t97Var3.getValue();
            n1g.D(appCompatTextView3, i5, measuredHeight, 0, 12);
            measuredHeight += appCompatTextView3.getMeasuredHeight();
        }
        t97 t97Var4 = this.J0;
        if (ek8.L(t97Var4)) {
            xp6 xp6Var = (xp6) t97Var4.getValue();
            boolean z2 = this.A0;
            if (z2) {
                iX4 = measuredHeight + iX2;
            }
            n1g.D(xp6Var, z2 ? iX : ((getMeasuredWidth() - iX) - iX2) - xp6Var.getMeasuredWidth(), iX4, 0, 12);
            float f3 = this.A0 ? 0.0f : dh4.c().getDisplayMetrics().density * 4.0f;
            float f4 = this.A0 ? dh4.c().getDisplayMetrics().density * 12.0f : 4.0f * dh4.c().getDisplayMetrics().density;
            ((y66) xp6Var.getHierarchy()).n(pgc.a(f3, f3, f4, f4));
            xp6Var.getMeasuredHeight();
        }
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.T(a24.X(f * dh4.c().getDisplayMetrics().density), me4.p(2, dh4.c().getDisplayMetrics().density, me4.p(f, dh4.c().getDisplayMetrics().density, getMeasuredHeight())) - nzbVar.K());
        }
        int measuredWidth = getMeasuredWidth();
        h04 h04Var = this.K0;
        n1g.D(h04Var, (measuredWidth - h04Var.getMeasuredWidth()) - iX, me4.p(4, dh4.c().getDisplayMetrics().density, getMeasuredHeight() - h04Var.getMeasuredHeight()), 0, 12);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        int i3;
        int iC;
        int size = getDependOnOutsideView() ? View.MeasureSpec.getSize(i) : rf0.l(10, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i));
        float f = 10;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        ts8 ts8Var = this.F0;
        ts8Var.h();
        int i4 = iX * 2;
        int iMax = Math.max(ts8Var.getMeasuredWidth() + i4, size);
        int i5 = iMax - i4;
        float f2 = 8;
        int iX2 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        txc txcVar = this.o;
        boolean zL = ek8.L((t97) txcVar.c);
        zxc zxcVar = this.D0;
        if (zL && ek8.L(zxcVar.b)) {
            txcVar.U(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), i2);
            iMax = Math.max(iMax, txcVar.L());
        }
        if (ek8.L(zxcVar.b)) {
            zxcVar.d(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), i2);
            iMax = Math.max(iMax, zxcVar.b() + i4 + txcVar.h0());
            iK = me4.c(4, dh4.c().getDisplayMetrics().density, zxcVar.a() + a24.X(dh4.c().getDisplayMetrics().density * f2));
        } else {
            iK = iX;
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.U(View.MeasureSpec.makeMeasureSpec(iMax, Integer.MIN_VALUE), i2);
            iMax = Math.max(iMax, (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + uq8Var.L());
            iK += uq8Var.K();
        }
        int iB = rf0.b(6, dh4.c().getDisplayMetrics().density, ts8Var.getMeasuredHeight(), iK);
        int i6 = iX2 * 2;
        int i7 = i5 - i6;
        t97 t97Var = this.J0;
        boolean z = false;
        boolean z2 = true;
        if (ek8.L(t97Var)) {
            xp6 xp6Var = (xp6) t97Var.getValue();
            boolean z3 = xp6Var.getImageAttach().c * 2 >= i5;
            this.A0 = z3;
            if (z3) {
                xp6Var.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(a24.X(128 * dh4.c().getDisplayMetrics().density), 1073741824));
            } else {
                int iX3 = a24.X(32 * dh4.c().getDisplayMetrics().density);
                xp6Var.measure(View.MeasureSpec.makeMeasureSpec(iX3, 1073741824), View.MeasureSpec.makeMeasureSpec(iX3, 1073741824));
                i7 -= iX3 + iX2;
            }
            z = true;
        }
        t97 t97Var2 = this.G0;
        if (ek8.L(t97Var2)) {
            i3 = Integer.MIN_VALUE;
            ((AppCompatTextView) t97Var2.getValue()).measure(View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE), i2);
            z = true;
        } else {
            i3 = Integer.MIN_VALUE;
        }
        t97 t97Var3 = this.H0;
        if (ek8.L(t97Var3)) {
            ((AppCompatTextView) t97Var3.getValue()).measure(View.MeasureSpec.makeMeasureSpec(i7, i3), i2);
            z = true;
        }
        t97 t97Var4 = this.I0;
        if (ek8.L(t97Var4)) {
            ((AppCompatTextView) t97Var4.getValue()).measure(View.MeasureSpec.makeMeasureSpec(i7, i3), i2);
        } else {
            z2 = z;
        }
        if (z2) {
            int iC2 = ek8.C(t97Var4) + ek8.C(t97Var3) + ek8.C(t97Var2) + i6;
            if (this.A0) {
                iC = ek8.C(t97Var) + iC2;
            } else {
                int iC3 = ek8.C(t97Var) + i6;
                if (iC2 < iC3) {
                    iC2 = iC3;
                }
                iC = iC2;
            }
            int i8 = iC + iB;
            this.z0.set(iX, iB, iMax - iX, i8);
            iB = i8;
        }
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i2);
            iB = rf0.b(f, dh4.c().getDisplayMetrics().density, nzbVar.K(), iB);
            iMax = Math.max(iMax, (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + nzbVar.L());
        }
        h04 h04Var = this.K0;
        h04Var.measure(i, i2);
        setMeasuredDimension(iMax, iB + (ek8.L((t97) nzbVar.c) ? a24.X(f * dh4.c().getDisplayMetrics().density) : me4.c(f2, dh4.c().getDisplayMetrics().density, h04Var.getMeasuredHeight() + a24.X(2 * dh4.c().getDisplayMetrics().density))));
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.a.q(z);
    }

    @Override // defpackage.vxc
    public void setAlias(Layout layout) {
        this.o.setAlias(layout);
    }

    @Override // defpackage.vxc
    public void setAliasColor(int i) {
        this.o.setAliasColor(i);
    }

    @Override // defpackage.i0c
    public void setChipObserver(syb sybVar) {
        this.a.setChipObserver(sybVar);
    }

    @Override // defpackage.i04
    public void setDateBackgroundColor(int i) {
    }

    @Override // defpackage.i04
    public void setDateTextColor(int i) {
        this.K0.setTextColor$message_list_release(i);
    }

    @Override // defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        this.K0.setStatus$message_list_release(dcfVar);
    }

    @Override // defpackage.mha
    public void setDependOnOutsideView(boolean z) {
        this.c.a = z;
    }

    @Override // defpackage.zq8
    public void setForwardClickListener(u16 u16Var) {
        this.b.X = u16Var;
    }

    @Override // defpackage.i0c
    public void setIsIncoming(boolean z) {
        this.a.o = z;
    }

    @Override // defpackage.zq8
    public void setLink(tq8 tq8Var) {
        this.b.setLink(tq8Var);
    }

    @Override // defpackage.i0c
    public void setOnClickListener(u16 u16Var) {
        this.a.X = u16Var;
    }

    @Override // defpackage.jf7
    public void setOnLinkLongClickListener(xz2 xz2Var) {
        this.E0 = xz2Var;
    }

    @Override // defpackage.zq8
    public void setReplyClickListener(i26 i26Var) {
        this.b.o = i26Var;
    }

    @Override // defpackage.yxc
    public void setSenderName(Layout layout) {
        this.D0.e(layout);
    }

    @Override // defpackage.yxc
    public void setSenderNameColor(int i) {
        this.D0.f(i);
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.a.Z = z;
    }

    @Override // defpackage.wfe
    public void setTextMessageColors(dr0 dr0Var) {
        this.F0.setTextColors(dr0Var);
    }

    @Override // defpackage.wfe
    public void setTextMessageLayout(qs8 qs8Var) {
        this.F0.setLayout(qs8Var);
    }

    @Override // defpackage.wfe
    public void setTextMessageLinkClickListener(of7 of7Var) {
        this.F0.setLinkListener(of7Var);
    }
}
