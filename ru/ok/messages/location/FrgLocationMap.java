package ru.ok.messages.location;

import android.animation.ValueAnimator;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import androidx.fragment.app.b;
import androidx.fragment.app.c;
import defpackage.a06;
import defpackage.af9;
import defpackage.ajb;
import defpackage.av7;
import defpackage.bd;
import defpackage.be9;
import defpackage.c97;
import defpackage.cic;
import defpackage.cnc;
import defpackage.d16;
import defpackage.dd9;
import defpackage.de;
import defpackage.di3;
import defpackage.di7;
import defpackage.dm7;
import defpackage.duf;
import defpackage.e16;
import defpackage.eja;
import defpackage.ev7;
import defpackage.ezd;
import defpackage.fm7;
import defpackage.ge9;
import defpackage.gy5;
import defpackage.hd0;
import defpackage.hm7;
import defpackage.i22;
import defpackage.im7;
import defpackage.j2b;
import defpackage.k93;
import defpackage.kt7;
import defpackage.lt7;
import defpackage.mbe;
import defpackage.mm7;
import defpackage.mnc;
import defpackage.ms9;
import defpackage.nbe;
import defpackage.nh4;
import defpackage.nqc;
import defpackage.nt7;
import defpackage.nu9;
import defpackage.o2a;
import defpackage.oae;
import defpackage.ra6;
import defpackage.rf4;
import defpackage.sh0;
import defpackage.st7;
import defpackage.swb;
import defpackage.tf3;
import defpackage.tg;
import defpackage.tic;
import defpackage.udd;
import defpackage.vx5;
import defpackage.w6a;
import defpackage.wae;
import defpackage.whc;
import defpackage.xi4;
import defpackage.yd9;
import defpackage.yqb;
import defpackage.yzc;
import defpackage.z3d;
import defpackage.zu7;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.views.fragments.base.FrgBase;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public class FrgLocationMap extends FrgBase implements e16, d16 {
    public gy5 F1;
    public be9 G1;
    public duf H1;
    public wae I1;
    public di7 J1;
    public hm7 K1;
    public long L1;
    public int M1;
    public boolean N1;

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void A0() {
        super.A0();
        be9 be9Var = this.G1;
        if (be9Var != null) {
            ajb ajbVar = be9Var.K0;
            if (ajbVar != null) {
                ajbVar.b();
            }
            be9Var.L0.b();
            be9Var.w0.getClass();
            tic.b(be9Var.O0);
            tic.b(be9Var.X);
            tic.b(be9Var.N0);
            af9 af9Var = (af9) ((ge9) be9Var.b);
            nt7 nt7Var = af9Var.O0;
            if (nt7Var != null) {
                LinkedHashMap linkedHashMap = nt7Var.a;
                for (sh0 sh0Var : linkedHashMap.values()) {
                    sh0Var.a.q();
                    xi4 xi4Var = sh0Var.c;
                    if (xi4Var != null) {
                        xi4Var.f();
                    }
                }
                linkedHashMap.clear();
                nt7Var.b();
                nt7Var.a();
            }
            af9Var.G0.animate().cancel();
            ValueAnimator valueAnimator = af9Var.R0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            af9Var.o.f();
            this.G1 = null;
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void I0() {
        super.I0();
        be9 be9Var = this.G1;
        if (be9Var != null) {
            be9Var.Y.c(be9Var);
            ((af9) ((ge9) be9Var.b)).getClass();
            tic.b(be9Var.M0);
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        ((o2a) ((k93) this.t1.b)).m().f(this.N1 ? mnc.CHAT_SHARE_LOCATION : mnc.CHAT_LOCATION_VIEWER, eja.e);
        be9 be9Var = this.G1;
        if (be9Var != null) {
            be9Var.Y.b(be9Var);
            be9Var.c2();
            ((af9) ((ge9) be9Var.b)).getClass();
            ajb ajbVar = be9Var.K0;
            if (ajbVar != null && be9Var.G0.c == 1) {
                ajbVar.c(Boolean.TRUE);
            }
            tic.b(be9Var.M0);
            yzc yzcVar = ((j2b) be9Var.E0).b;
            yzcVar.getClass();
            long jO = (int) yzcVar.o(PmsKey.f54livelocationsendtimeout, 60);
            nu9 nu9VarN = ms9.k(jO, jO, TimeUnit.SECONDS, cnc.a()).n(de.a());
            c97 c97Var = new c97(new yd9(be9Var, 6), new dd9(12), z3d.i);
            nu9VarN.a(c97Var);
            be9Var.M0 = c97Var;
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        be9 be9Var = this.G1;
        hm7 hm7Var = be9Var.G0;
        kt7 kt7VarE = ((af9) ((ge9) be9Var.b)).E();
        dm7 dm7Var = be9Var.H0;
        boolean z = be9Var.J0;
        bundle.putParcelable("ru.ok.tamtam.extra.VIEW_STATE", new im7(hm7Var));
        bundle.putParcelable("ru.ok.tamtam.extra.MAP_CONFIG", new lt7(kt7VarE));
        bundle.putSerializable("ru.ok.tamtam.extra.LAST_LOCATION", dm7Var);
        bundle.putBoolean("ru.ok.tamtam.extra.KEEP_CURRENT_LOCATION", z);
    }

    @Override // defpackage.d16
    public final void d() {
        this.G1.c2();
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return "PICK_LOCATION";
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void m1(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 301) {
            this.H1.v();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final boolean o1() {
        be9 be9Var = this.G1;
        if (be9Var.G0.d != 3) {
            return false;
        }
        be9Var.Z1();
        return true;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void p1(int i, String[] strArr, int[] iArr) {
        if (i == 169 || i == 175) {
            this.H1.u(i, strArr, iArr);
        }
    }

    @Override // defpackage.e16
    public final void s(long j) {
        if (this.K1.c == 1) {
            this.u1.b().g("LIVE_LOCATION_STOP", "VIEWER");
        } else {
            this.u1.b().g("LIVE_LOCATION_STOP", "PICKER");
        }
        this.G1.Z1();
        this.J1.getClass();
    }

    public final void s1(av7 av7Var) {
        Context contextE0 = e0();
        if (contextE0 == null) {
            return;
        }
        dm7 dm7Var = av7Var.a;
        double d = dm7Var.a;
        nh4 nh4Var = (nh4) ((o2a) ((k93) this.t1.b)).getAccessor().c(nh4.class);
        ArrayList arrayList = swb.d;
        nh4Var.getClass();
        String str = "https://maps.google.com/maps?f=d&daddr=" + d + "," + dm7Var.b;
        String str2 = av7Var.e;
        if (str2 != null && str2.length() != 0) {
            try {
                str = str + " (" + URLEncoder.encode(str2, "utf-8") + ")";
            } catch (UnsupportedEncodingException e) {
                udd.s(ra6.class.getName(), "Can't encode name ".concat(str2), e);
            }
        }
        try {
            contextE0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e2) {
            udd.s("swb", "openDirections: ", e2);
            int i = cic.D1;
            Handler handler = a06.h;
            a06.H(0, contextE0, contextE0.getString(i));
        }
        this.u1.b().f("LOCATION_MAP_DIRECTION_CLICK");
    }

    @Override // defpackage.d16
    public final void u() {
    }

    @Override // defpackage.d16
    public final void x() {
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        mm7 mm7Var;
        String str;
        dm7 dm7Var;
        boolean z;
        long j;
        String strD;
        kt7 kt7Var;
        lt7 lt7Var;
        im7 im7Var;
        Context contextE0 = e0();
        c cVar = this.J0;
        av7 av7Var = null;
        if (contextE0 == null || cVar == null || this.Z == null) {
            udd.s("ru.ok.messages.location.FrgLocationMap", "Context or fragmentManager is null", null);
            return null;
        }
        this.H1 = new duf(this.u1.i(), this);
        ((o2a) ((k93) this.t1.b)).p().getClass();
        this.J1 = (di7) ((nqc) oae.b()).getAccessor().c(di7.class);
        w6a w6aVarO = this.u1.o();
        di3 di3VarG = this.u1.g();
        st7 st7Var = (st7) ((o2a) ((k93) this.t1.b)).getAccessor().c(st7.class);
        bd bdVarB = this.u1.b();
        mm7 mm7Var2 = (mm7) this.u1.getAccessor().c(mm7.class);
        this.I1 = (wae) this.u1.getAccessor().c(wae.class);
        long jS = ((j2b) this.u1.q()).a.s();
        int i = whc.E;
        String strI0 = i0(i);
        this.L1 = this.Z.getLong("ru.ok.tamtam.extra.CHAT_ID");
        this.M1 = this.Z.getInt("ru.ok.tamtam.extra.REQUEST_CODE");
        i22 i22VarB = this.u1.f().B(this.L1);
        if (i22VarB == null) {
            udd.s("ru.ok.messages.location.FrgLocationMap", "Chat is null", null);
            return null;
        }
        boolean zJ = i22VarB.J();
        Bundle bundle2 = this.Z;
        dm7 dm7Var2 = dm7.Z;
        if (bundle2 == null) {
            z = zJ;
            dm7Var = dm7Var2;
            mm7Var = mm7Var2;
            str = "ru.ok.messages.location.FrgLocationMap";
            j = 0;
        } else {
            long j2 = bundle2.getLong("ru.ok.tamtam.extra.MESSAGE_ID");
            mm7Var = mm7Var2;
            long j3 = this.Z.getLong("ru.ok.tamtam.extra.CONTACT_ID");
            dm7 dm7Var3 = (dm7) this.Z.getSerializable("ru.ok.tamtam.extra.LOCATION");
            if (dm7Var3 == null) {
                dm7Var3 = dm7Var2;
            }
            boolean z2 = this.Z.getBoolean("ru.ok.tamtam.extra.LIVE");
            str = "ru.ok.messages.location.FrgLocationMap";
            long j4 = this.Z.getLong("ru.ok.tamtam.extra.DATE");
            dm7Var = dm7Var2;
            boolean z3 = this.Z.getBoolean("ru.ok.tamtam.extra.ACTIVE");
            z = zJ;
            String string = this.Z.getString("ru.ok.tamtam.extra.DEVICE_ID");
            j = 0;
            if (j2 == 0) {
                av7Var = null;
            } else {
                if (j3 == ((j2b) this.u1.q()).a.s()) {
                    strD = i0(i);
                } else {
                    tf3 tf3VarI = di3VarG.i(j3, false);
                    strD = tf3VarI != null ? tf3VarI.d() : null;
                }
                zu7 zu7Var = new zu7(dm7Var3);
                zu7Var.c = j2;
                zu7Var.b = j3;
                zu7Var.e = strD;
                zu7Var.h = z2;
                zu7Var.j = j4;
                zu7Var.d = ev7.c;
                zu7Var.k = z3;
                zu7Var.l = string;
                av7Var = new av7(zu7Var);
            }
        }
        this.N1 = av7Var == null;
        hm7 hm7Var = (bundle == null || (im7Var = (im7) bundle.getParcelable("ru.ok.tamtam.extra.VIEW_STATE")) == null) ? null : im7Var.a;
        if (hm7Var == null) {
            boolean z4 = !i22VarB.b.J.b(32);
            if (this.Z != null) {
                z4 &= !r1.getBoolean("ru.ok.tamtam.extra.DISABLE_LIVE", false);
            }
            fm7 fm7Var = new fm7();
            fm7Var.a = z4;
            if (av7Var == null) {
                fm7Var.c = 2;
                fm7Var.d = 2;
                fm7Var.h = -1L;
            } else {
                fm7Var.c = 1;
                fm7Var.d = 1;
                fm7Var.h = av7Var.c;
            }
            fm7Var.i = z;
            fm7Var.j = ((j2b) this.u1.q()).a.g.getBoolean("app.dev.live.location.debug.view", false);
            fm7Var.k = ((j2b) this.u1.q()).a.g.getBoolean("app.dev.randomize.my.live.location", false);
            hm7Var = new hm7(fm7Var);
        }
        this.K1 = hm7Var;
        j2b j2bVarN = ((o2a) ((k93) this.t1.b)).n();
        int i2 = j2bVarN.c.g.getInt("app.location.map.type", 1);
        kt7 kt7Var2 = (bundle == null || (lt7Var = (lt7) bundle.getParcelable("ru.ok.tamtam.extra.MAP_CONFIG")) == null) ? null : lt7Var.a;
        if (kt7Var2 == null) {
            if (av7Var == null) {
                kt7 kt7Var3 = new kt7();
                kt7Var3.a = 1.401298464324817E-45d;
                kt7Var3.b = 1.401298464324817E-45d;
                kt7Var3.c = false;
                kt7Var3.d = true;
                kt7Var3.e = true;
                kt7Var3.f = i2;
                kt7Var3.g = 14.0f;
                kt7Var3.h = 0.0f;
                kt7Var3.i = 0.0f;
                kt7Var = new kt7(kt7Var3);
            } else {
                Bundle bundle3 = this.Z;
                float f = bundle3 == null ? 14.0f : bundle3.getFloat("ru.ok.tamtam.extra.ZOOM", 14.0f);
                dm7 dm7Var4 = av7Var.a;
                double d = dm7Var4.a;
                float f2 = f > 0.0f ? f : 14.0f;
                kt7 kt7Var4 = new kt7();
                kt7Var4.a = d;
                kt7Var4.b = dm7Var4.b;
                kt7Var4.c = false;
                kt7Var4.d = true;
                kt7Var4.e = true;
                kt7Var4.f = i2;
                kt7Var4.g = f2;
                kt7Var4.h = 0.0f;
                kt7Var4.i = 0.0f;
                kt7Var = new kt7(kt7Var4);
            }
            kt7Var2 = kt7Var;
        }
        dm7 dm7Var5 = bundle != null ? (dm7) bundle.getSerializable("ru.ok.tamtam.extra.LAST_LOCATION") : null;
        dm7 dm7Var6 = dm7Var5 == null ? dm7Var : dm7Var5;
        boolean z5 = bundle != null ? bundle.getBoolean("ru.ok.tamtam.extra.KEEP_CURRENT_LOCATION", true) : true;
        new WeakReference(this);
        new WeakReference(null);
        tg tgVarC = ((o2a) ((k93) this.t1.b)).c();
        mbe mbeVarQ = ((o2a) ((k93) this.t1.b)).q();
        rf4 rf4VarH = this.u1.h();
        long j5 = av7Var == null ? j : av7Var.c;
        c cVar2 = this.J0;
        mbeVarQ.getClass();
        af9 af9Var = new af9(contextE0, viewGroup, w6aVarO, di3VarG, st7Var, bdVarB, cVar2, j5, tgVarC, j2bVarN, ((nbe) mbeVarQ).a(), rf4VarH, U0().getBoolean("ru.ok.tamtam.extra.REGULAR_SENDING", true), (ezd) ((o2a) ((k93) this.t1.b)).getAccessor().c(ezd.class));
        String str2 = str;
        this.G1 = new be9(this.K1, kt7Var2, dm7Var6, z5, af9Var, mm7Var, this.I1, this.J1, jS, this.L1, strI0, av7Var, this, di3VarG, this.H1, rf4VarH, mbeVarQ, this.u1.q());
        if (this.K1.c != 1 && bundle == null) {
            this.H1.v();
        }
        af9Var.c();
        View view = (View) af9Var.c;
        if (view != null) {
            return view;
        }
        udd.s(str2, "Root view is null", null);
        return null;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void z0() {
        vx5 vx5VarP;
        a aVarD;
        super.z0();
        b bVarC0 = c0();
        if (bVarC0 == null || (bVarC0 instanceof ActLocationMap) || (aVarD = (vx5VarP = bVarC0.P()).D(yqb.frg_location_map__map)) == null) {
            return;
        }
        hd0 hd0Var = new hd0(vx5VarP);
        hd0Var.h(aVarD);
        hd0Var.d(true);
    }
}
