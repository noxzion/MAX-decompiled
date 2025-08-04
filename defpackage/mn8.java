package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.video.widgets.LiveVideoPlaceHolderView;
import ru.ok.messages.video.widgets.VideoPlayerSeekBar;
import ru.ok.messages.views.widgets.VideoInfoTextView;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public class mn8 extends ViewGroup implements GestureDetector.OnGestureListener, ty, q77, ed9, vz {
    public static final Drawable Z0 = js.q(zhc.d0, -1, vl.o);
    public static final int a1 = (int) vl.o.getResources().getDimension(mmb.attach_drawable);
    public static final float b1 = vl.o.getResources().getDimension(mmb.divider_item_collage);
    public jj7 A0;
    public o10 B0;
    public xm8 C0;
    public in8 D0;
    public x3a E0;
    public u2 F0;
    public o10 G0;
    public TextPaint H0;
    public Paint I0;
    public TextPaint J0;
    public Paint K0;
    public boolean L0;
    public boolean M0;
    public boolean N0;
    public View O0;
    public Drawable P0;
    public r10 Q0;
    public hy R0;
    public lhd S0;
    public i22 T0;
    public boolean U0;
    public byc V0;
    public Drawable W0;
    public final ajb X0;
    public c97 Y0;
    public k93 a;
    public zg4 b;
    public int c;
    public final xp0 o;
    public mg5 w0;
    public float[] x0;
    public List y0;
    public int z0;

    public mn8(Context context) {
        super(context);
        this.o = new xp0();
        this.z0 = 0;
        this.N0 = true;
        this.X0 = new ajb();
        z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean G(defpackage.o10 r4, defpackage.o10 r5) {
        /*
            g10 r0 = r5.n
            g10 r1 = r4.n
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L10
            boolean r0 = r1.c()
            if (r0 != 0) goto L10
            r0 = r3
            goto L11
        L10:
            r0 = r2
        L11:
            boolean r1 = r4.f()
            if (r1 == 0) goto L2f
            a10 r1 = r4.b
            java.lang.String r1 = r1.x0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L2f
            g10 r5 = r5.n
            g10 r4 = r4.n
            if (r5 == r4) goto L2f
            boolean r4 = r4.c()
            if (r4 == 0) goto L2f
            r4 = r3
            goto L30
        L2f:
            r4 = r2
        L30:
            if (r0 != 0) goto L34
            if (r4 == 0) goto L35
        L34:
            r2 = r3
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn8.G(o10, o10):boolean");
    }

    private float[] getCornersForVideo() {
        float[] fArrW = w(0);
        if (fArrW != null) {
            for (int i = 0; i < fArrW.length; i++) {
                float f = fArrW[i];
                if (f > 0.0f) {
                    fArrW[i] = f - this.b.a;
                }
            }
        }
        return fArrW;
    }

    public static void l(y66 y66Var, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        float f;
        float f2;
        vl vlVar = vl.o;
        zg4.b();
        float fB = dh4.b((int) 11.0f);
        float f3 = 0.0f;
        if (i2 != 1) {
            float f4 = (i == 0 && z3 && i3 == 1) ? fB : 0.0f;
            f = f4;
            if (i == 0 && z3 && f4 == 0.0f) {
                f4 = fB;
            }
            if (i == 1 && i3 > 1 && !z && z3) {
                f = fB;
            }
            int i4 = i2 - 1;
            if (i == i4 && i3 == 1) {
                f2 = fB;
                f3 = f2;
            } else {
                f2 = 0.0f;
            }
            if (i == i4 && i3 > 1) {
                f2 = fB;
            }
            if (i == i2 - 2 && !z2) {
                f3 = fB;
            }
            fB = f4;
        } else if (z3) {
            f2 = fB;
            f3 = f2;
            f = f3;
        } else {
            f2 = fB;
            f = 0.0f;
            fB = 0.0f;
            f3 = f2;
        }
        pgc pgcVarA = pgc.a(fB, f, f2, f3);
        pgcVarA.h = true;
        y66Var.n(pgcVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setCornersForCollage(List<r13> list) {
        for (int i = 0; i < list.size(); i++) {
            if (this.A0.u(((s13) list.get(i).get(0)).c) != null) {
                O(list, i, ((s13) list.get(i).get(0)).c);
                if (list.get(i).size() > 1 && this.A0.u(((s13) list.get(i).get(1)).c) != null) {
                    O(list, i, ((s13) list.get(i).get(1)).c);
                }
            }
        }
    }

    public final void A(int i) {
        xp0 xp0Var = this.o;
        Rect bounds = (i >= ((ArrayList) xp0Var.b).size() || ((ArrayList) xp0Var.b).size() <= 1) ? null : xp0Var.c(i).e().getBounds();
        if (bounds == null) {
            this.O0 = this;
            return;
        }
        View view = new View(getContext());
        this.O0 = view;
        view.setLeft(bounds.left);
        this.O0.setTop(bounds.top);
        this.O0.setRight(bounds.right);
        this.O0.setBottom(bounds.bottom);
        addView(this.O0);
    }

    public final boolean B() {
        o10 o10VarA = this.C0.a.a(j10.y0);
        if (ete.L(o10VarA) || ete.J(o10VarA)) {
            return true;
        }
        return TextUtils.isEmpty(this.C0.a.w0) && this.C0.c == null && !this.L0 && !this.M0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [fe9, u2] */
    @Override // defpackage.q77
    public final boolean B0(int i, KeyEvent keyEvent) {
        ?? r0 = this.F0;
        if (r0 == 0) {
            return false;
        }
        return r0.B0(i, keyEvent);
    }

    public final boolean C() {
        o10 o10VarX = this.A0.x(j10.c);
        o10 o10VarX2 = this.A0.x(j10.o);
        return ((o10VarX != null && o10VarX.b.w0 > 0) || (o10VarX2 != null && o10VarX2.d.a > 0)) && this.C0.a.r();
    }

    public final boolean D(o10 o10Var) {
        boolean zIsEmpty = TextUtils.isEmpty(o10Var.b.y0);
        a10 a10Var = o10Var.b;
        File fileN = !zIsEmpty ? this.w0.n(a10Var.y0) : null;
        if (fileN == null || !fileN.exists()) {
            fileN = this.w0.k(a10Var.w0);
        }
        return o10Var.n.c() && fileN.exists();
    }

    public final boolean E(int i) {
        return !this.A0.u(i).s && (this.A0.u(i).a == j10.c || this.A0.u(i).a == j10.o);
    }

    public final boolean F(o10 o10Var) {
        if ((this.A0.v() <= 1 && this.N0 && !this.C0.a.r()) || this.D0 == null) {
            return false;
        }
        A(u(o10Var));
        this.D0.getClass();
        return true;
    }

    @Override // defpackage.ed9
    public final void H() {
    }

    public final boolean I() {
        return (!((o2a) this.a).k().p() || this.C0 == null || ((o2a) this.a).e().B(this.C0.a.x0) == null) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [fe9, u2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [fe9, u2] */
    public final void J() {
        if (this.F0 == null) {
            return;
        }
        if (this.A0.v() == 1) {
            this.F0.u1().measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        } else {
            this.F0.u1().measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth() / 2, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredWidth() / 2, 1073741824));
        }
    }

    public final void L(int i) {
        if (this.D0 == null) {
            return;
        }
        A(i);
        o10 o10VarU = this.A0.u(i);
        if (this.A0.v() == 1 && o10VarU.i()) {
            d(o10VarU);
            return;
        }
        in8 in8Var = this.D0;
        this.A0.u(i);
        in8Var.getClass();
    }

    @Override // defpackage.ed9
    public final void M() {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [fe9, u2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [fe9, u2] */
    public final void N() {
        if (this.F0 == null) {
            return;
        }
        udd.q("mn8", "removeVideoView: ");
        this.F0.l1(false);
        removeView(this.F0.u1());
        this.F0 = null;
        R();
        this.B0 = null;
        this.G0 = null;
        requestLayout();
    }

    public final void O(List list, int i, int i2) {
        ln4 ln4Var = t(this.C0, i2, this.A0.u(i2)).o;
        ln4Var.getClass();
        l((y66) ln4Var, i2, this.A0.v(), ((r13) list.get(i)).size(), ((r13) list.get(0)).size() == 1, ((r13) list.get(list.size() - 1)).size() == 1, B());
    }

    public final void Q(o10 o10Var, vy vyVar, boolean z) {
        gn4 gn4Var = vyVar.X;
        boolean zT = ete.T(o10Var, this.C0);
        this.U0 = zT;
        boolean z2 = true;
        ywa ywaVarC = vyVar.Z.c(gn4Var, z, true, zT);
        Context context = getContext();
        jj7 jj7Var = this.A0;
        if (jj7Var == null || (jj7Var.v() <= 1 && swb.D(vl.o) != vf4.c)) {
            z2 = false;
        }
        z3d.d(context, o10Var, ywaVarC, z2, false);
        if (o10Var.a == j10.c || ete.J(o10Var)) {
            ywaVarC.h = new kn8(this, this.C0, o10Var);
        } else {
            this.U0 = false;
        }
        if (this.C0.a.r()) {
            po0 po0VarA = vl.b().a(9, 10);
            tr6 tr6Var = (tr6) ywaVarC.e;
            if (tr6Var != null) {
                ur6 ur6VarB = ur6.b(tr6Var);
                ur6VarB.l = po0VarA;
                ywaVarC.e = ur6VarB.a();
            }
            ywaVarC.j = false;
        }
        vyVar.i(ywaVarC.a());
    }

    public final void R() {
        int iU;
        o10 o10Var = this.B0;
        if (o10Var == null || (iU = u(o10Var)) < 0) {
            return;
        }
        uy uyVar = ((vy) this.o.c(iU)).Z;
        uyVar.o = true;
        VideoInfoTextView videoInfoTextView = uyVar.m;
        if (videoInfoTextView != null) {
            videoInfoTextView.setVisibility(0);
        }
        VideoPlayerSeekBar videoPlayerSeekBar = uyVar.n;
        if (videoPlayerSeekBar != null) {
            videoPlayerSeekBar.setVisibility(0);
        }
        if (uyVar.s == null || !ete.a0(((o2a) vl.b()).n(), uyVar.i)) {
            return;
        }
        uyVar.s.setVisibility(0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [fe9, u2] */
    public final void S() {
        if (this.F0 == null) {
            return;
        }
        udd.q("mn8", "switchVideoToFullScreen");
        this.F0.X0();
        at7.Q(new hn8(this, 1), ((o2a) this.a).c().a.b());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [fe9, u2] */
    @Override // defpackage.ee9
    public final void T() {
        if (this.F0 == null) {
            return;
        }
        if (!I()) {
            ?? r0 = this.F0;
            if ((r0 instanceof fd9) && !((fd9) r0).D0.a) {
                r0.k1(true);
                return;
            }
        }
        S();
    }

    public final void U(xm8 xm8Var, o10 o10Var, g10 g10Var, boolean z) {
        if (u(o10Var) >= 0) {
            xm8 xm8VarU = ((o2a) this.a).l().u(xm8Var.a, o10Var.q, g10Var);
            if (z) {
                n(xm8VarU);
            }
        }
    }

    @Override // defpackage.ee9
    public final void W() {
        int iU = this.A0.v() == 1 ? 0 : u(this.B0);
        in8 in8Var = this.D0;
        this.A0.u(iU);
        in8Var.getClass();
    }

    @Override // defpackage.ee9
    public final void X() {
        post(new hn8(this, 1));
    }

    @Override // defpackage.ee9
    public final void Y(Throwable th) {
        N();
        a06.H(0, getContext(), che.b(getContext(), th));
    }

    @Override // defpackage.ty
    public final void a(o10 o10Var) {
        U(this.C0, o10Var, g10.b, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    @Override // defpackage.ty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(defpackage.o10 r8) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn8.b(o10):void");
    }

    @Override // defpackage.ty
    public final void c(o10 o10Var) {
        if (!o10Var.n.e()) {
            U(this.C0, o10Var, g10.a, true);
            return;
        }
        int iU = u(o10Var);
        if (iU >= 0) {
            xp0 xp0Var = this.o;
            if (((ArrayList) xp0Var.b).size() > iU) {
                Q(o10Var, (vy) xp0Var.c(iU), true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Type inference failed for: r0v51, types: [fe9, u2] */
    @Override // defpackage.ty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(defpackage.o10 r18) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn8.d(o10):void");
    }

    @Override // defpackage.ty
    public final void e(o10 o10Var, xm8 xm8Var) {
        ((o2a) this.a).p().getClass();
        nqc nqcVar = (nqc) oae.b();
        to8 to8VarN = nqcVar.n();
        String str = o10Var.q;
        zs8 zs8Var = (zs8) nqcVar.getAccessor().c(zs8.class);
        to8VarN.getClass();
        tic.a(new oo8(to8VarN, xm8Var, str, zs8Var), to8VarN.h, null, new be8(13), null);
    }

    @Override // defpackage.ed9
    public final void g(String str) {
        N();
        swb.I(getContext(), str);
    }

    public List<View> getClickableChildren() {
        return myc.U(myc.L(pfa.o(this), new xz6(16)));
    }

    @Override // defpackage.ty
    public final void j() {
        invalidate();
    }

    @Override // defpackage.ty
    public final boolean k(o10 o10Var) {
        int iU = u(o10Var);
        if (iU < 0) {
            return false;
        }
        xp0 xp0Var = this.o;
        return ((ArrayList) xp0Var.b).size() > iU && xp0Var.c(iU).X != null && ((k0) xp0Var.c(iU).X).c() != null && ((k0) xp0Var.c(iU).X).c().isRunning();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [fe9, u2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [fe9, u2] */
    /* JADX WARN: Type inference failed for: r1v6, types: [fe9, u2] */
    /* JADX WARN: Type inference failed for: r1v7, types: [fe9, u2] */
    /* JADX WARN: Type inference failed for: r1v8, types: [fe9, u2] */
    @Override // defpackage.ed9
    public final void m() {
        Context context = getContext();
        String[] strArr = urd.c;
        if (!(context == null ? false : Settings.canDrawOverlays(context))) {
            udd.s("mn8", "Pip request listener is null", null);
            return;
        }
        ?? r0 = this.F0;
        if (r0 == 0 || this.B0 == null) {
            return;
        }
        View viewU1 = r0.u1();
        Rect rect = mcf.a;
        mcf.d(rect, viewU1);
        this.F0.F1();
        this.T0 = ((o2a) this.a).e().B(this.C0.a.x0);
        m00 m00VarJ = this.B0.j();
        urd.K(m00VarJ, this.F0.k(), this.F0.c(), this.F0.c0());
        this.B0 = m00VarJ.a();
        ((o2a) this.a).k().y0.d(getContext(), this.T0, this.C0, this.B0, rect, true);
        R();
        N();
    }

    public void n(xm8 xm8Var) {
        float[] fArr;
        n10 n10Var;
        int i;
        int i2;
        a10 a10Var;
        i22 i22Var;
        sv9 sv9VarT = this.X0.t(1000L, TimeUnit.MILLISECONDS);
        hy5 hy5Var = new hy5(26, this);
        lu7 lu7Var = z3d.k;
        z26 z26Var = z3d.i;
        c97 c97Var = new c97(hy5Var, lu7Var, z26Var);
        sv9VarT.a(c97Var);
        this.Y0 = c97Var;
        View view = this.O0;
        if (view != null && !view.equals(this)) {
            removeView(this.O0);
            this.O0 = null;
        }
        xm8 xm8Var2 = this.C0;
        jj7 jj7Var = xm8Var.a.D0;
        this.A0 = jj7Var;
        this.C0 = xm8Var;
        int iV = jj7Var.v();
        j10 j10Var = j10.o;
        if (iV == 1) {
            fArr = a06.c;
        } else {
            float[] fArr2 = new float[iV];
            for (int i3 = 0; i3 < iV; i3++) {
                o10 o10VarU = jj7Var.u(i3);
                if (o10VarU != null) {
                    j10 j10Var2 = j10.c;
                    j10 j10Var3 = o10VarU.a;
                    float f = 1.0f;
                    if (j10Var3 != j10Var2 ? !(j10Var3 != j10Var || (i = (n10Var = o10VarU.d).f) == 0 || (i2 = n10Var.e) == 0) : !((i = (a10Var = o10VarU.b).o) == 0 || (i2 = a10Var.c) == 0)) {
                        f = i2 / i;
                    }
                    fArr2[i3] = f;
                } else {
                    fArr2[i3] = 0.0f;
                }
            }
            fArr = fArr2;
        }
        this.x0 = fArr;
        xm8 xm8Var3 = this.C0;
        boolean z = xm8Var2 == null || xm8Var2.a.b != xm8Var3.a.b || ete.d(xm8Var2, xm8Var3);
        if (this.A0.v() == 1) {
            o10 o10VarU2 = this.A0.u(0);
            if (o10VarU2.a == j10Var || ete.L(o10VarU2)) {
                b00 b00Var = this.Q0.b;
                b00Var.getClass();
                if (!b00Var.d.containsKey(o10VarU2.q)) {
                    fx7 fx7Var = new fx7(new zz(b00Var, o10VarU2, 2));
                    mbe mbeVar = b00Var.a;
                    mbeVar.getClass();
                    nbe nbeVar = (nbe) mbeVar;
                    vx7 vx7VarF = fx7Var.h(nbeVar.a()).f(nbeVar.b());
                    pv0 pv0Var = new pv0(24);
                    bx7 bx7Var = new bx7(new zz(b00Var, o10VarU2, 1), new a00(b00Var), z26Var);
                    Objects.requireNonNull(bx7Var, "observer is null");
                    try {
                        vx7VarF.a(new i73(bx7Var, 1, pv0Var));
                        b00Var.f.a(bx7Var);
                    } catch (NullPointerException e) {
                        throw e;
                    } catch (Throwable th) {
                        ek8.a0(th);
                        NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                        nullPointerException.initCause(th);
                        throw nullPointerException;
                    }
                }
                i22 i22VarB = ((o2a) this.a).e().B(this.C0.a.x0);
                this.T0 = i22VarB;
                if (i22VarB != null) {
                    q7f q7fVar = (q7f) ((o2a) this.a).getAccessor().c(q7f.class);
                    long j = this.T0.b.a;
                    long j2 = this.C0.a.c;
                    q7fVar.getClass();
                }
                this.R0.a(this.C0.a);
            }
        }
        for (int i4 = 0; i4 < this.A0.v(); i4++) {
            o10 o10VarU3 = this.A0.u(i4);
            vy vyVarT = t(xm8Var, i4, o10VarU3);
            int iV2 = this.A0.v();
            jlc jlcVar = jlc.g;
            if (iV2 == 1) {
                if (ete.L(o10VarU3)) {
                    ln4 ln4Var = vyVarT.o;
                    ln4Var.getClass();
                    ((y66) ln4Var).h(jlc.j);
                } else {
                    ln4 ln4Var2 = vyVarT.o;
                    ln4Var2.getClass();
                    ((y66) ln4Var2).h(jlcVar);
                }
                ln4 ln4Var3 = vyVarT.o;
                ln4Var3.getClass();
                l((y66) ln4Var3, i4, this.A0.v(), 1, false, false, B());
            } else {
                ln4 ln4Var4 = vyVarT.o;
                ln4Var4.getClass();
                ((y66) ln4Var4).h(jlcVar);
            }
            i22 i22VarB2 = ((o2a) this.a).e().B(this.C0.a.x0);
            boolean z2 = (i22VarB2 == null || xm8Var2 == null || ete.T(o10VarU3, this.C0) == ete.T(xm8Var2.a.D0.u(i4), this.C0)) ? false : true;
            boolean z3 = (i22VarB2 == null || (i22Var = this.T0) == null || !i22Var.J() || this.T0.k().a.c.k == i22VarB2.k().a.c.k) ? false : true;
            this.T0 = i22VarB2;
            if (z3 || z2 || z || xm8Var2 == null || G(o10VarU3, xm8Var2.a.D0.u(i4))) {
                Q(o10VarU3, vyVarT, false);
            }
        }
        List list = this.y0;
        if (list == null) {
            this.y0 = new ArrayList();
        } else {
            list.clear();
        }
        if (z) {
            N();
            ((o2a) this.a).p().getClass();
            if (((hb2) ((nqc) oae.b()).getAccessor().c(hb2.class)).b(true)) {
                for (int i5 = 0; i5 < this.A0.v(); i5++) {
                    o10 o10VarU4 = this.A0.u(i5);
                    boolean zF = o10VarU4.f();
                    a10 a10Var2 = o10VarU4.b;
                    boolean z4 = zF && !TextUtils.isEmpty(a10Var2.y0) && this.w0.n(a10Var2.y0).exists();
                    if (o10VarU4.f() && !TextUtils.isEmpty(a10Var2.x0) && !z4) {
                        g10 g10Var = o10VarU4.n;
                        if (g10Var.e() || g10Var.b() || !D(o10VarU4)) {
                            o(o10VarU4);
                        }
                    }
                }
            }
        }
        requestLayout();
    }

    public final void o(o10 o10Var) {
        U(this.C0, o10Var, g10.X, true);
        tde tdeVar = new tde();
        tdeVar.a = this.C0.a.b;
        tdeVar.b = o10Var.q;
        a10 a10Var = o10Var.b;
        tdeVar.e = a10Var.w0;
        tdeVar.g = a10Var.x0;
        tdeVar.h = true;
        ((jc5) ((o2a) this.a).getAccessor().c(jc5.class)).a(new ude(tdeVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o.r();
        this.Q0.g.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xp0 xp0Var = this.o;
        xp0Var.t();
        for (int i = 0; i < ((ArrayList) xp0Var.b).size(); i++) {
            tic.b(((vy) xp0Var.c(i)).Z.t);
        }
        N();
        this.Q0.g.remove(this);
        c97 c97Var = this.Y0;
        if (c97Var != null) {
            bj4.a(c97Var);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String string;
        byc bycVar;
        int iV = this.A0.v();
        xp0 xp0Var = this.o;
        if (iV != 1) {
            Iterator it = this.y0.iterator();
            while (it.hasNext()) {
                Iterator<E> it2 = ((r13) it.next()).iterator();
                while (it2.hasNext()) {
                    s13 s13Var = (s13) it2.next();
                    if (this.A0.u(s13Var.c) != null) {
                        int i = s13Var.c;
                        boolean zE = E(i);
                        Rect rect = s13Var.d;
                        if (zE) {
                            lfc lfcVarE = xp0Var.c(i).e();
                            if (lfcVarE != null) {
                                lfcVarE.setBounds(rect.left, rect.top, rect.right, rect.bottom);
                                lfcVarE.draw(canvas);
                                boolean zT = ete.T(this.A0.u(i), this.C0);
                                if (zT) {
                                    int i2 = rect.left;
                                    int intrinsicWidth = this.W0.getIntrinsicWidth();
                                    int i3 = s13Var.a;
                                    int i4 = ((i3 - intrinsicWidth) / 2) + i2;
                                    int i5 = rect.top;
                                    int intrinsicHeight = this.W0.getIntrinsicHeight();
                                    int i6 = s13Var.b;
                                    this.W0.setBounds(i4, ((i6 - intrinsicHeight) / 2) + i5, rect.right - ((i3 - this.W0.getIntrinsicWidth()) / 2), rect.bottom - ((i6 - this.W0.getIntrinsicHeight()) / 2));
                                    this.W0.draw(canvas);
                                }
                                if (!C()) {
                                    ((vy) xp0Var.c(i)).Z.b(canvas, lfcVarE.getBounds(), zT);
                                }
                            }
                        } else {
                            p(canvas, y(i), rect.left, rect.top, rect.right, rect.bottom, s13Var.c);
                        }
                    }
                }
            }
        } else if (E(0) || ((!this.A0.u(0).s && ete.L(this.A0.u(0))) || (!this.A0.u(0).s && ete.J(this.A0.u(0))))) {
            lfc lfcVarE2 = xp0Var.c(0).e();
            if (lfcVarE2 != null) {
                lfcVarE2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                lfcVarE2.draw(canvas);
                if (this.U0 && (bycVar = this.V0) != null) {
                    bycVar.draw(canvas);
                }
                if (!C()) {
                    ((vy) xp0Var.c(0)).Z.b(canvas, lfcVarE2.getBounds(), this.U0);
                }
            }
        } else {
            p(canvas, y(0), 0, 0, getMeasuredWidth(), getMeasuredHeight(), 0);
        }
        if (C()) {
            if (this.K0 == null) {
                Paint paint = new Paint();
                this.K0 = paint;
                Context context = getContext();
                r7e r7eVar = wce.a0;
                paint.setColor(fja.E(context).r);
                this.K0.setStyle(Paint.Style.FILL);
                this.K0.setAntiAlias(true);
            }
            int measuredWidth = getMeasuredWidth() / 2;
            int measuredHeight = getMeasuredHeight() / 2;
            float f = measuredWidth;
            canvas.drawCircle(f, measuredHeight, a1 / 2.0f, this.K0);
            if (this.C0.a.R0 != 0) {
                if (this.P0 == null) {
                    Drawable drawableB = gq3.b(getContext(), zhc.u0);
                    this.P0 = drawableB;
                    Context context2 = getContext();
                    r7e r7eVar2 = wce.a0;
                    drawableB.setColorFilter(fja.E(context2).t, PorterDuff.Mode.SRC_IN);
                }
                Drawable drawable = this.P0;
                if (drawable != null) {
                    int intrinsicWidth2 = drawable.getIntrinsicWidth() / 2;
                    int intrinsicHeight2 = this.P0.getIntrinsicHeight() / 2;
                    this.P0.setBounds(measuredWidth - intrinsicWidth2, measuredHeight - intrinsicHeight2, measuredWidth + intrinsicWidth2, measuredHeight + intrinsicHeight2);
                    this.P0.draw(canvas);
                    return;
                }
                return;
            }
            if (this.J0 == null) {
                TextPaint textPaint = new TextPaint();
                this.J0 = textPaint;
                textPaint.setTextSize(getContext().getResources().getDimension(yhc.a));
                TextPaint textPaint2 = this.J0;
                Context context3 = getContext();
                r7e r7eVar3 = wce.a0;
                textPaint2.setColor(fja.E(context3).t);
                this.J0.setTypeface(Typeface.DEFAULT);
                this.J0.setTextAlign(Paint.Align.CENTER);
                this.J0.setAntiAlias(true);
            }
            Context context4 = getContext();
            int minutes = this.C0.a.Q0;
            int i7 = che.a;
            if (minutes < 60) {
                string = context4.getString(cic.V2);
            } else {
                string = context4.getString(cic.U2);
                minutes = (int) TimeUnit.SECONDS.toMinutes(minutes);
            }
            canvas.drawText(context4.getString(cic.W2, Integer.valueOf(minutes), string), f, (int) (r3 - ((this.J0.ascent() + this.J0.descent()) / 2.0f)), this.J0);
        }
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.o.r();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [fe9, u2] */
    /* JADX WARN: Type inference failed for: r1v8, types: [fe9, u2] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.F0 == null || this.G0 == null) {
            return;
        }
        if (this.A0.v() == 1) {
            this.F0.u1().layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        int measuredWidth = getMeasuredWidth() / 2;
        int iU = u(this.G0);
        int i5 = (iU % 2) * measuredWidth;
        int i6 = (iU / 2) * measuredWidth;
        this.F0.u1().layout(i5, i6, i5 + measuredWidth, measuredWidth + i6);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        ie6.VIRTUAL_KEY.d(this);
        if (this.D0 != null) {
            int iV = this.A0.v() == 1 ? 0 : v(motionEvent);
            if (iV < this.A0.v()) {
                in8 in8Var = this.D0;
                this.A0.u(iV);
                in8Var.getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x013e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ca  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r25, int r26) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn8.onMeasure(int, int):void");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        if (this.A0.v() != 0) {
            int iV = this.A0.v() == 1 ? 0 : v(motionEvent);
            if (iV < this.A0.v()) {
                xp0 xp0Var = this.o;
                if (iV < ((ArrayList) xp0Var.b).size()) {
                    lfc lfcVarE = xp0Var.c(iV).e();
                    if (!((vy) xp0Var.c(iV)).Z.e(lfcVarE.getBounds().centerX(), lfcVarE.getBounds().centerY(), motionEvent)) {
                        this.X0.c(Integer.valueOf(iV));
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        byc bycVar = this.V0;
        if (bycVar != null) {
            bycVar.setBounds(0, 0, i, i2);
        }
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.o.t();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.E0.b).onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0 || this.F0 == null) {
            return;
        }
        N();
    }

    public final void p(Canvas canvas, String str, int i, int i2, int i3, int i4, int i5) {
        int i6;
        if (this.H0 == null) {
            TextPaint textPaint = new TextPaint(1);
            this.H0 = textPaint;
            textPaint.setTextSize(getContext().getResources().getDimension(yhc.c));
            this.H0.setColor(getContext().getResources().getColor(xhc.f));
            this.H0.setTypeface(Typeface.DEFAULT);
        }
        if (this.I0 == null) {
            Paint paint = new Paint(1);
            this.I0 = paint;
            paint.setColor(getContext().getResources().getColor(xhc.d));
            this.I0.setStyle(Paint.Style.FILL);
        }
        float[] fArrW = w(i5);
        if (fArrW == null) {
            canvas.drawRect(i, i2, i3, i4, this.I0);
        } else {
            Path path = new Path();
            path.addRoundRect(i, i2, i3, i4, fArrW, Path.Direction.CW);
            canvas.drawPath(path, this.I0);
        }
        int i7 = i3 - i;
        int i8 = i7 - (this.c * 2);
        if (i8 < 0) {
            ((r4a) ((o2a) this.a).g()).c(new HandledException("when draw unknown attach, width < 0. text: %s, left: %d, top: %d, right: %d, bottom: %d", str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)), false);
            i8 = i - i3;
        }
        if (i8 < 0) {
            ((r4a) ((o2a) this.a).g()).c(new HandledException("when draw unknown attach, width < 0, return 0. text: %s, left: %d, top: %d, right: %d, bottom: %d", str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)), false);
            i6 = 0;
        } else {
            i6 = i8;
        }
        StaticLayout staticLayout = new StaticLayout(str, this.H0, i6, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        int i9 = this.b.x;
        Drawable drawable = Z0;
        drawable.setBounds(0, 0, i9, i9);
        int height = staticLayout.getHeight();
        zg4 zg4Var = this.b;
        int i10 = (zg4Var.d * 2) + height + zg4Var.x;
        canvas.save();
        int i11 = (i7 / 2) + i;
        int i12 = ((i4 - i2) / 2) + i2;
        int i13 = i10 / 2;
        canvas.translate(i11 - (this.b.x / 2), i12 - i13);
        drawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(i11 - (staticLayout.getWidth() / 2), (i12 + i13) - staticLayout.getHeight());
        staticLayout.draw(canvas);
        canvas.restore();
    }

    @Override // defpackage.ed9
    public final void r() {
        S();
    }

    public final Animatable s(int i) {
        xp0 xp0Var = this.o;
        if (((ArrayList) xp0Var.b).size() <= i || xp0Var.c(i).X == null) {
            return null;
        }
        return ((k0) xp0Var.c(i).X).c();
    }

    public void setAttachClickListener(in8 in8Var) {
        this.D0 = in8Var;
    }

    public void setAttachVideoListener(jn8 jn8Var) {
    }

    public void setEmbeddedPlayer(boolean z) {
        this.N0 = z;
    }

    public void setForwarded(boolean z) {
        this.M0 = z;
    }

    public void setPipRequestListener(ln8 ln8Var) {
    }

    public void setSenderVisible(boolean z) {
        this.L0 = z;
    }

    public final vy t(xm8 xm8Var, int i, o10 o10Var) {
        vy vyVar = (vy) x(i);
        uy uyVar = vyVar.Z;
        float[] cornersForVideo = getCornersForVideo();
        uyVar.u = cornersForVideo;
        LiveVideoPlaceHolderView liveVideoPlaceHolderView = uyVar.s;
        if (liveVideoPlaceHolderView != null) {
            liveVideoPlaceHolderView.setCorners(cornersForVideo);
        }
        vyVar.Z.f(o10Var, xm8Var, this.T0);
        uy uyVar2 = vyVar.Z;
        ln4 ln4Var = vyVar.o;
        ln4Var.getClass();
        uyVar2.a((y66) ln4Var, jlc.g);
        if (C()) {
            ln4 ln4Var2 = vyVar.o;
            ln4Var2.getClass();
            ((y66) ln4Var2).m(-0.1f, true);
        }
        return vyVar;
    }

    public int u(o10 o10Var) {
        for (int i = 0; i < this.A0.v(); i++) {
            if (this.A0.u(i).q.equals(o10Var.q)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int v(MotionEvent motionEvent) {
        if (this.y0.size() == 0) {
            return 0;
        }
        int y = (int) (motionEvent.getY() / (getMeasuredHeight() / this.y0.size()));
        if (y >= this.y0.size()) {
            udd.p("mn8", "getAttachPosition: wrong calculated row: %d", Integer.valueOf(y));
            y = this.y0.size() - 1;
        }
        if (((r13) this.y0.get(y)).size() == 0) {
            return 0;
        }
        int x = (int) (motionEvent.getX() / (getMeasuredWidth() / ((r13) this.y0.get(y)).size()));
        if (x >= ((r13) this.y0.get(y)).size()) {
            udd.p("mn8", "getAttachPosition: wrong calculated column: %d", Integer.valueOf(x));
            x = ((r13) this.y0.get(y)).size() - 1;
        }
        return ((s13) ((r13) this.y0.get(y)).get(x)).c;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable instanceof u10) {
            return true;
        }
        int i = 0;
        while (true) {
            xp0 xp0Var = this.o;
            if (i >= ((ArrayList) xp0Var.b).size()) {
                return super.verifyDrawable(drawable);
            }
            if (xp0Var.c(i).e() == drawable) {
                return true;
            }
            i++;
        }
    }

    public final float[] w(int i) {
        if (i < 0 || ((ArrayList) this.o.b).size() <= 0) {
            return null;
        }
        ln4 ln4Var = x(i).o;
        ln4Var.getClass();
        pgc pgcVar = ((y66) ln4Var).c;
        if (pgcVar != null) {
            return pgcVar.c;
        }
        return null;
    }

    public final mn4 x(int i) {
        xp0 xp0Var = this.o;
        if (((ArrayList) xp0Var.b).size() > i) {
            return xp0Var.c(i);
        }
        z66 z66Var = new z66(getContext().getResources());
        z66Var.b = 0;
        y66 y66VarA = z66Var.a();
        getContext();
        vy vyVar = new vy(y66VarA);
        vyVar.e().setCallback(this);
        vyVar.Z = new uy(this, this);
        xp0Var.b(vyVar);
        return vyVar;
    }

    public final String y(int i) {
        if (!this.A0.u(i).s) {
            return getContext().getString(cic.d3);
        }
        Context context = getContext();
        o10 o10VarU = this.A0.u(i);
        int i2 = che.a;
        j10 j10Var = o10VarU.a;
        return j10Var == j10.o ? context.getString(cic.T) : j10Var == j10.c ? context.getString(cic.S) : context.getString(cic.R);
    }

    public final void z() {
        this.a = vl.b();
        getContext();
        this.b = zg4.b();
        this.w0 = ((o2a) this.a).h();
        this.Q0 = ((o2a) this.a).d();
        ((o2a) this.a).p().getClass();
        this.R0 = (hy) ((nqc) oae.b()).getAccessor().c(hy.class);
        this.c = this.b.i;
        this.S0 = new lhd(26, (knc) ((o2a) this.a).getAccessor().c(knc.class));
        setWillNotDraw(false);
        setTransitionGroup(true);
        this.E0 = new x3a(getContext(), this);
        this.V0 = new byc(getContext(), this.b.j);
        Drawable drawableB = gq3.b(getContext(), zhc.f0);
        this.W0 = drawableB;
        drawableB.setTint(-1);
    }

    public mn8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = new xp0();
        this.z0 = 0;
        this.N0 = true;
        this.X0 = new ajb();
        z();
    }
}
