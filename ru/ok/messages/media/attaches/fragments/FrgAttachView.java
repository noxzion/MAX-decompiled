package ru.ok.messages.media.attaches.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import defpackage.e44;
import defpackage.fu7;
import defpackage.gr8;
import defpackage.i22;
import defpackage.j6;
import defpackage.k93;
import defpackage.mif;
import defpackage.nbe;
import defpackage.nqc;
import defpackage.nr8;
import defpackage.o10;
import defpackage.o2a;
import defpackage.ove;
import defpackage.pn1;
import defpackage.r5;
import defpackage.sk7;
import defpackage.v06;
import defpackage.xm8;
import defpackage.y7;
import defpackage.yc5;
import defpackage.yle;
import defpackage.yqb;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.views.fragments.FrgSlideOut;
import ru.ok.messages.views.widgets.SlideOutLayout;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public abstract class FrgAttachView extends FrgSlideOut {
    public xm8 G1;
    public o10 H1;
    public boolean I1;
    public boolean J1;
    public boolean K1;
    public boolean L1 = false;

    public static Bundle t1(o10 o10Var, xm8 xm8Var, boolean z, boolean z2, boolean z3) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("ru.ok.tamtam.extra.PHOTO_ATTACH", o10Var != null ? gr8.toByteArray(b.d(o10Var)) : null);
        bundle.putParcelable("ru.ok.tamtam.extra.MESSAGE", new nr8(xm8Var));
        bundle.putBoolean("ru.ok.tamtam.extra.EXTRA_ENTER_TRANSITION", z);
        bundle.putBoolean("ru.ok.tamtam.extra.EXTRA_EXIT_TRANSITION", z2);
        bundle.putBoolean("ru.ok.tamtam.extra.START_WITH_LOW_RES", z3);
        return bundle;
    }

    public final void A1() {
        this.H1 = fu7.a(this.Z.getByteArray("ru.ok.tamtam.extra.PHOTO_ATTACH"));
        this.G1 = ((nr8) this.Z.getParcelable("ru.ok.tamtam.extra.MESSAGE")).a;
        this.I1 = this.Z.getBoolean("ru.ok.tamtam.extra.EXTRA_ENTER_TRANSITION", false);
        this.J1 = this.Z.getBoolean("ru.ok.tamtam.extra.EXTRA_EXIT_TRANSITION", false);
        this.K1 = this.Z.getBoolean("ru.ok.tamtam.extra.START_WITH_LOW_RES", false);
    }

    public final void B1(SlideOutLayout slideOutLayout, View view) {
        if (this.I1 || this.J1) {
            view.setTransitionName(this.H1.q);
        }
        if (this.I1) {
            return;
        }
        Z0(true);
        mif mifVarW1 = w1();
        if (mifVarW1 != null) {
            mifVarW1.m();
        }
        slideOutLayout.setSlideOutListener(this);
    }

    public final void C1() {
        v06 v06VarS1 = s1();
        if (v06VarS1 != null) {
            ActAttachesView actAttachesView = (ActAttachesView) v06VarS1;
            if (actAttachesView.v1 == 1) {
                actAttachesView.B1.d(2, "ATTACHES_SCREEN_TOGGLE_ORIENTATION");
                actAttachesView.setRequestedOrientation(0);
            } else {
                actAttachesView.B1.d(1, "ATTACHES_SCREEN_TOGGLE_ORIENTATION");
                actAttachesView.setRequestedOrientation(1);
            }
        }
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut, defpackage.ojd
    public final boolean D() {
        return !this.J1;
    }

    public void D1() {
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut, defpackage.ojd
    public void N(int i) {
        if (!this.J1) {
            super.N(i);
            return;
        }
        androidx.fragment.app.b bVarC0 = c0();
        bVarC0.getClass();
        y7.a(bVarC0);
    }

    @Override // androidx.fragment.app.a
    public final void P0(View view, Bundle bundle) {
        view.setBackgroundColor(-16777216);
        if (this.L1) {
            this.L1 = false;
            z1(this.a1);
        }
    }

    @Override // androidx.fragment.app.a
    public final void d1(boolean z) {
        super.d1(z);
        if (this.H1 != null) {
            z1(z);
        } else {
            this.L1 = true;
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return null;
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut, ru.ok.messages.views.fragments.base.FrgBase
    public final void n1(r5 r5Var) {
        super.n1(r5Var);
        if (!(r5Var instanceof v06)) {
            throw new RuntimeException("FrgAttachView must be attached to activity that implements FrgAttachView.Listener");
        }
    }

    public final i22 u1() {
        return this.u1.f().B(this.G1.a.x0);
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut
    /* renamed from: v1, reason: merged with bridge method [inline-methods] */
    public final v06 s1() {
        if (h1() != null) {
            return (v06) h1();
        }
        return null;
    }

    public final mif w1() {
        LayoutInflater.Factory factoryC0 = c0();
        if (factoryC0 instanceof yle) {
            return ((yle) factoryC0).a();
        }
        return null;
    }

    @Override // androidx.fragment.app.a
    public void x0(Menu menu, MenuInflater menuInflater) {
        MenuItem menuItemG;
        boolean z = (this.G1.a.A() || this.G1.a.c == 0 || (this.H1.f() && this.H1.b.w0 == 0)) ? false : true;
        mif mifVarW1 = w1();
        if (mifVarW1 == null || (menuItemG = mifVarW1.g(yqb.menu_attachments__forward)) == null) {
            return;
        }
        menuItemG.setVisible(z);
    }

    public final void x1(ove oveVar, j6 j6Var) {
        if (this.I1) {
            return;
        }
        long j = oveVar.c;
        ((o2a) ((k93) this.t1.b)).getClass();
        sk7 sk7VarM = nqc.a.m();
        sk7VarM.getClass();
        sk7.b(sk7VarM, j, true, 2).i(((nbe) ((o2a) ((k93) this.t1.b)).q()).b()).m(((nbe) ((o2a) ((k93) this.t1.b)).q()).a()).k(new pn1(new e44(this, 12, j6Var), 2, new yc5(18)));
    }

    public void y1(boolean z) {
    }

    public abstract void z1(boolean z);
}
