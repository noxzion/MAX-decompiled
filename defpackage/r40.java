package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.work.WorkRequest;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class r40 extends ViewGroup implements yxc, i04, i0c, zq8, vxc {
    public static final int Z0 = a24.X(44 * dh4.c().getDisplayMetrics().density);
    public static final int a1 = a24.X(36 * dh4.c().getDisplayMetrics().density);
    public static final int b1 = a24.X(24 * dh4.c().getDisplayMetrics().density);
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final t97 E0;
    public final h04 F0;
    public final int G0;
    public final t60 H0;
    public final AppCompatTextView I0;
    public boolean J0;
    public dr0 K0;
    public final int L0;
    public final int M0;
    public final int N0;
    public final int O0;
    public final int P0;
    public final int Q0;
    public final int R0;
    public Long S0;
    public Long T0;
    public x40 U0;
    public String V0;
    public g37 W0;
    public g37 X0;
    public q40 Y0;
    public final u16 a;
    public final s16 b;
    public final nzb c;
    public final uq8 o;
    public final txc w0;
    public final zxc x0;
    public final int y0;
    public final AppCompatImageView z0;

    public r40(Context context, h87 h87Var, a09 a09Var) {
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        txc txcVar = new txc();
        super(context);
        this.a = h87Var;
        this.b = a09Var;
        this.c = nzbVar;
        this.o = uq8Var;
        this.w0 = txcVar;
        this.x0 = new zxc(this);
        int i = Z0;
        this.y0 = i;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.z0 = appCompatImageView;
        this.A0 = ez3.O(3, new b5(context, 1));
        this.B0 = ez3.O(3, new m(13));
        this.C0 = ez3.O(3, new c6(12, this));
        this.D0 = ez3.O(3, new b5(context, 2));
        this.E0 = ez3.O(3, new b5(context, 3));
        h04 h04Var = new h04(context);
        h04Var.setBackgroundEnabled$message_list_release(false);
        this.F0 = h04Var;
        int iX = a24.X(24 * dh4.c().getDisplayMetrics().density);
        this.G0 = iX;
        t60 t60Var = new t60(context);
        this.H0 = t60Var;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        nge ngeVar = nte.a;
        jp2.d.b(appCompatTextView, yq4.b);
        this.I0 = appCompatTextView;
        s59 s59Var = km4.y0;
        this.K0 = s59Var.r(this).a().a(this.J0);
        this.L0 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        float f = 4;
        this.M0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        float f2 = 8;
        this.N0 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        this.O0 = a24.X(f2 * dh4.c().getDisplayMetrics().density);
        this.P0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.Q0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.R0 = a24.X(f * dh4.c().getDisplayMetrics().density);
        this.V0 = "";
        nzbVar.b = this;
        uq8Var.b = this;
        txcVar.b = this;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
        addView(appCompatTextView, new ViewGroup.LayoutParams(-2, -2));
        addView(appCompatImageView, new ViewGroup.LayoutParams(i, i));
        addView(t60Var, new ViewGroup.LayoutParams(-1, iX));
        lu7 lu7Var = on8.y;
        pda pdaVarR = s59Var.r(this);
        lu7Var.getClass();
        setBackground(lu7.g(pdaVarR));
        setClipChildren(true);
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        setWillNotDraw(false);
        setTransitionGroup(true);
        t60Var.setListener(new mod(3, this));
    }

    public static LayerDrawable a(r40 r40Var) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{r40Var.getProgressDrawable(), r40Var.getDrawableInsideProgress()});
        int i = a1;
        layerDrawable.setLayerSize(0, i, i);
        int i2 = b1;
        int i3 = (i - i2) / 2;
        layerDrawable.setLayerSize(1, i2, i2);
        layerDrawable.setLayerInset(1, i3, i3, i3, i3);
        return layerDrawable;
    }

    private final Drawable getDrawableInsideProgress() {
        return (Drawable) this.A0.getValue();
    }

    private final InsetDrawable getPauseDrawable() {
        return (InsetDrawable) this.E0.getValue();
    }

    private final InsetDrawable getPlayDrawable() {
        return (InsetDrawable) this.D0.getValue();
    }

    private final ov6 getProgressDrawable() {
        return (ov6) this.B0.getValue();
    }

    private final LayerDrawable getProgressDrawableWithIcon() {
        return (LayerDrawable) this.C0.getValue();
    }

    public final void b() {
        dr0 dr0VarA = km4.y0.r(this).a().a(this.J0);
        this.K0 = dr0VarA;
        AppCompatImageView appCompatImageView = this.z0;
        appCompatImageView.setBackground(swb.H(Integer.valueOf(dr0VarA.a.e), null, null));
        appCompatImageView.setColorFilter(this.K0.c.c);
        Drawable drawableInsideProgress = getDrawableInsideProgress();
        if (drawableInsideProgress != null) {
            drawableInsideProgress.setTint(this.K0.c.c);
        }
        getProgressDrawable().b = new int[]{this.K0.c.c, 0};
        this.H0.setIncomingMessage(this.J0);
        this.I0.setTextColor(this.K0.b.c);
        this.F0.setTextColor$message_list_release(this.K0.c.a);
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        this.o.c(dr0Var);
    }

    public final void d(o20 o20Var) {
        boolean zEquals = o20Var.equals(zl3.a);
        AppCompatImageView appCompatImageView = this.z0;
        if (zEquals) {
            appCompatImageView.setImageDrawable(getProgressDrawableWithIcon());
            return;
        }
        if (o20Var.equals(om3.a)) {
            appCompatImageView.setImageDrawable(getPauseDrawable());
        } else {
            if (!o20Var.equals(m54.b) && !o20Var.equals(qr4.b)) {
                throw new NoWhenBranchMatchedException();
            }
            appCompatImageView.setImageDrawable(getPlayDrawable());
        }
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.c.f(yr8Var, z);
    }

    @Override // defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        k77[] k77VarArr = h04.H0;
        this.F0.c(charSequence, false);
    }

    public int getAliasWidthWithPaddings() {
        return this.w0.h0();
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        this.c.k(dr0Var, z);
    }

    @Override // defpackage.zq8
    public final void l() {
        this.o.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zxc zxcVar = this.x0;
        boolean zL = ek8.L(zxcVar.b);
        int i5 = this.N0;
        int i6 = this.L0;
        int iK = zL ? i5 : i6;
        t97 t97Var = zxcVar.b;
        if (ek8.L(t97Var)) {
            int iA = zxcVar.a() + iK;
            zxcVar.c(i6, iK);
            iK = this.R0 + iA;
        }
        txc txcVar = this.w0;
        if (ek8.L((t97) txcVar.c) && ek8.L(t97Var)) {
            txcVar.T((getMeasuredWidth() - i6) - txcVar.L(), ((zxcVar.a() / 2) - (txcVar.K() / 2)) + i5);
        }
        uq8 uq8Var = this.o;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.T(i6, iK);
            iK += uq8Var.K() + this.Q0;
        }
        AppCompatImageView appCompatImageView = this.z0;
        int measuredWidth = appCompatImageView.getMeasuredWidth() + i6;
        int measuredHeight = appCompatImageView.getMeasuredHeight() + iK;
        View view = (View) appCompatImageView.getParent();
        if (xy6.w(appCompatImageView)) {
            appCompatImageView.layout(view.getMeasuredWidth() - measuredWidth, iK, view.getMeasuredWidth() - i6, measuredHeight);
        } else {
            appCompatImageView.layout(i6, iK, measuredWidth, measuredHeight);
        }
        int measuredWidth2 = appCompatImageView.getMeasuredWidth() + this.O0 + i6;
        int iP = me4.p(6, dh4.c().getDisplayMetrics().density, measuredWidth2);
        t60 t60Var = this.H0;
        int measuredWidth3 = t60Var.getMeasuredWidth() + measuredWidth2;
        int measuredHeight2 = t60Var.getMeasuredHeight() + iK;
        View view2 = (View) t60Var.getParent();
        if (xy6.w(t60Var)) {
            t60Var.layout(view2.getMeasuredWidth() - measuredWidth3, iK, view2.getMeasuredWidth() - iP, measuredHeight2);
        } else {
            t60Var.layout(iP, iK, measuredWidth3, measuredHeight2);
        }
        int measuredHeight3 = t60Var.getMeasuredHeight() + this.P0 + iK;
        AppCompatTextView appCompatTextView = this.I0;
        int measuredWidth4 = appCompatTextView.getMeasuredWidth() + measuredWidth2;
        int measuredHeight4 = appCompatTextView.getMeasuredHeight() + measuredHeight3;
        View view3 = (View) appCompatTextView.getParent();
        if (xy6.w(appCompatTextView)) {
            appCompatTextView.layout(view3.getMeasuredWidth() - measuredWidth4, measuredHeight3, view3.getMeasuredWidth() - measuredWidth2, measuredHeight4);
        } else {
            appCompatTextView.layout(measuredWidth2, measuredHeight3, measuredWidth4, measuredHeight4);
        }
        int bottom = appCompatImageView.getBottom();
        nzb nzbVar = this.c;
        if (ek8.L((t97) nzbVar.c)) {
            float f = 10;
            nzbVar.T(a24.X(f * dh4.c().getDisplayMetrics().density), me4.c(f, dh4.c().getDisplayMetrics().density, bottom));
        }
        int measuredWidth5 = getMeasuredWidth();
        h04 h04Var = this.F0;
        int measuredWidth6 = (measuredWidth5 - h04Var.getMeasuredWidth()) - i6;
        int measuredHeight5 = (getMeasuredHeight() - h04Var.getMeasuredHeight()) - this.M0;
        int measuredWidth7 = h04Var.getMeasuredWidth() + measuredWidth6;
        int measuredHeight6 = h04Var.getMeasuredHeight() + measuredHeight5;
        View view4 = (View) h04Var.getParent();
        if (xy6.w(h04Var)) {
            h04Var.layout(view4.getMeasuredWidth() - measuredWidth7, measuredHeight5, view4.getMeasuredWidth() - measuredWidth6, measuredHeight6);
        } else {
            h04Var.layout(measuredWidth6, measuredHeight5, measuredWidth7, measuredHeight6);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        if (this.T0 != null) {
            int size2 = View.MeasureSpec.getSize(i);
            float f = 192;
            size = (int) ((me4.p(f, dh4.c().getDisplayMetrics().density, size2) * ((gwf.k(r0.longValue(), 1000L, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) - 1000) / 29000)) + a24.X(dh4.c().getDisplayMetrics().density * f));
        } else {
            size = View.MeasureSpec.getSize(i);
        }
        zxc zxcVar = this.x0;
        boolean zL = ek8.L(zxcVar.b);
        int i3 = this.L0;
        int iK = zL ? this.N0 : i3;
        txc txcVar = this.w0;
        if (ek8.L((t97) txcVar.c) && ek8.L(zxcVar.b)) {
            txcVar.U(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i2);
        }
        if (ek8.L(zxcVar.b)) {
            zxcVar.d(View.MeasureSpec.makeMeasureSpec(size - i3, Integer.MIN_VALUE), i2);
            iK += zxcVar.a() + this.R0;
        }
        uq8 uq8Var = this.o;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.U(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i2);
            iK += uq8Var.K() + this.Q0;
        }
        this.F0.measure(i, i2);
        AppCompatTextView appCompatTextView = this.I0;
        appCompatTextView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i2);
        AppCompatImageView appCompatImageView = this.z0;
        int i4 = this.y0;
        appCompatImageView.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f2 = 10;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((a24.X(6 * dh4.c().getDisplayMetrics().density) * 2) + ((size - appCompatImageView.getMeasuredWidth()) - this.O0)) - (a24.X(dh4.c().getDisplayMetrics().density * f2) * 2), 1073741824);
        int i5 = this.G0;
        this.H0.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i5, 1073741824));
        int iMax = Math.max(appCompatImageView.getMeasuredHeight() + i3, appCompatTextView.getMeasuredHeight() + i5 + this.P0 + this.M0) + iK;
        nzb nzbVar = this.c;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i2);
            iMax = rf0.b(f2, dh4.c().getDisplayMetrics().density, nzbVar.K(), iMax);
        }
        setMeasuredDimension(size, iMax);
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.c.q(z);
    }

    @Override // defpackage.vxc
    public void setAlias(Layout layout) {
        this.w0.setAlias(layout);
    }

    @Override // defpackage.vxc
    public void setAliasColor(int i) {
        this.w0.setAliasColor(i);
    }

    public final void setAudio(m40 m40Var) {
        q40 q40Var;
        this.S0 = Long.valueOf(m40Var.b);
        long j = m40Var.j;
        this.T0 = Long.valueOf(j);
        boolean z = m40Var.c;
        this.J0 = z;
        this.V0 = m40Var.d;
        t60 t60Var = this.H0;
        t60Var.setIncomingMessage(z);
        t60Var.b(j, m40Var.h);
        this.I0.setText(m40Var.i);
        a24.Z(this.z0, 300L, new n40(this, m40Var, 1));
        this.Y0 = new q40(this, 0, m40Var);
        if (isAttachedToWindow() && (q40Var = this.Y0) != null) {
            q40Var.onViewAttachedToWindow(this);
        }
        addOnAttachStateChangeListener(this.Y0);
        requestLayout();
    }

    @Override // defpackage.i0c
    public void setChipObserver(syb sybVar) {
        this.c.setChipObserver(sybVar);
    }

    @Override // defpackage.i04
    public void setDateBackgroundColor(int i) {
        this.F0.setBackgroundColor(i);
    }

    @Override // defpackage.i04
    public void setDateTextColor(int i) {
        this.F0.setTextColor$message_list_release(i);
    }

    @Override // defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        this.F0.setStatus$message_list_release(dcfVar);
    }

    @Override // defpackage.zq8
    public void setForwardClickListener(u16 u16Var) {
        this.o.X = u16Var;
    }

    @Override // defpackage.i0c
    public void setIsIncoming(boolean z) {
        this.c.o = z;
    }

    @Override // defpackage.zq8
    public void setLink(tq8 tq8Var) {
        this.o.setLink(tq8Var);
    }

    @Override // defpackage.i0c
    public void setOnClickListener(u16 u16Var) {
        this.c.X = u16Var;
    }

    @Override // defpackage.zq8
    public void setReplyClickListener(i26 i26Var) {
        this.o.o = i26Var;
    }

    @Override // defpackage.yxc
    public void setSenderName(Layout layout) {
        this.x0.e(layout);
    }

    @Override // defpackage.yxc
    public void setSenderNameColor(int i) {
        this.x0.f(i);
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.c.Z = z;
    }
}
