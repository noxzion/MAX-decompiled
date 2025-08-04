package ru.ok.messages.media.attaches.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException;
import defpackage.a10;
import defpackage.a1e;
import defpackage.al7;
import defpackage.at7;
import defpackage.bf9;
import defpackage.bk4;
import defpackage.bsb;
import defpackage.c97;
import defpackage.cic;
import defpackage.cz0;
import defpackage.d96;
import defpackage.ee9;
import defpackage.ete;
import defpackage.g10;
import defpackage.ge9;
import defpackage.hb2;
import defpackage.hhd;
import defpackage.hy5;
import defpackage.i22;
import defpackage.j8e;
import defpackage.jc5;
import defpackage.jj7;
import defpackage.js;
import defpackage.k93;
import defpackage.kd9;
import defpackage.lf9;
import defpackage.mg5;
import defpackage.mif;
import defpackage.o06;
import defpackage.o10;
import defpackage.o2a;
import defpackage.ove;
import defpackage.p06;
import defpackage.q98;
import defpackage.r5;
import defpackage.r98;
import defpackage.ry;
import defpackage.swb;
import defpackage.tde;
import defpackage.tic;
import defpackage.to8;
import defpackage.udd;
import defpackage.ude;
import defpackage.uz;
import defpackage.vf4;
import defpackage.vl;
import defpackage.vo8;
import defpackage.xm8;
import defpackage.yqb;
import defpackage.zrb;
import java.io.File;
import java.util.ArrayList;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.attaches.AttachPhotoView;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;
import ru.ok.messages.views.dialogs.ProgressDialog;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public class FrgAttachPhoto extends FrgAttachView implements uz, ee9 {
    public FrameLayout M1;
    public AttachPhotoView N1;
    public kd9 O1;
    public int P1 = 0;
    public j8e Q1;
    public int R1;

    public final void E1(int i) {
        ProgressDialog progressDialogR1 = r1();
        if (progressDialogR1 == null) {
            return;
        }
        progressDialogR1.J1 = new hy5(1, this);
        j8e j8eVarA = ((ry) ((o2a) vl.b()).getAccessor().c(ry.class)).a(this.H1);
        this.Q1 = j8eVarA;
        this.R1 = i;
        j8eVarA.G(new o06(this, i, 0), new o06(this, i, 1));
    }

    public final void F1(boolean z) {
        if (!z) {
            if (s1() != null) {
                ((ActAttachesView) s1()).e();
            }
        } else {
            to8 to8VarL = ((o2a) ((k93) this.t1.b)).l();
            vo8 vo8Var = this.G1.a;
            o10 o10Var = this.H1;
            to8VarL.getClass();
            to8VarL.t(vo8Var, o10Var.q, new cz0());
        }
    }

    public final void G1(boolean z) {
        File fileK;
        if (this.H1.f()) {
            o10 o10Var = this.H1;
            if (o10Var.b.X && !ete.T(o10Var, this.G1)) {
                if (TextUtils.isEmpty(this.H1.b.y0)) {
                    fileK = null;
                } else {
                    fileK = ((mg5) this.u1.j()).n(this.H1.b.y0);
                }
                if (fileK == null || !fileK.exists()) {
                    fileK = ((mg5) this.u1.j()).k(this.H1.b.w0);
                }
                if (this.H1.n.c() && fileK.exists()) {
                    udd.q("ru.ok.messages.media.attaches.fragments.FrgAttachPhoto", "onGifPlayClicked: gif exists start play");
                    H1();
                    return;
                }
                if ((!z && !((hb2) this.u1.getAccessor().c(hb2.class)).b(true)) || this.H1.n.d()) {
                    udd.q("ru.ok.messages.media.attaches.fragments.FrgAttachPhoto", "onGifPlayClicked: gif not exists, do nothing, autoload disabled or loading in progress");
                    return;
                }
                udd.q("ru.ok.messages.media.attaches.fragments.FrgAttachPhoto", "onGifPlayClicked: gif not exists start download");
                this.u1.n().u(this.G1.a, this.H1.q, g10.X);
                o10 o10Var2 = this.H1;
                jc5 jc5Var = (jc5) this.u1.getAccessor().c(jc5.class);
                long j = this.G1.a.b;
                tde tdeVar = new tde();
                tdeVar.a = j;
                tdeVar.b = o10Var2.q;
                a10 a10Var = o10Var2.b;
                tdeVar.e = a10Var.w0;
                tdeVar.g = a10Var.x0;
                tdeVar.h = true;
                jc5Var.a(new ude(tdeVar));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    @Override // androidx.fragment.app.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean H0(android.view.MenuItem r6) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.media.attaches.fragments.FrgAttachPhoto.H0(android.view.MenuItem):boolean");
    }

    public final void H1() {
        udd.q("ru.ok.messages.media.attaches.fragments.FrgAttachPhoto", "playGif");
        r5 r5VarH1 = h1();
        if (r5VarH1 == null) {
            return;
        }
        kd9 kd9Var = this.O1;
        if (kd9Var != null) {
            kd9Var.l1(false);
            this.O1 = null;
        }
        q98 q98VarI = ((r98) c0()).i();
        bf9 bf9Var = new bf9(r5VarH1, null);
        this.O1 = new kd9(bf9Var, q98VarI, ((o2a) ((k93) this.t1.b)).h(), this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        this.M1.addView((View) bf9Var.c, layoutParams);
        kd9 kd9Var2 = this.O1;
        d96 d96Var = new d96(kd9Var2.o, this.H1);
        kd9Var2.Y = d96Var;
        ((al7) kd9Var2.c).r(d96Var, kd9Var2);
        ((lf9) ((ge9) kd9Var2.b)).b(kd9Var2);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void I0() {
        super.I0();
        j8e j8eVar = this.Q1;
        if (j8eVar != null) {
            tic.b((c97) j8eVar.o);
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        int i = this.R1;
        j8e j8eVar = this.Q1;
        if (j8eVar == null) {
            return;
        }
        this.R1 = i;
        j8eVar.G(new o06(this, i, 0), new o06(this, i, 1));
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        String str;
        super.M0(bundle);
        bundle.putInt("ru.ok.tamtam.extra.GIF_ERRORS_COUNT", this.P1);
        j8e j8eVar = this.Q1;
        if (j8eVar != null) {
            bundle.putStringArrayList("ru.ok.tamtam.extra.ATTACH_DOWNLOAD_OBSERVER", (ArrayList) j8eVar.c);
        }
        int i = this.R1;
        if (i != 0) {
            if (i == 1) {
                str = "SET_AS_BG";
            } else if (i == 2) {
                str = "SHARE";
            } else {
                if (i != 3) {
                    throw null;
                }
                str = "OPEN";
            }
            bundle.putString("ru.ok.tamtam.extra.DOWNLOAD_ACTION", str);
        }
    }

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView, ru.ok.messages.views.fragments.FrgSlideOut, defpackage.ojd
    public final void N(int i) {
        this.N1.setWrapContentMeasure(true);
        super.N(i);
    }

    @Override // defpackage.ee9
    public final void T() {
        F1(false);
    }

    @Override // defpackage.ee9
    public final void X() {
    }

    @Override // defpackage.ee9
    public final void Y(Throwable th) {
        if (th.getCause() == null || !(th.getCause() instanceof FileDataSource$FileDataSourceException)) {
            return;
        }
        int i = this.P1 + 1;
        this.P1 = i;
        View view = this.Y0;
        if (view == null) {
            return;
        }
        if (i > 2) {
            final int i2 = 0;
            view.post(new Runnable(this) { // from class: q06
                public final /* synthetic */ FrgAttachPhoto b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    FrgAttachPhoto frgAttachPhoto = this.b;
                    switch (i2) {
                        case 0:
                            Context contextE0 = frgAttachPhoto.e0();
                            if (contextE0 != null) {
                                int i3 = cic.D;
                                Handler handler = a06.h;
                                a06.H(0, contextE0, contextE0.getString(i3));
                                break;
                            }
                            break;
                        default:
                            frgAttachPhoto.G1(false);
                            break;
                    }
                }
            });
            return;
        }
        File fileK = ((mg5) this.u1.j()).k(this.H1.b.w0);
        File fileN = ((mg5) this.u1.j()).n(this.H1.b.y0);
        if (fileK.delete() || fileN.delete()) {
            final int i3 = 1;
            view.post(new Runnable(this) { // from class: q06
                public final /* synthetic */ FrgAttachPhoto b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    FrgAttachPhoto frgAttachPhoto = this.b;
                    switch (i3) {
                        case 0:
                            Context contextE0 = frgAttachPhoto.e0();
                            if (contextE0 != null) {
                                int i32 = cic.D;
                                Handler handler = a06.h;
                                a06.H(0, contextE0, contextE0.getString(i32));
                                break;
                            }
                            break;
                        default:
                            frgAttachPhoto.G1(false);
                            break;
                    }
                }
            });
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void m1(int i, int i2, Intent intent) {
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final boolean o1() {
        this.N1.getZoomableController().reset();
        this.N1.setWrapContentMeasure(true);
        return false;
    }

    @Override // androidx.fragment.app.a, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.W0 = true;
        this.N1.getZoomableController().reset();
    }

    @a1e
    public void onEvent(bk4 bk4Var) {
        if (this.s1 && this.a1 && this.H1.f() && TextUtils.equals(this.H1.b.x0, bk4Var.b)) {
            H1();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        A1();
    }

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView, androidx.fragment.app.a
    public final void x0(Menu menu, MenuInflater menuInflater) {
        if (this.G1.a.r() || this.Z.getBoolean("ru.ok.tamtam.extra.COMPAT_MODE", false)) {
            return;
        }
        menu.clear();
        menuInflater.inflate(bsb.menu_attach_photo, menu);
        js.b(this.v1, menu, null);
        boolean zW = this.G1.a.w();
        boolean zA = this.G1.a.A();
        boolean z = this.H1.f() && this.H1.b.X;
        i22 i22VarU1 = u1();
        mif mifVarW1 = w1();
        if (mifVarW1 != null) {
            MenuItem menuItemG = mifVarW1.g(yqb.menu_attachments__open_in);
            if (menuItemG != null && !zW) {
                menuItemG.setVisible(false);
            }
            MenuItem menuItemG2 = mifVarW1.g(yqb.menu_attachments__save_to_gallery);
            if (menuItemG2 != null && zW) {
                menuItemG2.setVisible(false);
            }
            MenuItem menuItemG3 = mifVarW1.g(yqb.menu_attachments__open_all_media);
            if (menuItemG3 != null && (zA || zW || i22VarU1 == null)) {
                menuItemG3.setVisible(false);
            }
            MenuItem menuItemG4 = mifVarW1.g(yqb.menu_attachments__go_to_message);
            if (menuItemG4 != null) {
                menuItemG4.setVisible(i22VarU1 != null);
            }
            MenuItem menuItemG5 = mifVarW1.g(yqb.menu_attachments__rotate_screen);
            if (menuItemG5 != null) {
                Context contextE0 = e0();
                if (contextE0 != null) {
                    Settings.System.getInt(contextE0.getContentResolver(), "accelerometer_rotation", 0);
                }
                menuItemG5.setVisible(false);
            }
            MenuItem menuItemG6 = mifVarW1.g(yqb.menu_attachments__send_photo);
            if (z) {
                menuItemG6.setTitle(cic.x2);
            } else {
                menuItemG6.setTitle(cic.H2);
            }
        }
        super.x0(menu, menuInflater);
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        jj7 jj7Var;
        View viewInflate = layoutInflater.inflate(zrb.frg_photo_view, viewGroup, false);
        this.M1 = (FrameLayout) viewInflate.findViewById(yqb.frg_photo_view__fl_photo);
        this.N1 = (AttachPhotoView) viewInflate.findViewById(yqb.frg_photo_view__iv_photo);
        boolean z = this.I1 && (jj7Var = this.G1.a.D0) != null && (jj7Var.v() > 1 || swb.D(vl.o) == vf4.c);
        AttachPhotoView attachPhotoView = this.N1;
        i22 i22VarU1 = u1();
        o10 o10Var = this.H1;
        xm8 xm8Var = this.G1;
        attachPhotoView.R0 = this.K1;
        attachPhotoView.S0 = z;
        attachPhotoView.V0 = i22VarU1;
        attachPhotoView.r(o10Var, xm8Var);
        this.N1.setListener(this);
        this.N1.setZoomEnabled(true);
        B1((SlideOutLayout) viewInflate, this.N1);
        if (this.I1) {
            this.N1.setWrapContentMeasure(true);
        }
        if (bundle != null) {
            this.P1 = bundle.getInt("ru.ok.tamtam.extra.GIF_ERRORS_COUNT", 0);
            this.Q1 = hhd.N((ry) ((o2a) vl.b()).getAccessor().c(ry.class), bundle, "ru.ok.tamtam.extra.ATTACH_DOWNLOAD_OBSERVER");
            if (bundle.containsKey("ru.ok.tamtam.extra.DOWNLOAD_ACTION")) {
                String string = bundle.getString("ru.ok.tamtam.extra.DOWNLOAD_ACTION");
                if (string == null) {
                    throw new NullPointerException("Name is null");
                }
                if (string.equals("SET_AS_BG")) {
                    i = 1;
                } else if (string.equals("SHARE")) {
                    i = 2;
                } else {
                    if (!string.equals("OPEN")) {
                        throw new IllegalArgumentException("No enum constant ru.ok.messages.media.attaches.fragments.FrgAttachPhoto.DownloadAction.".concat(string));
                    }
                    i = 3;
                }
                this.R1 = i;
            }
        }
        at7.i(viewInflate, new p06(this, 1));
        return viewInflate;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void z0() {
        super.z0();
        kd9 kd9Var = this.O1;
        if (kd9Var == null) {
            return;
        }
        kd9Var.l1(false);
        this.O1 = null;
    }

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView
    public final void z1(boolean z) {
        if (this.I1) {
            return;
        }
        udd.n("ru.ok.messages.media.attaches.fragments.FrgAttachPhoto", "setUserVisibleHintExtended: " + z);
        if (z) {
            G1(false);
        }
    }

    @a1e
    public void onEvent(ove oveVar) {
        if (this.s1 && oveVar.c == this.G1.a.b) {
            x1(oveVar, new p06(this, 0));
        }
    }
}
