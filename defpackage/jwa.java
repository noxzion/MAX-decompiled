package defpackage;

import android.animation.ValueAnimator;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Size;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.HashSet;
import java.util.Iterator;
import ru.ok.messages.services.PipWorker;
import ru.ok.messages.video.widgets.FloatingVideoView;

/* loaded from: classes2.dex */
public final class jwa implements ComponentCallbacks, nj5, ed9 {
    public final fwa A0;
    public final swa B0;
    public final tt0 C0;
    public final t52 D0;
    public final g15 E0;
    public fd9 F0;
    public FloatingVideoView G0;
    public mj5 H0;
    public jd9 I0;
    public o10 J0;
    public xm8 K0;
    public i22 L0;
    public long N0;
    public final tg X;
    public final to8 Y;
    public final l8f Z;
    public final Context a;
    public final oa7 b;
    public final tf4 c;
    public final j2b o;
    public final mbe x0;
    public final u97 y0;
    public final r10 z0;
    public final HashSet M0 = new HashSet();
    public volatile boolean O0 = false;
    public final zg4 w0 = zg4.b();

    public jwa(Context context, oa7 oa7Var, tf4 tf4Var, j2b j2bVar, tg tgVar, to8 to8Var, l8f l8fVar, mbe mbeVar, mn mnVar, r10 r10Var, swa swaVar, tt0 tt0Var, t52 t52Var, g15 g15Var) {
        this.a = context;
        this.b = oa7Var;
        this.c = tf4Var;
        this.o = j2bVar;
        this.X = tgVar;
        this.Y = to8Var;
        this.Z = l8fVar;
        this.x0 = mbeVar;
        this.y0 = mnVar;
        this.z0 = r10Var;
        this.B0 = swaVar;
        this.A0 = new fwa(context, this);
        this.C0 = tt0Var;
        this.D0 = t52Var;
        this.E0 = g15Var;
        context.registerComponentCallbacks(this);
    }

    @Override // defpackage.ed9
    public final void H() {
        e(true);
    }

    @Override // defpackage.ed9
    public final void M() {
    }

    @Override // defpackage.ee9
    public final void P(int i, int i2, int i3) {
        FloatingVideoView floatingVideoView = this.G0;
        if (floatingVideoView != null) {
            floatingVideoView.c(i, i2);
        }
    }

    @Override // defpackage.ee9
    public final void T() {
        fd9 fd9Var = this.F0;
        if (fd9Var == null) {
            return;
        }
        fd9Var.k1(true);
    }

    @Override // defpackage.ee9
    public final void X() {
        if (this.L0 == null || this.J0 == null) {
            return;
        }
        this.O0 = false;
    }

    @Override // defpackage.ee9
    public final void Y(Throwable th) {
        Context context = this.a;
        a06.H(0, context, che.b(context, th));
    }

    public final int[] a(Context context) {
        int height;
        int width;
        WindowManager windowManagerF = ek8.F(context);
        this.c.getClass();
        Size sizeI = tf4.i(context);
        int rotation = windowManagerF.getDefaultDisplay().getRotation();
        if (rotation == 1 || rotation == 3) {
            height = sizeI.getHeight();
            width = sizeI.getWidth();
        } else {
            height = sizeI.getWidth();
            width = sizeI.getHeight();
        }
        return new int[]{height, width};
    }

    public final void b(int i) {
        if (this.F0 == null || this.L0 == null) {
            return;
        }
        int iT = hr1.t(i);
        if (iT == 0) {
            this.F0.S0();
            this.O0 = true;
        } else if (iT == 1) {
            this.F0.pause();
            this.O0 = false;
        } else {
            if (iT != 2) {
                return;
            }
            e(true);
        }
    }

    public final void c(boolean z) {
        jd9 jd9Var = this.I0;
        if (jd9Var == null) {
            return;
        }
        qe9 qe9Var = (qe9) ((ge9) jd9Var.b);
        if (qe9Var.Z == z) {
            return;
        }
        if (z) {
            ie6.VIRTUAL_KEY.d(qe9Var.Y);
        }
        qe9Var.Z = z;
        qe9Var.c();
    }

