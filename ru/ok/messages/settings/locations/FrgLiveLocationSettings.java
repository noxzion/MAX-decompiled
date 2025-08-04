package ru.ok.messages.settings.locations;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bd;
import defpackage.c97;
import defpackage.cic;
import defpackage.cnc;
import defpackage.dd9;
import defpackage.de;
import defpackage.di7;
import defpackage.duf;
import defpackage.e16;
import defpackage.ge9;
import defpackage.j2b;
import defpackage.k93;
import defpackage.ld9;
import defpackage.mbe;
import defpackage.md9;
import defpackage.mif;
import defpackage.ms9;
import defpackage.nbe;
import defpackage.nqc;
import defpackage.nu9;
import defpackage.o2a;
import defpackage.oae;
import defpackage.qmc;
import defpackage.t52;
import defpackage.te9;
import defpackage.tic;
import defpackage.udd;
import defpackage.w6a;
import defpackage.yzc;
import defpackage.z3d;
import defpackage.zs7;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.views.fragments.base.FrgBase;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public class FrgLiveLocationSettings extends FrgBase implements e16 {
    public md9 F1;
    public duf G1;

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void I0() {
        super.I0();
        md9 md9Var = this.F1;
        ((Set) ((te9) ((ge9) md9Var.b)).a).remove(md9Var);
        md9Var.o.getClass();
        tic.b(md9Var.y0);
        tic.b(md9Var.z0);
        md9Var.X.f(md9Var);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        md9 md9Var = this.F1;
        te9 te9Var = (te9) ((ge9) md9Var.b);
        te9Var.t(md9Var);
        te9Var.A(true);
        md9Var.o.getClass();
        md9Var.Z1();
        tic.b(md9Var.z0);
        yzc yzcVar = ((j2b) md9Var.c).b;
        yzcVar.getClass();
        long jO = (int) yzcVar.o(PmsKey.f54livelocationsendtimeout, 60);
        nu9 nu9VarN = ms9.k(jO, jO, TimeUnit.SECONDS, cnc.a()).n(de.a());
        c97 c97Var = new c97(new ld9(md9Var, 0), new dd9(2), z3d.i);
        nu9VarN.a(c97Var);
        md9Var.z0 = c97Var;
        md9Var.X.d(md9Var);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putBoolean("MvcControllerLiveLocationSettingsImpl.permissionChecked", this.F1.A0);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return "SETTINGS_LIVE_LOCATIONS";
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void m1(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 301) {
            this.G1.v();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void p1(int i, String[] strArr, int[] iArr) {
        if (i == 169 || i == 175) {
            this.G1.u(i, strArr, iArr);
        }
    }

    @Override // defpackage.e16
    public final void s(long j) {
        udd.p("ru.ok.messages.settings.locations.FrgLiveLocationSettings", "On stop now location click %d", Long.valueOf(j));
        md9 md9Var = this.F1;
        md9Var.o.getClass();
        md9Var.Y.g("LIVE_LOCATION_STOP", "SETTINGS");
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextE0 = e0();
        if (contextE0 == null) {
            udd.s("ru.ok.messages.settings.locations.FrgLiveLocationSettings", "Context is null", null);
            return null;
        }
        ((o2a) ((k93) this.t1.b)).p().getClass();
        di7 di7Var = (di7) ((nqc) oae.b()).getAccessor().c(di7.class);
        j2b j2bVarN = ((o2a) ((k93) this.t1.b)).n();
        t52 t52VarE = ((o2a) ((k93) this.t1.b)).e();
        w6a w6aVar = (w6a) ((o2a) ((k93) this.t1.b)).getAccessor().c(w6a.class);
        zs7 zs7VarR = ((o2a) ((k93) this.t1.b)).r();
        mbe mbeVarQ = ((o2a) ((k93) this.t1.b)).q();
        mbeVarQ.getClass();
        qmc qmcVarA = ((nbe) mbeVarQ).a();
        te9 te9Var = new te9(contextE0, viewGroup, w6aVar);
        bd bdVarB = ((o2a) ((k93) this.t1.b)).b();
        this.G1 = new duf(this.u1.i(), this);
        md9 md9Var = new md9(te9Var, j2bVarN, t52VarE, di7Var, zs7VarR, bdVarB, this.G1, qmcVarA, this.u1.h(), this);
        this.F1 = md9Var;
        if (bundle != null) {
            md9Var.A0 = bundle.getBoolean("MvcControllerLiveLocationSettingsImpl.permissionChecked");
        }
        mif mifVarI1 = i1();
        if (mifVarI1 != null) {
            mifVarI1.l(i0(cic.o0));
        }
        te9Var.c();
        View view = (View) te9Var.c;
        if (view != null) {
            return view;
        }
        udd.s("ru.ok.messages.settings.locations.FrgLiveLocationSettings", "Root view is null", null);
        return null;
    }
}
