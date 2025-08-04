package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class a6f extends ViewGroup implements i04, i0c, zq8, mha, h9f, g9f {
    public static final /* synthetic */ k77[] O0;
    public final t97 A0;
    public final t97 B0;
    public final int C0;
    public final int D0;
    public final int E0;
    public final int F0;
    public final int G0;
    public final int H0;
    public final yj I0;
    public q40 J0;
    public qod K0;
    public qod L0;
    public ValueAnimator M0;
    public int N0;
    public final nzb a;
    public final uq8 b;
    public final nha c;
    public final m3f o;
    public final xp6 w0;
    public final c2f x0;
    public final h04 y0;
    public final t97 z0;

    static {
        hc9 hc9Var = new hc9(a6f.class, "model", "getModel()Lone/me/messages/list/loader/model/VideoMessageAttach;");
        m7c.a.getClass();
        O0 = new k77[]{hc9Var};
    }

    public a6f(Context context) {
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        nha nhaVar = new nha();
        m3f m3fVar = new m3f();
        super(context);
        this.a = nzbVar;
        this.b = uq8Var;
        this.c = nhaVar;
        this.o = m3fVar;
        xp6 xp6Var = new xp6(context);
        xp6Var.setClipToOutline(true);
        xp6Var.setOutlineProvider(new i32(xp6Var, 6));
        this.w0 = xp6Var;
        c2f c2fVar = new c2f(context);
        c2fVar.setBackgroundEnabled(true);
        c2fVar.setDrawableEnabled(false);
        this.x0 = c2fVar;
        h04 h04Var = new h04(context);
        h04Var.setBackgroundEnabled$message_list_release(true);
        this.y0 = h04Var;
        this.z0 = ez3.O(3, new v5f(this, 1));
        this.A0 = ez3.O(3, new v5f(this, 2));
        this.B0 = ez3.O(3, new v5f(this, 3));
        float f = 4;
        this.C0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.D0 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        this.E0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.F0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.G0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.H0 = a24.X(f * dh4.c().getDisplayMetrics().density);
        this.I0 = new yj(27, this);
        nzbVar.b = this;
        uq8Var.b = this;
        m3fVar.b = this;
        m3fVar.o = new bk(22, this);
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(xp6Var, new ViewGroup.LayoutParams(-1, -1));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
        addView(c2fVar, new ViewGroup.LayoutParams(-2, -2));
        setClipChildren(true);
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        setWillNotDraw(false);
        setTransitionGroup(true);
        this.N0 = a24.X(228 * dh4.c().getDisplayMetrics().density);
    }

    public static w5f a(a6f a6fVar) {
        w5f w5fVar = new w5f();
        w5fVar.b(a6fVar.getIconBackgroundColor(), Integer.valueOf(a24.X(52 * dh4.c().getDisplayMetrics().density)));
        d00 d00Var = new d00();
        d00Var.a = gq3.b(a6fVar.getContext(), phc.m0);
        d00Var.invalidateSelf();
        d00Var.b(a6fVar.getIconColor());
        d00Var.e = true;
        d00Var.invalidateSelf();
        int iX = a24.X(44 * dh4.c().getDisplayMetrics().density);
        int iconColor = a6fVar.getIconColor();
        w5fVar.addLayer(d00Var);
        d00Var.setTint(iconColor);
        w5fVar.setLayerSize(1, iX, iX);
        w5fVar.setLayerGravity(1, 17);
        return w5fVar;
    }

    public static w5f b(a6f a6fVar) {
        w5f w5fVar = new w5f();
        w5fVar.b(a6fVar.getIconBackgroundColor(), null);
        Drawable drawableB = gq3.b(a6fVar.getContext(), phc.I1);
        int iX = a24.X(48 * dh4.c().getDisplayMetrics().density);
        int iconColor = a6fVar.getIconColor();
        w5fVar.addLayer(drawableB);
        drawableB.setTint(iconColor);
        w5fVar.setLayerSize(1, iX, iX);
        w5fVar.setLayerGravity(1, 17);
        return w5fVar;
    }

    public static w5f d(a6f a6fVar) {
        w5f w5fVar = new w5f();
        w5fVar.b(a6fVar.getIconBackgroundColor(), Integer.valueOf(a24.X(52 * dh4.c().getDisplayMetrics().density)));
        Drawable drawableB = gq3.b(a6fVar.getContext(), phc.u0);
        int iX = a24.X(24 * dh4.c().getDisplayMetrics().density);
        int iconColor = a6fVar.getIconColor();
        w5fVar.addLayer(drawableB);
        drawableB.setTint(iconColor);
        w5fVar.setLayerSize(1, iX, iX);
        w5fVar.setLayerGravity(1, 17);
        return w5fVar;
    }

    private final int getIconBackgroundColor() {
        km4.y0.r(this).a().o().a.getClass();
        return 1543503872;
    }

    private final int getIconColor() {
        km4.y0.r(this).a().o().c.getClass();
        return -1;
    }

    private final h5f getModel() {
        k77 k77Var = O0[0];
        return (h5f) this.I0.b;
    }

    private final w5f getNeedDownloadDrawable() {
        return (w5f) this.A0.getValue();
    }

    private final w5f getPauseDrawable() {
        return (w5f) this.z0.getValue();
    }

    private final w5f getProgressDownloadDrawable() {
        return (w5f) this.B0.getValue();
    }

    public static final void h(a6f a6fVar) {
        h5f model = a6fVar.getModel();
        if (model == null) {
            return;
        }
        q1f q1fVar = model.c;
        a6fVar.w0.setImageAttach(new tp6(0L, q1fVar.b, q1fVar.c, q1fVar.d, false, q1fVar.e, q1fVar.h, q1fVar.i, false, null, null, 3328));
        long jE = zp4.e(q1fVar.f);
        String[] strArr = dhe.b;
        a6fVar.x0.setContent(d8.a(jE));
        a6fVar.u(model.e);
        a6fVar.requestLayout();
        a6fVar.invalidate();
    }

    public static final void i(a6f a6fVar, t6f t6fVar) {
        h5f model = a6fVar.getModel();
        if (hhd.f(model != null ? Long.valueOf(model.a) : null, t6fVar != null ? Long.valueOf(t6fVar.a) : null)) {
            m3f m3fVar = a6fVar.o;
            View viewR = m3fVar.R();
            if (viewR != null) {
                viewR.setForeground(null);
            }
            int i = t6fVar != null ? t6fVar.Y : 0;
            int i2 = i == 0 ? -1 : x5f.$EnumSwitchMapping$0[hr1.t(i)];
            if (i2 == 1) {
                a6fVar.o.o(t6fVar, t6fVar.c, t6fVar.a, false, false);
                return;
            }
            if (i2 == 2) {
                a6fVar.p(a24.X(228 * dh4.c().getDisplayMetrics().density), ((sn8) a6fVar.getParent()).getMaxAvailableWidth$message_list_release(), new v5f(a6fVar, 0));
                return;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
                m3fVar.t();
                a6fVar.p(a6fVar.N0, a24.X(228 * dh4.c().getDisplayMetrics().density), new opd(28));
                return;
            }
            View viewR2 = m3fVar.R();
            if (viewR2 != null) {
                viewR2.setForeground(a6fVar.getPauseDrawable());
            }
        }
    }

    private final void setModel(h5f h5fVar) {
        this.I0.o1(this, O0[0], h5fVar);
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        this.b.c(dr0Var);
    }

    @Override // defpackage.g9f
    public final float[] e(boolean z) {
        int iMax = Math.max(getMeasuredWidth(), getMeasuredHeight());
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = iMax;
        }
        return fArr;
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.a.f(yr8Var, z);
    }

    @Override // defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        this.y0.c(charSequence, z);
    }

    public boolean getDependOnOutsideView() {
        return this.c.a;
    }

    @Override // defpackage.h9f
    public View getPreviewView() {
        return this.w0;
    }

    @Override // defpackage.h9f
    public final boolean j() {
        return this.o.j();
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        this.a.k(dr0Var, z);
    }

    @Override // defpackage.zq8
    public final void l() {
        this.b.l();
    }

    @Override // defpackage.h9f
    public final boolean m() {
        return ek8.L((t97) this.o.c);
    }

    public final void n(h5f h5fVar) {
        q40 q40Var;
        setModel(h5fVar);
        this.J0 = new q40(this, 13, h5fVar);
        if (isAttachedToWindow() && (q40Var = this.J0) != null) {
            q40Var.onViewAttachedToWindow(this);
        }
        addOnAttachStateChangeListener(this.J0);
    }

    @Override // defpackage.h9f
    public final void o(b9f b9fVar, rz rzVar, long j, boolean z, boolean z2) {
        this.o.o(b9fVar, rzVar, j, z, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            int iK = uq8Var.K();
            int i6 = this.D0;
            uq8Var.T(i6, i6);
            i5 = iK + i6 + this.C0;
        } else {
            i5 = 0;
        }
        n1g.D(this.w0, 0, i5, 0, 12);
        m3f m3fVar = this.o;
        if (ek8.L((t97) m3fVar.c)) {
            m3fVar.T(0, i5);
        }
        nzb nzbVar = this.a;
        int iP = ek8.L((t97) nzbVar.c) ? me4.p(10, dh4.c().getDisplayMetrics().density, me4.p(8, dh4.c().getDisplayMetrics().density, getMeasuredHeight() - nzbVar.K())) : getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        h04 h04Var = this.y0;
        n1g.D(h04Var, (measuredWidth - h04Var.getMeasuredWidth()) - this.F0, (iP - h04Var.getMeasuredHeight()) - this.E0, 0, 12);
        c2f c2fVar = this.x0;
        n1g.D(c2fVar, this.H0, (iP - c2fVar.getMeasuredHeight()) - this.G0, 0, 12);
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.T(nzbVar.Z ? getMeasuredWidth() - nzbVar.L() : 0, me4.c(10, dh4.c().getDisplayMetrics().density, iP));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = getDependOnOutsideView() ? View.MeasureSpec.getSize(i) : rf0.l(10, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i));
        int iK = 0;
        int iMax = getDependOnOutsideView() ? size : 0;
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.U(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i2);
            int iL = uq8Var.L();
            int i3 = this.D0;
            iMax = Math.max(iMax, (i3 * 2) + iL);
            iK = uq8Var.K() + i3 + this.C0;
        }
        h04 h04Var = this.y0;
        h04Var.measure(i, i2);
        c2f c2fVar = this.x0;
        c2fVar.measure(i, i2);
        int iMax2 = Math.max(h04Var.getMeasuredHeight(), c2fVar.getMeasuredHeight()) + iK;
        int i4 = this.N0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        xp6 xp6Var = this.w0;
        xp6Var.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int iMax3 = Math.max(iMax, Math.max(xp6Var.getMeasuredWidth(), c2fVar.getMeasuredWidth() + h04Var.getMeasuredWidth()));
        int measuredHeight = xp6Var.getMeasuredHeight() + iMax2;
        m3f m3fVar = this.o;
        if (ek8.L((t97) m3fVar.c)) {
            m3fVar.U(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        }
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i2);
            iMax3 = Math.max(iMax3, nzbVar.L());
            measuredHeight = rf0.b(8, dh4.c().getDisplayMetrics().density, nzbVar.K() + a24.X(10 * dh4.c().getDisplayMetrics().density), measuredHeight);
        }
        setMeasuredDimension(iMax3, measuredHeight);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        this.o.t();
        p(this.N0, a24.X(228 * dh4.c().getDisplayMetrics().density), new opd(28));
        super.onStartTemporaryDetach();
    }

    public final void p(int i, int i2, s16 s16Var) {
        if (i != getMeasuredWidth()) {
            return;
        }
        ValueAnimator valueAnimator = this.M0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new c00(21, this));
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addListener(new mf(8, s16Var));
        valueAnimatorOfInt.start();
        this.M0 = valueAnimatorOfInt;
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.a.q(z);
    }

    @Override // defpackage.h9f
    public final boolean r() {
        return this.o.r();
    }

    public final void s(float f) {
        xp6 xp6Var = this.w0;
        Drawable overlayDrawable = xp6Var.getOverlayDrawable();
        w5f w5fVar = overlayDrawable instanceof w5f ? (w5f) overlayDrawable : null;
        Drawable drawable = w5fVar != null ? w5fVar.getDrawable(1) : null;
        if (!(drawable instanceof d00)) {
            xp6Var.setOverlayDrawable(getProgressDownloadDrawable());
            drawable = xp6Var.getOverlayDrawable();
        }
        if (drawable != null) {
            drawable.setLevel((int) (f * 100));
        }
    }

    @Override // defpackage.i0c
    public void setChipObserver(syb sybVar) {
        this.a.setChipObserver(sybVar);
    }

    @Override // defpackage.i04
    public void setDateBackgroundColor(int i) {
        this.y0.setBackgroundColor(i);
    }

    @Override // defpackage.i04
    public void setDateTextColor(int i) {
        this.y0.setTextColor$message_list_release(i);
    }

    @Override // defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        this.y0.setStatus$message_list_release(dcfVar);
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

    @Override // defpackage.zq8
    public void setReplyClickListener(i26 i26Var) {
        this.b.o = i26Var;
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.a.Z = z;
    }

    @Override // defpackage.h9f
    public void setVideoClickListener(i26 i26Var) {
        this.o.o = i26Var;
    }

    @Override // defpackage.h9f
    public void setVideoLongClickListener(i26 i26Var) {
        this.o.X = i26Var;
    }

    @Override // defpackage.h9f
    public final void t() {
        this.o.t();
    }

    public final void u(ez ezVar) {
        h5f model = getModel();
        if (!hhd.f(model != null ? Long.valueOf(model.a) : null, ezVar != null ? Long.valueOf(ezVar.a()) : null) || ezVar == null) {
            return;
        }
        if (ezVar instanceof az) {
            s(((az) ezVar).b);
            return;
        }
        if (ezVar instanceof dz) {
            s(((dz) ezVar).b);
            return;
        }
        boolean z = ezVar instanceof bz;
        xp6 xp6Var = this.w0;
        if (z) {
            xp6Var.setOverlayDrawable(getNeedDownloadDrawable());
        } else {
            if (!(ezVar instanceof cz)) {
                throw new NoWhenBranchMatchedException();
            }
            xp6Var.setOverlayDrawable(null);
        }
    }

    public final void v(h5f h5fVar) {
        setModel(h5fVar);
    }
}
