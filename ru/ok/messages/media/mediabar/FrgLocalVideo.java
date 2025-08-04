package ru.ok.messages.media.mediabar;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.a06;
import defpackage.al7;
import defpackage.at7;
import defpackage.che;
import defpackage.eaf;
import defpackage.ee9;
import defpackage.f5;
import defpackage.ge9;
import defpackage.hy5;
import defpackage.i16;
import defpackage.k93;
import defpackage.lf9;
import defpackage.mbe;
import defpackage.mv9;
import defpackage.mz;
import defpackage.nbe;
import defpackage.o2a;
import defpackage.o7f;
import defpackage.p7f;
import defpackage.pn1;
import defpackage.q98;
import defpackage.r1g;
import defpackage.r98;
import defpackage.r9f;
import defpackage.se9;
import defpackage.t9f;
import defpackage.tic;
import defpackage.tk7;
import defpackage.ty7;
import defpackage.udd;
import defpackage.w48;
import defpackage.wd9;
import defpackage.xd9;
import defpackage.xhe;
import defpackage.yhd;
import defpackage.yqb;
import defpackage.zrb;
import java.util.WeakHashMap;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public class FrgLocalVideo extends FrgLocalMedia implements ee9 {
    public q98 M1;
    public se9 N1;
    public xd9 O1;
    public SimpleDraweeView P1;
    public ty7 Q1;

    @Override // androidx.fragment.app.a
    public final boolean H0(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332 || !this.s1) {
            return true;
        }
        f1();
        return true;
    }

    @Override // ru.ok.messages.media.mediabar.FrgLocalMedia, ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void I0() {
        super.I0();
        x1();
    }

    @Override // ru.ok.messages.media.mediabar.FrgLocalMedia, ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        this.I1.c();
    }

    @Override // defpackage.pl7
    public final void O(tk7 tk7Var, Uri uri, int i, Uri uri2) {
        if (uri != null) {
            this.P1.setImageURI(uri);
        }
    }

    @Override // defpackage.ee9
    public final void T() {
        i16 i16VarS1 = s1();
        if (i16VarS1 != null) {
            i16VarS1.e();
        }
    }

    @Override // defpackage.ee9
    public final void X() {
        i16 i16VarS1 = s1();
        if (i16VarS1 == null) {
            return;
        }
        i16VarS1.c(true, true, false);
    }

    @Override // defpackage.ee9
    public final void Y(Throwable th) {
        a06.H(0, e0(), che.b(e0(), th));
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void j1() {
        xd9 xd9Var = this.O1;
        if (xd9Var == null) {
            return;
        }
        ge9 ge9Var = (ge9) xd9Var.b;
        if (ge9Var instanceof xhe) {
            ((xhe) ge9Var).c();
        }
    }

    @Override // ru.ok.messages.media.mediabar.FrgLocalMedia
    public final void u1() {
        if (this.O1 == null) {
            return;
        }
        i16 i16VarS1 = s1();
        if (i16VarS1 == null || !i16VarS1.f()) {
            this.O1.k1(false);
        } else {
            this.O1.k1(true);
        }
    }

    public final void v1() {
        int i = 2;
        int i2 = 0;
        int i3 = 1;
        if (this.O1 == null) {
            return;
        }
        tk7 tk7Var = this.G1;
        if (tk7Var == null || ((tk7Var instanceof mz) && r1g.p(((mz) tk7Var).y0.r))) {
            udd.q("ru.ok.messages.media.mediabar.FrgLocalMedia", "bindLocalMedia: Can't bind local media. Skip");
            ((View) this.N1.c).setVisibility(8);
            return;
        }
        udd.q("ru.ok.messages.media.mediabar.FrgLocalMedia", "bindLocalMedia: Bind local media success");
        ((View) this.N1.c).setVisibility(0);
        xd9 xd9Var = this.O1;
        tk7 tk7Var2 = this.G1;
        xd9Var.getClass();
        udd.p("xd9", "Bind local media %s", Long.valueOf(tk7Var2.b));
        ((al7) xd9Var.c).j = false;
        tic.b(xd9Var.y0);
        xd9Var.c2();
        xd9Var.b2();
        o7f o7fVarA = xd9Var.x0.a();
        o7fVarA.c = true;
        o7fVarA.e = true;
        o7fVarA.f = false;
        o7fVarA.g = false;
        o7fVarA.n = null;
        o7fVarA.s = true;
        p7f p7fVar = new p7f(o7fVarA);
        xd9Var.x0 = p7fVar;
        ((lf9) ((ge9) xd9Var.b)).d(p7fVar);
        boolean z = tk7Var2 instanceof mz;
        mbe mbeVar = xd9Var.Y;
        if (z) {
            mz mzVar = (mz) tk7Var2;
            if (r1g.p(mzVar.y0.r)) {
                nbe nbeVar = (nbe) mbeVar;
                yhd yhdVarI = xd9Var.w0.c(mzVar.y0, mzVar.z0, mzVar.A0).m(nbeVar.a()).i(nbeVar.b());
                pn1 pn1Var = new pn1(new wd9(xd9Var, i2), i, new wd9(xd9Var, i3));
                yhdVarI.k(pn1Var);
                xd9Var.y0 = pn1Var;
                return;
            }
        }
        mv9 mv9Var = new mv9(1, new w48(xd9Var, 12, tk7Var2));
        mbeVar.getClass();
        nbe nbeVar2 = (nbe) mbeVar;
        yhd yhdVarI2 = mv9Var.m(nbeVar2.a()).i(nbeVar2.b());
        pn1 pn1Var2 = new pn1(new wd9(xd9Var, i2), i, new wd9(xd9Var, i3));
        yhdVarI2.k(pn1Var2);
        xd9Var.y0 = pn1Var2;
    }

    public final void w1() {
        x1();
        View view = (View) this.N1.c;
        if (view != null) {
            view.setVisibility(0);
        }
        this.O1 = new xd9(this.N1, this.M1, e0(), ((o2a) ((k93) this.t1.b)).j().f, ((o2a) ((k93) this.t1.b)).q(), this, ((o2a) ((k93) this.t1.b)).s(), this.Q1);
        v1();
    }

    public final void x1() {
        if (this.O1 == null) {
            return;
        }
        udd.q("ru.ok.messages.media.mediabar.FrgLocalMedia", "Release");
        ((al7) this.O1.c).m();
        this.O1.l1(false);
        this.O1 = null;
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        SlideOutLayout slideOutLayout = (SlideOutLayout) layoutInflater.inflate(zrb.frg_local_video, viewGroup, false);
        slideOutLayout.setSlideOutListener(this);
        slideOutLayout.setBackgroundColor(this.v1.m);
        this.M1 = ((r98) c0()).b();
        this.Q1 = c0() instanceof ty7 ? (ty7) c0() : null;
        this.N1 = new se9(e0(), slideOutLayout.findViewById(yqb.frg_local_video__player), ((o2a) ((k93) this.t1.b)).c(), ((o2a) ((k93) this.t1.b)).b());
        if (bundle == null && this.Z.getBoolean("ru.ok.messages.extra.ANIMATED_FRAGMENT")) {
            this.O1 = new xd9(this.N1, this.M1, e0(), ((o2a) ((k93) this.t1.b)).j().f, ((o2a) ((k93) this.t1.b)).q(), this, ((o2a) ((k93) this.t1.b)).s(), this.Q1);
            v1();
        } else {
            ((View) this.N1.c).setVisibility(8);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) slideOutLayout.findViewById(yqb.frg_local_video__iv_video);
        this.P1 = simpleDraweeView;
        at7.i(simpleDraweeView, new f5(9, this));
        SimpleDraweeView simpleDraweeView2 = this.P1;
        if (this.H1) {
            simpleDraweeView2.setTransitionName(this.G1.a());
        }
        hy5 hy5Var = new hy5(2, this);
        WeakHashMap weakHashMap = eaf.a;
        t9f.u(slideOutLayout, hy5Var);
        r9f.c(slideOutLayout);
        return slideOutLayout;
    }

    @Override // ru.ok.messages.media.mediabar.FrgLocalMedia, ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void z0() {
        super.z0();
        x1();
    }
}
