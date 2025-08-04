package ru.ok.messages.media.mediabar;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.b;
import defpackage.a06;
import defpackage.at7;
import defpackage.bsb;
import defpackage.cic;
import defpackage.im;
import defpackage.js;
import defpackage.k93;
import defpackage.kpa;
import defpackage.mif;
import defpackage.mpa;
import defpackage.o2a;
import defpackage.oc3;
import defpackage.od9;
import defpackage.pha;
import defpackage.pwc;
import defpackage.ql7;
import defpackage.r1g;
import defpackage.r5;
import defpackage.rwc;
import defpackage.tk7;
import defpackage.ur6;
import defpackage.vd9;
import defpackage.yle;
import defpackage.yqb;
import defpackage.ywa;
import defpackage.zrb;
import ru.ok.messages.views.dialogs.ConfirmationDialog;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public class FrgLocalPhoto extends FrgLocalMedia implements ql7, oc3 {
    public LocalPhotoView M1;

    @Override // androidx.fragment.app.a
    public final boolean H0(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            o1();
            r5 r5VarH1 = h1();
            if (r5VarH1 == null || !this.s1) {
                return true;
            }
            r5VarH1.onBackPressed();
            return true;
        }
        if (menuItem.getItemId() != yqb.menu_local_photo__clear_edit) {
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("ru.ok.tamtam.extra.CONTENT_RES_ID", cic.i2);
        bundle.putInt("ru.ok.tamtam.extra.POSITIVE_TEXT_RES_ID", cic.l2);
        bundle.putInt("ru.ok.tamtam.extra.NEGATIVE_TEXT_RES_ID", cic.r);
        ConfirmationDialog confirmationDialog = new ConfirmationDialog();
        confirmationDialog.Y0(bundle);
        confirmationDialog.c1(0, this);
        confirmationDialog.l1(this.J0, "ru.ok.messages.views.dialogs.ConfirmationDialog");
        return true;
    }

    @Override // ru.ok.messages.media.mediabar.FrgLocalMedia, ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        this.I1.b();
    }

    @Override // defpackage.pl7
    public final void O(tk7 tk7Var, Uri uri, int i, Uri uri2) {
        ur6 ur6VarD = ur6.d(at7.x(uri.toString()));
        if (uri2 != null) {
            ur6VarD.l = new pha(uri2);
        }
        ywa ywaVar = a06.a.get();
        ywaVar.e = ur6VarD.a();
        ywaVar.l = this.M1.getController();
        pwc pwcVar = ((o2a) ((k93) this.t1.b)).j().f;
        if (!r1g.p(tk7Var.o) && !kpa.b(pwcVar.e(tk7Var), tk7Var)) {
            ur6 ur6VarD2 = ur6.d(at7.x(tk7Var.o));
            int i2 = tk7Var.X;
            if (i2 != 0) {
                ur6VarD2.l = new mpa(i2, 0);
            }
            ywaVar.f = ur6VarD2.a();
        }
        this.M1.setController(ywaVar.a());
        v1();
    }

    @Override // ru.ok.messages.media.mediabar.FrgLocalMedia, androidx.fragment.app.a
    public final void P0(View view, Bundle bundle) {
        super.P0(view, bundle);
        this.I1.b();
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut, defpackage.ojd
    public final void Q() {
        super.Q();
        this.M1.getZoomableController().reset();
    }

    @Override // defpackage.oc3
    public final void S(Bundle bundle) {
        b bVarC0 = c0();
        if (bVarC0 instanceof ActLocalMedias) {
            vd9 vd9Var = ((ActLocalMedias) bVarC0).m1;
            vd9Var.getClass();
            vd9Var.y0 = new kpa(null, null, null, null, null, null);
            vd9Var.d2();
            vd9Var.f2(new od9(vd9Var, 5));
            vd9Var.f2(new od9(vd9Var, 0));
        }
    }

    @Override // defpackage.ql7
    public final void b() {
        if (s1() != null) {
            s1().e();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final boolean o1() {
        this.M1.getZoomableController().reset();
        return false;
    }

    public final void v1() {
        MenuItem menuItemG;
        LayoutInflater.Factory factoryC0 = c0();
        mif mifVarA = factoryC0 instanceof yle ? ((yle) factoryC0).a() : null;
        if (mifVarA == null || (menuItemG = mifVarA.g(yqb.menu_local_photo__clear_edit)) == null) {
            return;
        }
        rwc rwcVarH = ((o2a) ((k93) this.t1.b)).j().f.h(this.G1);
        if (rwcVarH != null) {
            menuItemG.setVisible(kpa.b(rwcVarH.c, rwcVarH.a));
        } else {
            menuItemG.setVisible(false);
        }
        b bVarC0 = c0();
        if (bVarC0 instanceof im) {
            bVarC0.invalidateOptionsMenu();
        }
    }

    @Override // androidx.fragment.app.a
    public final void x0(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(bsb.menu_local_photo, menu);
        js.b(this.v1, menu, null);
        v1();
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        SlideOutLayout slideOutLayout = (SlideOutLayout) layoutInflater.inflate(zrb.frg_local_photo, viewGroup, false);
        slideOutLayout.setSlideOutListener(this);
        slideOutLayout.setBackgroundColor(this.v1.m);
        LocalPhotoView localPhotoView = (LocalPhotoView) slideOutLayout.findViewById(yqb.frg_local_photo__iv_photo);
        this.M1 = localPhotoView;
        localPhotoView.setListener(this);
        this.M1.setZoomEnabled(true);
        LocalPhotoView localPhotoView2 = this.M1;
        if (this.H1) {
            localPhotoView2.setTransitionName(this.G1.a());
        }
        return slideOutLayout;
    }
}