    public final void d(Context context, i22 i22Var, xm8 xm8Var, o10 o10Var, Rect rect, boolean z) {
        fd9 fd9Var;
        e(false);
        this.N0 = SystemClock.elapsedRealtime();
        this.J0 = o10Var;
        this.K0 = xm8Var;
        this.L0 = i22Var;
        WindowManager windowManagerF = ek8.F(context);
        FloatingVideoView floatingVideoView = new FloatingVideoView(context);
        this.G0 = floatingVideoView;
        floatingVideoView.setListener(this);
        int[] iArrA = a(context);
        FloatingVideoView floatingVideoView2 = this.G0;
        int i = iArrA[0];
        int i2 = iArrA[1];
        floatingVideoView2.o = i;
        floatingVideoView2.w0 = i2;
        a06.u().f(tr6.b((ete.L(o10Var) ? o10Var.j.d.d : o10Var.d).d), null);
        float f = this.w0.f;
        gf9 gf9Var = new gf9(context, this.X, new float[]{f, f, f, f, f, f, f, f});
        fd9 fd9Var2 = new fd9(gf9Var, (q98) this.y0.get(), this.Z, this.x0, this.b, this.z0, this.Y, this.o, this, this.E0, this.c, false, true);
        this.F0 = fd9Var2;
        fd9Var2.Z1(o10Var, i22Var.b.a, xm8Var.a, 1, true);
        this.G0.setVisibility(4);
        this.G0.addView((View) gf9Var.c);
        this.G0.c(this.F0.R(), this.F0.M0());
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (this.G0 != null && (fd9Var = this.F0) != null) {
            int iR = fd9Var.R();
            int iM0 = this.F0.M0();
            if (iR > 0 && iM0 > 0) {
                iWidth = iR;
                iHeight = iM0;
            }
            this.G0.c(iWidth, iHeight);
        }
        j2b j2bVar = this.o;
        i03 i03Var = j2bVar.a;
        i03Var.getClass();
        x97 x97Var = i03Var.g;
        Point point = new Point(x97Var.getInt("app.video.pip.pos.x", 0), x97Var.getInt("app.video.pip.pos.y", 0));
        if (point.x == 0 && point.y == 0) {
            point.x = this.G0.getLeftMargin();
            point.y = this.G0.getTopMargin();
        }
        FloatingVideoView floatingVideoView3 = this.G0;
        int i3 = point.x;
        int i4 = point.y;
        WindowManager.LayoutParams layoutParams = floatingVideoView3.F0;
        layoutParams.x = i3;
        layoutParams.y = i4;
        floatingVideoView3.b(true);
        FloatingVideoView floatingVideoView4 = this.G0;
        windowManagerF.addView(floatingVideoView4, floatingVideoView4.getWindowManagerLayoutParams());
        Uri uriA = this.z0.a(o10Var);
        if (j2bVar.c.s() && uriA != null && z) {
            this.G0.setVisibility(4);
            mj5 mj5Var = new mj5(context);
            this.H0 = mj5Var;
            mj5Var.b(uriA, rect.left, rect.top, rect.width(), rect.height());
            this.H0.setListener(new iwa(this));
            mj5 mj5Var2 = this.H0;
            windowManagerF.addView(mj5Var2, mj5Var2.getWindowLayoutParams());
            this.H0.a(this.G0.getXPos(), this.G0.getYPos(), this.G0.getWindowWidth(), this.G0.getWindowHeight());
        } else {
            j(false);
        }
        context.getApplicationContext();
        mtf mtfVar = (mtf) ((o2a) vl.b()).getAccessor().c(mtf.class);
        udd.q("PIP_WORKER", "start");
        mtfVar.b("PIP_WORKER", a35.b, (cfa) ((bfa) new bfa(PipWorker.class).setExpedited(vga.a)).build(), true).m();
        fwa fwaVar = this.A0;
        if (!fwaVar.d) {
            d8.z(fwaVar.a, fwaVar, fwaVar.c, null, 4);
            fwaVar.d = true;
        }
        try {
            this.C0.d(this);
        } catch (Exception unused) {
        }
    }

