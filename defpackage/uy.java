package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.video.widgets.LiveVideoPlaceHolderView;
import ru.ok.messages.video.widgets.VideoPlayerSeekBar;
import ru.ok.messages.views.widgets.VideoInfoTextView;

/* loaded from: classes2.dex */
public final class uy {
    public static final int w = (int) vl.o.getResources().getDimension(mmb.attach_drawable);
    public static final Drawable x = vl.o.getResources().getDrawable(zhc.v);
    public static final Drawable y = vl.o.getResources().getDrawable(phc.B0);
    public static final Drawable z = vl.o.getResources().getDrawable(zhc.U);
    public final u10 a = new u10(vl.o);
    public final u10 b;
    public final u10 c;
    public final k93 d;
    public final r10 e;
    public final zg4 f;
    public final Context g;
    public final ty h;
    public o10 i;
    public xm8 j;
    public boolean k;
    public boolean l;
    public VideoInfoTextView m;
    public VideoPlayerSeekBar n;
    public boolean o;
    public final GradientDrawable p;
    public final wce q;
    public boolean r;
    public LiveVideoPlaceHolderView s;
    public c97 t;
    public float[] u;
    public i22 v;

    public uy(View view, ty tyVar) {
        u10 u10Var = new u10(vl.o);
        this.b = u10Var;
        u10 u10Var2 = new u10(vl.o, zhc.U);
        this.c = u10Var2;
        this.k = false;
        this.o = true;
        k93 k93VarB = vl.b();
        this.d = k93VarB;
        this.g = view.getContext();
        this.e = ((o2a) k93VarB).d();
        this.f = zg4.b();
        this.h = tyVar;
        u10Var.setCallback(view);
        u10Var2.setCallback(view);
        Context context = view.getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context);
        this.q = wceVarE;
        this.p = swb.H(Integer.valueOf(wceVarE.r), null, null);
        Drawable drawable = x;
        int i = wceVarE.t;
        js.D(drawable, i);
        js.D(z, i);
        js.D(y, i);
    }

    public final void a(y66 y66Var, fja fjaVar) {
        boolean zJ = ete.J(this.i);
        o10 o10Var = this.i;
        boolean z2 = false;
        if (o10Var.a == j10.c || zJ) {
            a10 a10Var = zJ ? o10Var.j.d.b : o10Var.b;
            boolean z3 = o10Var.n.a() || this.i.n.b();
            if (a10Var.w0 == 0 || a10Var.X || (z3 && !h(a10Var))) {
                y66Var.i(null, 3);
            } else {
                y66Var.i(this.a, 3);
            }
        } else {
            y66Var.i(null, 3);
        }
        if (this.v != null && ete.T(this.i, this.j)) {
            z2 = true;
        }
        BitmapDrawable bitmapDrawableB = this.e.b(this.i, z2);
        if (bitmapDrawableB != null) {
            y66Var.i(new glc(bitmapDrawableB, fjaVar), 1);
        } else {
            y66Var.i(null, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.graphics.Canvas r18, android.graphics.Rect r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy.b(android.graphics.Canvas, android.graphics.Rect, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ywa c(defpackage.gn4 r14, boolean r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy.c(gn4, boolean, boolean, boolean):ywa");
    }

    public final void d(int i, int i2) {
        VideoInfoTextView videoInfoTextView = this.m;
        if (videoInfoTextView != null) {
            videoInfoTextView.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            if (xy6.w(this.m)) {
                VideoInfoTextView videoInfoTextView2 = this.m;
                videoInfoTextView2.layout(i - videoInfoTextView2.getMeasuredWidth(), 0, i, this.m.getMeasuredHeight());
            } else {
                VideoInfoTextView videoInfoTextView3 = this.m;
                videoInfoTextView3.layout(0, 0, videoInfoTextView3.getMeasuredWidth(), this.m.getMeasuredHeight());
            }
        }
        VideoPlayerSeekBar videoPlayerSeekBar = this.n;
        if (videoPlayerSeekBar != null) {
            zg4 zg4Var = this.f;
            videoPlayerSeekBar.measure(View.MeasureSpec.makeMeasureSpec(i - (zg4Var.e * 2), 1073741824), View.MeasureSpec.makeMeasureSpec(zg4Var.d, 1073741824));
            VideoPlayerSeekBar videoPlayerSeekBar2 = this.n;
            videoPlayerSeekBar2.layout(0, 0, videoPlayerSeekBar2.getMeasuredWidth(), this.n.getMeasuredHeight());
        }
        LiveVideoPlaceHolderView liveVideoPlaceHolderView = this.s;
        if (liveVideoPlaceHolderView != null) {
            liveVideoPlaceHolderView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
            LiveVideoPlaceHolderView liveVideoPlaceHolderView2 = this.s;
            liveVideoPlaceHolderView2.layout(0, 0, liveVideoPlaceHolderView2.getMeasuredWidth(), this.s.getMeasuredHeight());
        }
    }

    public final boolean e(int i, int i2, MotionEvent motionEvent) {
        ty tyVar = this.h;
        if (tyVar == null) {
            return false;
        }
        if (this.i.a == j10.a) {
            return true;
        }
        boolean z2 = Math.sqrt(Math.pow(((double) i2) - ((double) motionEvent.getY()), 2.0d) + Math.pow(((double) i) - ((double) motionEvent.getX()), 2.0d)) <= ((double) (w / 2));
        o10 o10Var = this.i;
        j10 j10Var = o10Var.a;
        j10 j10Var2 = j10.o;
        ls8 ls8Var = ls8.EDITED;
        if (j10Var == j10Var2 || ete.L(o10Var)) {
            boolean zL = ete.L(this.i);
            o10 o10Var2 = this.i;
            if (zL) {
                o10Var2 = o10Var2.j.d;
            }
            n10 n10Var = o10Var2.d;
            if (n10Var.a == 0 && this.i.n.b()) {
                return false;
            }
            if (this.i.n.d() && n10Var.a == 0 && !zL) {
                if (z2) {
                    xm8 xm8Var = this.j;
                    if (xm8Var.a.z0 != ls8Var) {
                        tyVar.e(this.i, xm8Var);
                    }
                }
            } else {
                if (!z2) {
                    return false;
                }
                tyVar.d(this.i);
            }
            return true;
        }
        o10 o10Var3 = this.i;
        if (o10Var3.a != j10.c && !ete.J(o10Var3)) {
            return false;
        }
        a10 a10Var = ete.J(this.i) ? this.i.j.d.b : this.i.b;
        if (a10Var.w0 == 0 && this.i.n.b()) {
            return false;
        }
        boolean z3 = a10Var.X;
        if (z3 && this.i.n.c()) {
            tyVar.b(this.i);
        } else {
            if (!z2) {
                return false;
            }
            if (a10Var.w0 == 0 && (this.i.n.d() || this.i.n.e())) {
                xm8 xm8Var2 = this.j;
                if (xm8Var2.a.z0 != ls8Var) {
                    tyVar.e(this.i, xm8Var2);
                }
            } else if (z3) {
                if (this.i.n.d()) {
                    tyVar.a(this.i);
                } else {
                    tyVar.b(this.i);
                }
            } else if (this.k) {
                this.k = false;
                tyVar.c(this.i);
            } else if (this.i.n.e() || (this.i.n.b() && h(a10Var))) {
                tyVar.a(this.i);
            } else {
                if (!this.i.n.a() && (!this.i.n.b() || h(a10Var))) {
                    return false;
                }
                tyVar.c(this.i);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(defpackage.o10 r13, defpackage.xm8 r14, defpackage.i22 r15) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy.f(o10, xm8, i22):void");
    }

    public final void g(int i) {
        boolean z2 = this.r;
        u10 u10Var = this.b;
        if (z2) {
            this.r = false;
            if (u10Var.getLevel() == i) {
                u10Var.onLevelChange(i);
                return;
            }
        }
        u10Var.setLevel(i);
    }

    public final boolean h(a10 a10Var) {
        return !a10Var.X && this.i.n.b() && !this.k && ((o2a) this.d).n().a.m() - this.i.o > 60000;
    }

    public final void i() {
        boolean zO;
        tic.b(this.t);
        if (this.h == null) {
            return;
        }
        j2b j2bVarN = ((o2a) vl.b()).n();
        o10 o10Var = this.i;
        if (o10Var == null) {
            zO = false;
        } else {
            zO = ete.O(j2bVarN, ete.L(o10Var) ? o10Var.j.d.d : o10Var.d);
        }
        if (zO) {
            nu9 nu9VarN = ms9.l(1L, TimeUnit.SECONDS).n(de.a());
            c97 c97Var = new c97(new rgc(3, this), new pv0(22), z3d.i);
            nu9VarN.a(c97Var);
            this.t = c97Var;
        }
    }
}
