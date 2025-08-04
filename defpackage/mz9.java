package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import one.me.sdk.richvector.VectorPath;

/* loaded from: classes2.dex */
public final class mz9 extends View implements mhe {
    public static final /* synthetic */ int O0 = 0;
    public final t97 A0;
    public final t97 B0;
    public boolean C0;
    public final t97 D0;
    public final t97 E0;
    public final t97 F0;
    public s16 G0;
    public s16 H0;
    public boolean I0;
    public tb0 J0;
    public rc0 K0;
    public final qcc L0;
    public final o5 M0;
    public List N0;
    public final String a;
    public final mn4 b;
    public gz9 c;
    public int o;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public final t97 z0;

    public mz9(Context context) {
        super(context, null);
        this.a = mz9.class.getName();
        mn4 mn4Var = new mn4(new z66(getResources()).a());
        lfc lfcVarE = mn4Var.e();
        if (lfcVarE != null) {
            lfcVarE.setCallback(this);
        }
        ln4 ln4Var = mn4Var.o;
        ln4Var.getClass();
        r75 r75Var = ((y66) ln4Var).e;
        r75Var.A0 = 50;
        if (r75Var.z0 == 1) {
            r75Var.z0 = 0;
        }
        this.b = mn4Var;
        this.c = dz9.a;
        this.o = 1;
        this.z0 = ez3.O(3, new cc3(context, 19));
        this.A0 = ez3.O(3, new cc3(context, 20));
        this.B0 = ez3.O(3, new cc3(context, 21));
        final int i = 0;
        this.D0 = ez3.O(3, new s16(this) { // from class: cz9
            public final /* synthetic */ mz9 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        int iX = a24.X(2 * dh4.c().getDisplayMetrics().density);
                        s59 s59Var = km4.y0;
                        mz9 mz9Var = this.b;
                        gradientDrawable.setStroke(iX, s59Var.r(mz9Var).b().i);
                        s59Var.r(mz9Var);
                        gradientDrawable.setColor(-16745729);
                        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 32.0f);
                        return gradientDrawable;
                    case 1:
                        int i2 = mnb.call_fill_16;
                        s59 s59Var2 = km4.y0;
                        mz9 mz9Var2 = this.b;
                        s59Var2.r(mz9Var2);
                        Drawable drawableB = gq3.b(mz9Var2.getContext(), i2);
                        js.D(drawableB, -1);
                        return drawableB;
                    default:
                        return mz9.a(this.b);
                }
            }
        });
        final int i2 = 1;
        this.E0 = ez3.O(3, new s16(this) { // from class: cz9
            public final /* synthetic */ mz9 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        int iX = a24.X(2 * dh4.c().getDisplayMetrics().density);
                        s59 s59Var = km4.y0;
                        mz9 mz9Var = this.b;
                        gradientDrawable.setStroke(iX, s59Var.r(mz9Var).b().i);
                        s59Var.r(mz9Var);
                        gradientDrawable.setColor(-16745729);
                        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 32.0f);
                        return gradientDrawable;
                    case 1:
                        int i22 = mnb.call_fill_16;
                        s59 s59Var2 = km4.y0;
                        mz9 mz9Var2 = this.b;
                        s59Var2.r(mz9Var2);
                        Drawable drawableB = gq3.b(mz9Var2.getContext(), i22);
                        js.D(drawableB, -1);
                        return drawableB;
                    default:
                        return mz9.a(this.b);
                }
            }
        });
        final int i3 = 2;
        this.F0 = ez3.O(3, new s16(this) { // from class: cz9
            public final /* synthetic */ mz9 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        int iX = a24.X(2 * dh4.c().getDisplayMetrics().density);
                        s59 s59Var = km4.y0;
                        mz9 mz9Var = this.b;
                        gradientDrawable.setStroke(iX, s59Var.r(mz9Var).b().i);
                        s59Var.r(mz9Var);
                        gradientDrawable.setColor(-16745729);
                        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 32.0f);
                        return gradientDrawable;
                    case 1:
                        int i22 = mnb.call_fill_16;
                        s59 s59Var2 = km4.y0;
                        mz9 mz9Var2 = this.b;
                        s59Var2.r(mz9Var2);
                        Drawable drawableB = gq3.b(mz9Var2.getContext(), i22);
                        js.D(drawableB, -1);
                        return drawableB;
                    default:
                        return mz9.a(this.b);
                }
            }
        });
        this.L0 = new qcc();
        this.M0 = new o5(i3, this);
        mn4Var.i(f());
    }

    public static LayerDrawable a(mz9 mz9Var) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{mz9Var.getCallBadgeBackgroundDrawable(), mz9Var.getCallIconDrawable()});
        int iX = a24.X(24 * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(16 * dh4.c().getDisplayMetrics().density);
        int iX3 = a24.X(4 * dh4.c().getDisplayMetrics().density);
        layerDrawable.setLayerSize(0, iX, iX);
        layerDrawable.setLayerSize(1, iX2, iX2);
        layerDrawable.setLayerInset(1, iX3, iX3, iX3, iX3);
        return layerDrawable;
    }

    private final EnhancedVectorDrawable getAddBadgeDrawable() {
        return (EnhancedVectorDrawable) this.z0.getValue();
    }

    private final GradientDrawable getCallBadgeBackgroundDrawable() {
        return (GradientDrawable) this.D0.getValue();
    }

    private final LayerDrawable getCallBadgeDrawable() {
        return (LayerDrawable) this.F0.getValue();
    }

    private final Drawable getCallIconDrawable() {
        return (Drawable) this.E0.getValue();
    }

    private final EnhancedVectorDrawable getCloseBadgeDrawable() {
        return (EnhancedVectorDrawable) this.B0.getValue();
    }

    private final EnhancedVectorDrawable getOnlineBadgeDrawable() {
        return (EnhancedVectorDrawable) this.A0.getValue();
    }

    public static void h(mz9 mz9Var, Drawable drawable, gz9 gz9Var, int i) {
        if ((i & 2) != 0) {
            gz9Var = mz9Var.c;
        }
        gz9 gz9Var2 = gz9Var;
        pda pdaVarR = km4.y0.r(mz9Var);
        p8 p8Var = (i & 8) != 0 ? new p8(2, pdaVarR) : null;
        p8 p8Var2 = (i & 16) != 0 ? new p8(3, pdaVarR) : null;
        mz9Var.setAvatarShape(gz9Var2);
        mz9Var.setCustomPlaceholder(drawable != null ? new rc0(drawable, gz9Var2, pdaVarR, p8Var, p8Var2) : null);
        mz9Var.invalidate();
    }

    public final xwa f() {
        ywa ywaVarA = a06.a.get();
        ywaVarA.g = this.L0;
        ywaVarA.h = this.M0;
        ywaVarA.l = this.b.X;
        ywaVarA.k = true;
        return ywaVarA.a();
    }

    public final void g(ub0 ub0Var, boolean z) {
        mn4 mn4Var = this.b;
        if (ub0Var == null || (ub0Var.a == 0 && ub0Var.b.length() == 0)) {
            if (this.o == 3) {
                ln4 ln4Var = mn4Var.o;
                ln4Var.getClass();
                ((y66) ln4Var).i(null, 1);
                this.J0 = null;
                this.o = 1;
                return;
            }
            return;
        }
        tb0 tb0Var = new tb0(this.c, ub0Var, km4.y0.n(getContext()).g());
        tb0Var.x0.o1(tb0Var, tb0.y0[0], Boolean.valueOf(z));
        this.J0 = tb0Var;
        ln4 ln4Var2 = mn4Var.o;
        ln4Var2.getClass();
        ((y66) ln4Var2).i(tb0Var, 1);
        ln4 ln4Var3 = mn4Var.o;
        ln4Var3.getClass();
        ((y66) ln4Var3).i(tb0Var, 5);
        this.o = 3;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.invalidateDrawable(drawable);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new iz9(this, drawable, 0));
        } else {
            post(new jz9(this, drawable, 0));
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.g();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
        lfc lfcVarE = this.b.e();
        if (lfcVarE != null) {
            lfcVarE.setBounds(0, 0, iMin, iMin);
        }
        if (lfcVarE != null) {
            lfcVarE.draw(canvas);
        }
        if (this.w0) {
            int iX = iMin >= a24.X(((float) 72) * dh4.c().getDisplayMetrics().density) ? a24.X(24 * dh4.c().getDisplayMetrics().density) : iMin >= a24.X(((float) 54) * dh4.c().getDisplayMetrics().density) ? a24.X(20 * dh4.c().getDisplayMetrics().density) : iMin >= a24.X(((float) 40) * dh4.c().getDisplayMetrics().density) ? a24.X(16 * dh4.c().getDisplayMetrics().density) : a24.X(12 * dh4.c().getDisplayMetrics().density);
            getCloseBadgeDrawable().setBounds(iMin - iX, 0, iMin, iX);
            getCloseBadgeDrawable().draw(canvas);
        }
        if (this.x0) {
            int iX2 = iMin - (iMin >= a24.X(((float) 72) * dh4.c().getDisplayMetrics().density) ? a24.X(24 * dh4.c().getDisplayMetrics().density) : iMin >= a24.X(((float) 54) * dh4.c().getDisplayMetrics().density) ? a24.X(20 * dh4.c().getDisplayMetrics().density) : iMin >= a24.X(((float) 40) * dh4.c().getDisplayMetrics().density) ? a24.X(16 * dh4.c().getDisplayMetrics().density) : a24.X(12 * dh4.c().getDisplayMetrics().density));
            float f = 3;
            getOnlineBadgeDrawable().setBounds(me4.c(f, dh4.c().getDisplayMetrics().density, iX2), me4.c(f, dh4.c().getDisplayMetrics().density, iX2), me4.c(f, dh4.c().getDisplayMetrics().density, iMin), me4.c(f, dh4.c().getDisplayMetrics().density, iMin));
            getOnlineBadgeDrawable().draw(canvas);
        }
        if (this.y0) {
            float f2 = 28;
            getAddBadgeDrawable().setBounds(me4.p(f2, dh4.c().getDisplayMetrics().density, iMin), me4.p(f2, dh4.c().getDisplayMetrics().density, iMin), iMin, iMin);
            getAddBadgeDrawable().draw(canvas);
        }
        if (this.C0) {
            float f3 = 24;
            getCallBadgeDrawable().setBounds(me4.p(f3, dh4.c().getDisplayMetrics().density, iMin), me4.p(f3, dh4.c().getDisplayMetrics().density, iMin), iMin, iMin);
            getCallBadgeDrawable().draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.b.g();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.b.h();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        tb0 tb0Var;
        EnhancedVectorDrawable addBadgeDrawable = getAddBadgeDrawable();
        xs7.P(addBadgeDrawable, "background", pdaVar.b().a.f);
        xs7.P(addBadgeDrawable, "plus", pdaVar.getIcon().b);
        EnhancedVectorDrawable onlineBadgeDrawable = getOnlineBadgeDrawable();
        xs7.P(onlineBadgeDrawable, "online", pdaVar.getIcon().e);
        nd0 nd0VarB = pdaVar.b();
        VectorPath vectorPathFindPath = onlineBadgeDrawable.findPath("online");
        if (vectorPathFindPath != null) {
            vectorPathFindPath.setStrokeColor(nd0VarB.i);
            onlineBadgeDrawable.invalidatePath();
        }
        EnhancedVectorDrawable closeBadgeDrawable = getCloseBadgeDrawable();
        xs7.P(closeBadgeDrawable, "cross", -1);
        xs7.P(closeBadgeDrawable, "circle_background", pdaVar.getIcon().i);
        getCallIconDrawable().setTint(-1);
        GradientDrawable callBadgeBackgroundDrawable = getCallBadgeBackgroundDrawable();
        int iX = a24.X(2 * dh4.c().getDisplayMetrics().density);
        s59 s59Var = km4.y0;
        callBadgeBackgroundDrawable.setStroke(iX, s59Var.r(this).b().i);
        s59Var.r(this);
        callBadgeBackgroundDrawable.setColor(-16745729);
        int iT = hr1.t(this.o);
        if (iT == 1) {
            rc0 rc0Var = this.K0;
            if (rc0Var != null) {
                rc0Var.onThemeChanged(pdaVar);
            }
        } else if (iT == 2 && (tb0Var = this.J0) != null) {
            tb0Var.onThemeChanged(pdaVar);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s16 s16Var;
        if (!this.w0 || this.H0 == null) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            boolean zContains = getCloseBadgeDrawable().getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
            this.I0 = zContains;
            if (zContains) {
                return true;
            }
            return super.onTouchEvent(motionEvent);
        }
        if (action == 1 && this.I0 && getCloseBadgeDrawable().getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (s16Var = this.H0) != null) {
            s16Var.invoke();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.scheduleDrawable(drawable, runnable, j);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new kz9(this, drawable, runnable, j, 0));
        } else {
            post(new kz9(this, drawable, runnable, j, 1));
        }
    }

    public final void setAddBadgeVisibility(boolean z) {
        this.y0 = z;
        if (z) {
            this.x0 = false;
        }
        invalidate();
    }

    public final void setAvatarShape(gz9 gz9Var) {
        if (hhd.f(this.c, gz9Var)) {
            return;
        }
        this.c = gz9Var;
        invalidate();
    }

    public final void setAvatarUrl(String str) {
        tr6 tr6VarB;
        List list = this.N0;
        if (list != null && list.size() == 1) {
            List list2 = this.N0;
            if (hhd.f(list2 != null ? (String) o23.V(list2) : null, str)) {
                return;
            }
        }
        if (str == null || str.length() == 0) {
            this.N0 = null;
            tr6VarB = null;
        } else {
            this.N0 = Collections.singletonList(str);
            vb0 vb0Var = bz9.a;
            tr6VarB = bz9.b(str, this.c, 4);
        }
        mn4 mn4Var = this.b;
        if (tr6VarB == null) {
            mn4Var.i(null);
            return;
        }
        fr6 fr6VarU = a06.u();
        fr6VarU.getClass();
        this.L0.a(new er6(fr6VarU, tr6VarB, str));
        if (mn4Var.X == null) {
            mn4Var.i(f());
        }
    }

    public final void setAvatarUrls(List<String> list) {
        if (list == null || list.isEmpty() || !hhd.f(this.N0, list)) {
            mn4 mn4Var = this.b;
            if (list == null || list.isEmpty()) {
                mn4Var.i(null);
                this.N0 = null;
                return;
            }
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            for (String str : list) {
                vb0 vb0Var = bz9.a;
                tr6 tr6VarB = bz9.b(str, this.c, 4);
                fr6 fr6VarU = a06.u();
                fr6VarU.getClass();
                arrayList.add(new er6(fr6VarU, tr6VarB, str));
            }
            nv6 nv6Var = new nv6(arrayList, true);
            this.N0 = list;
            this.L0.a(nv6Var);
            if (mn4Var.X == null) {
                mn4Var.i(f());
            }
        }
    }

    public final void setCallBadgeVisibility(boolean z) {
        this.C0 = z;
        if (z) {
            this.x0 = false;
            this.y0 = false;
        }
        invalidate();
    }

    public final void setCloseBadgeClickListener(s16 s16Var) {
        this.H0 = s16Var;
    }

    public final void setCloseBadgeVisibility(boolean z) {
        this.w0 = z;
        invalidate();
    }

    public final void setCustomOverlay(oc0 oc0Var) {
        mn4 mn4Var = this.b;
        if (oc0Var == null) {
            ln4 ln4Var = mn4Var.o;
            ln4Var.getClass();
            ((y66) ln4Var).k(null);
        } else {
            ln4 ln4Var2 = mn4Var.o;
            ln4Var2.getClass();
            ((y66) ln4Var2).k(oc0Var);
        }
    }

    public final void setCustomPlaceholder(rc0 rc0Var) {
        mn4 mn4Var = this.b;
        if (rc0Var != null) {
            this.K0 = rc0Var;
            ln4 ln4Var = mn4Var.o;
            ln4Var.getClass();
            ((y66) ln4Var).i(rc0Var, 1);
            this.o = 2;
            return;
        }
        if (this.o == 2) {
            ln4 ln4Var2 = mn4Var.o;
            ln4Var2.getClass();
            ((y66) ln4Var2).i(null, 1);
            this.K0 = null;
            this.o = 1;
        }
    }

    public final void setOnImageLoadedListener(s16 s16Var) {
        this.G0 = s16Var;
    }

    public final void setOnlineBadgeVisibility(boolean z) {
        this.x0 = z;
        if (z) {
            this.y0 = false;
        }
        invalidate();
    }

    public final void setOverlay(Drawable drawable) {
        oc0 oc0Var;
        if (drawable != null) {
            gz9 gz9Var = this.c;
            Context context = getContext();
            oc0Var = new oc0(drawable, gz9Var, context, new nc0(context, 0), new nc0(context, 1));
        } else {
            oc0Var = null;
        }
        setCustomOverlay(oc0Var);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.unscheduleDrawable(drawable, runnable);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new lz9(this, drawable, runnable, 0));
        } else {
            post(new lz9(this, drawable, runnable, 1));
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b.e() == drawable || super.verifyDrawable(drawable);
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        if (Looper.getMainLooper().isCurrentThread()) {
            super.unscheduleDrawable(drawable);
            return;
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new iz9(this, drawable, 1));
        } else {
            post(new jz9(this, drawable, 1));
        }
    }
}