    public final void e(boolean z) {
        mtf mtfVar = (mtf) ((o2a) vl.b()).getAccessor().c(mtf.class);
        udd.q("PIP_WORKER", "stop");
        mtfVar.c("PIP_WORKER");
        f(z);
        mj5 mj5Var = this.H0;
        if (mj5Var != null) {
            mj5Var.setListener(null);
            ValueAnimator valueAnimator = this.H0.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            try {
                ek8.F(this.H0.getContext()).removeView(this.H0);
            } catch (Exception unused) {
            }
            this.H0 = null;
        }
        this.J0 = null;
        this.K0 = null;
        this.L0 = null;
        Iterator it = this.M0.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    public final void f(boolean z) {
        fd9 fd9Var = this.F0;
        if (fd9Var != null) {
            fd9Var.l1(z);
            this.F0 = null;
        }
        FloatingVideoView floatingVideoView = this.G0;
        if (floatingVideoView != null) {
            try {
                ek8.F(floatingVideoView.getContext()).removeView(this.G0);
            } catch (Exception unused) {
            }
            this.G0 = null;
        }
        jd9 jd9Var = this.I0;
        if (jd9Var != null) {
            View view = (View) ((qe9) ((ge9) jd9Var.b)).c;
            if (view != null) {
                try {
                    ek8.F(view.getContext()).removeView(view);
                } catch (Exception unused2) {
                }
            }
            this.I0 = null;
        }
        fwa fwaVar = this.A0;
        if (fwaVar.d) {
            fwaVar.a.unregisterReceiver(fwaVar);
            fwaVar.d = false;
        }
        try {
            this.C0.f(this);
        } catch (Exception unused3) {
        }
    }

    @Override // defpackage.ed9
    public final void g(String str) {
    }

    @Override // defpackage.ed9
    public final void h() {
        if (this.K0 == null || this.J0 == null || this.L0 == null || this.F0 == null) {
            return;
        }
        this.O0 = false;
    }

    @Override // defpackage.ed9
    public final void i() {
        if (this.K0 == null || this.J0 == null || this.L0 == null || this.F0 == null) {
            return;
        }
        this.O0 = true;
    }

    public final void j(boolean z) {
        FloatingVideoView floatingVideoView = this.G0;
        if (floatingVideoView != null) {
            floatingVideoView.setVisibility(0);
        }
        mj5 mj5Var = this.H0;
        if (mj5Var == null) {
            return;
        }
        if (z) {
            this.X.g(mj5Var).F(new pe9(1, this));
            return;
        }
        try {
            ValueAnimator valueAnimator = mj5Var.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ek8.F(this.H0.getContext()).removeView(this.H0);
        } catch (Exception unused) {
        }
        this.H0 = null;
    }

    @Override // defpackage.ed9
    public final void m() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        FloatingVideoView floatingVideoView = this.G0;
        if (floatingVideoView != null) {
            int[] iArrA = a(floatingVideoView.getContext());
            FloatingVideoView floatingVideoView2 = this.G0;
            int i = iArrA[0];
            int i2 = iArrA[1];
            floatingVideoView2.o = i;
            floatingVideoView2.w0 = i2;
            floatingVideoView2.b(true);
            floatingVideoView2.y0.updateViewLayout(floatingVideoView2, floatingVideoView2.F0);
            floatingVideoView2.a();
        }
    }

    @a1e
    public void onEvent(l89 l89Var) {
        xm8 xm8Var = this.K0;
        if (xm8Var == null || this.J0 == null || this.L0 == null || this.F0 == null || !l89Var.X.contains(Long.valueOf(xm8Var.a.b))) {
            return;
        }
        e(false);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // defpackage.ed9
    public final void r() {
        if (this.F0 == null || this.G0 == null || this.J0 == null || this.K0 == null) {
            return;
        }
        oa7 oa7Var = this.b;
        if (oa7Var.get() != null) {
            ((bd) oa7Var.get()).e(SystemClock.elapsedRealtime() - this.N0, "ACTION_PIP_DURATION", null);
        }
        this.F0.X0();
        WindowManager.LayoutParams windowManagerLayoutParams = this.G0.getWindowManagerLayoutParams();
        if (!this.o.c.s()) {
            this.G0.getContext();
            e(true);
            return;
        }
        Uri uriA = this.z0.a(this.J0);
        if (uriA == null) {
            this.G0.getContext();
            e(true);
            return;
        }
        WindowManager windowManagerF = ek8.F(this.G0.getContext());
        Display defaultDisplay = windowManagerF.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        mj5 mj5Var = new mj5(this.G0.getContext());
        this.H0 = mj5Var;
        mj5Var.b(uriA, windowManagerLayoutParams.x, windowManagerLayoutParams.y, ((ViewGroup.LayoutParams) windowManagerLayoutParams).width, ((ViewGroup.LayoutParams) windowManagerLayoutParams).height);
        int[] iArrS = at7.s(point.x, point.y, windowManagerLayoutParams.width, windowManagerLayoutParams.height);
        int i = iArrS[0];
        int i2 = iArrS[1];
        xm8 xm8Var = this.K0;
        o10 o10Var = this.J0;
        f(false);
        this.H0.setListener(new iwa(this, xm8Var, o10Var));
        mj5 mj5Var2 = this.H0;
        windowManagerF.addView(mj5Var2, mj5Var2.getWindowLayoutParams());
        this.H0.a((point.x / 2) - (i / 2), (point.y / 2) - (i2 / 2), i, i2);
    }

    @a1e
    public void onEvent(x92 x92Var) {
        i22 i22Var;
        if (this.K0 == null || this.J0 == null || (i22Var = this.L0) == null || this.F0 == null || x92Var.b != i22Var.a) {
            return;
        }
        e(false);
    }

    @a1e
    public void onEvent(mw2 mw2Var) {
        i22 i22Var;
        if (this.K0 == null || this.J0 == null || (i22Var = this.L0) == null || this.F0 == null || !mw2Var.b.contains(Long.valueOf(i22Var.a))) {
            return;
        }
        m62 m62Var = this.D0.B(this.L0.a).b.c;
        if (m62Var == m62.o || m62Var == m62.X) {
            e(false);
        }
    }
}
