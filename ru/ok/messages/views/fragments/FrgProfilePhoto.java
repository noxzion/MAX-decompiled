package ru.ok.messages.views.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import defpackage.a06;
import defpackage.a1e;
import defpackage.bk4;
import defpackage.bsb;
import defpackage.cg3;
import defpackage.cic;
import defpackage.dk4;
import defpackage.er6;
import defpackage.fr6;
import defpackage.gqd;
import defpackage.gy9;
import defpackage.h16;
import defpackage.i6;
import defpackage.j2b;
import defpackage.jh0;
import defpackage.jlc;
import defpackage.js;
import defpackage.k93;
import defpackage.mif;
import defpackage.nbe;
import defpackage.nqc;
import defpackage.nv6;
import defpackage.o2a;
import defpackage.ove;
import defpackage.pn1;
import defpackage.sk7;
import defpackage.swb;
import defpackage.tr6;
import defpackage.tz;
import defpackage.u10;
import defpackage.vo8;
import defpackage.wo8;
import defpackage.wx3;
import defpackage.xq6;
import defpackage.y06;
import defpackage.yc5;
import defpackage.yle;
import defpackage.yqb;
import defpackage.ywa;
import defpackage.z66;
import defpackage.zhc;
import defpackage.zrb;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import one.me.sdk.zoom.ZoomableDraweeView;
import ru.ok.messages.views.dialogs.SaveToGalleryDialog;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public class FrgProfilePhoto extends FrgSlideOut {
    public ImageView G1;
    public ZoomableDraweeView H1;
    public i6 I1;
    public vo8 J1;
    public long K1;
    public boolean L1;
    public long M1;
    public long N1;

    @Override // androidx.fragment.app.a
    public final boolean H0(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            if (h1() == null) {
                return true;
            }
            c0().finish();
            return true;
        }
        if (itemId == yqb.menu_avatar_view__save_to_gallery) {
            if (h1() == null) {
                return true;
            }
            SaveToGalleryDialog.o1(this.I1.a, false).l1(this.J0, "ru.ok.messages.views.dialogs.SaveToGalleryDialog");
            return true;
        }
        if (itemId != yqb.menu_avatar_view__share || h1() == null) {
            return true;
        }
        long jN = ((j2b) ((gy9) this.u1.c()).z()).a.n();
        this.M1 = jN;
        String str = this.I1.a;
        ((xq6) ((o2a) ((k93) this.t1.b)).getAccessor().c(xq6.class)).a(str, new y06(jN, str, new WeakReference(this), 1));
        return true;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putLong("ru.ok.tamtam.extra.EXTRA_UPDATE_CONTROL_MSG", this.K1);
        bundle.putLong("ru.ok.tamtam.extra.EXTRA_DOWNLOAD_REQ_ID", this.M1);
        bundle.putLong("ru.ok.tamtam.extra.EXTRA_DOWNLOAD_AS_BG_REQ_ID", this.N1);
        if (this.L1) {
            bundle.putParcelable("ru.ok.tamtam.extra.EXTRA_CHANGED_CONTENT_HOLDER", this.I1);
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return "AVATAR_PHOTO";
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void m1(int i, int i2, Intent intent) {
    }

    @a1e
    @SuppressLint({"CheckResult"})
    public void onEvent(ove oveVar) {
        vo8 vo8Var = this.J1;
        if (vo8Var != null) {
            long j = oveVar.c;
            if (j == vo8Var.b) {
                if (!this.s1) {
                    wx3.C(this.w1, oveVar, true);
                    return;
                }
                ((o2a) ((k93) this.t1.b)).getClass();
                sk7 sk7VarM = nqc.a.m();
                sk7VarM.getClass();
                sk7.b(sk7VarM, j, true, 2).i(((nbe) ((o2a) ((k93) this.t1.b)).q()).b()).m(((nbe) ((o2a) ((k93) this.t1.b)).q()).a()).k(new pn1(new h16(this), 2, new yc5(19)));
            }
        }
    }

    public final void t1() {
        this.G1.setVisibility(4);
        LayoutInflater.Factory factoryC0 = c0();
        mif mifVarA = factoryC0 instanceof yle ? ((yle) factoryC0).a() : null;
        if (mifVarA != null) {
            mifVarA.l(this.I1.c);
        }
        this.H1.setVisibility(0);
        this.H1.setListener(new h16(this));
        ywa ywaVar = a06.a.get();
        List<String> list = this.I1.b;
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            try {
                fr6 fr6VarU = a06.u();
                tr6 tr6VarB = tr6.b(str);
                fr6VarU.getClass();
                arrayList.add(new er6(fr6VarU, tr6VarB, str));
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        ywaVar.g = new nv6(arrayList, true);
        ywaVar.i = true;
        ywaVar.l = this.H1.getController();
        this.H1.setController(ywaVar.a());
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        if (bundle != null) {
            this.K1 = bundle.getLong("ru.ok.tamtam.extra.EXTRA_UPDATE_CONTROL_MSG");
            i6 i6Var = (i6) bundle.getParcelable("ru.ok.tamtam.extra.EXTRA_CHANGED_CONTENT_HOLDER");
            this.I1 = i6Var;
            if (i6Var != null) {
                this.L1 = true;
            }
            this.M1 = bundle.getLong("ru.ok.tamtam.extra.EXTRA_DOWNLOAD_REQ_ID");
            this.N1 = bundle.getLong("ru.ok.tamtam.extra.EXTRA_DOWNLOAD_AS_BG_REQ_ID");
        }
        if (!this.L1) {
            this.I1 = (i6) this.Z.getParcelable("ru.ok.tamtam.extra.CONTENT_HOLDER");
        }
        wo8 wo8Var = (wo8) this.Z.getParcelable("ru.ok.tamtam.extra.EXTRA_CONTROL_MSG_DB_PARC");
        if (wo8Var != null) {
            this.J1 = wo8Var.a;
        }
    }

    @Override // androidx.fragment.app.a
    public final void x0(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(bsb.menu_avatar_view, menu);
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        SlideOutLayout slideOutLayout = (SlideOutLayout) layoutInflater.inflate(zrb.frg_profile_photo, viewGroup, false);
        ImageView imageView = (ImageView) slideOutLayout.findViewById(yqb.frg_profile_photo__progress);
        this.G1 = imageView;
        imageView.setImageDrawable(new u10(e0(), 0));
        ZoomableDraweeView zoomableDraweeView = (ZoomableDraweeView) slideOutLayout.findViewById(yqb.frg_profile_photo__iv_photo);
        this.H1 = zoomableDraweeView;
        z66 z66Var = new z66(h0());
        z66Var.l = jlc.j;
        z66Var.j = new u10(e0(), 0);
        Context contextE0 = e0();
        int i = zhc.v;
        z66Var.f = js.q(i, -1, contextE0);
        z66Var.h = js.q(i, -1, e0());
        z66Var.b = 0;
        zoomableDraweeView.setHierarchy(z66Var.a());
        this.H1.setZoomEnabled(true);
        this.H1.setOnTouchListener(new cg3(new GestureDetector(e0(), new tz(10, this)), 2));
        t1();
        slideOutLayout.setSlideOutListener(this);
        Z0(true);
        return slideOutLayout;
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        if (this.K1 == jh0Var.a) {
            if (this.s1) {
                this.G1.setVisibility(4);
                this.H1.setVisibility(0);
                this.H1.setZoomEnabled(false);
                a06.H(1, c0(), i0(cic.F));
                return;
            }
            wx3.C(this.w1, jh0Var, true);
        }
    }

    @a1e
    public void onEvent(bk4 bk4Var) {
        long j = this.M1;
        long j2 = bk4Var.a;
        HashSet hashSet = this.w1;
        String str = bk4Var.c;
        if (j == j2) {
            if (this.s1) {
                k1();
                swb.N(c0(), new File(str), ((o2a) ((k93) this.t1.b)).h());
                return;
            } else {
                wx3.C(hashSet, bk4Var, true);
                return;
            }
        }
        if (this.N1 != j2 || TextUtils.isEmpty(str)) {
            return;
        }
        if (this.s1) {
            k1();
            new gqd(((o2a) ((k93) this.t1.b)).h(), ((o2a) ((k93) this.t1.b)).f(), ((o2a) ((k93) this.t1.b)).n().b).a(this, str);
        } else {
            wx3.C(hashSet, bk4Var, true);
        }
    }

    @a1e
    public void onEvent(dk4 dk4Var) {
        long j = this.M1;
        long j2 = dk4Var.a;
        HashSet hashSet = this.w1;
        if (j == j2) {
            if (this.s1) {
                k1();
                a06.H(0, e0(), i0(cic.S2));
                return;
            } else {
                wx3.C(hashSet, dk4Var, true);
                return;
            }
        }
        if (this.N1 == j2) {
            if (this.s1) {
                k1();
                a06.E(e0(), cic.L2);
            } else {
                wx3.C(hashSet, dk4Var, false);
            }
        }
    }
}
