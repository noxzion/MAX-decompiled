package ru.ok.messages.settings.caching;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a06;
import defpackage.at7;
import defpackage.c97;
import defpackage.cfd;
import defpackage.cic;
import defpackage.cnc;
import defpackage.de;
import defpackage.dhe;
import defpackage.e4d;
import defpackage.ed5;
import defpackage.eja;
import defpackage.h30;
import defpackage.hvf;
import defpackage.hz2;
import defpackage.jfd;
import defpackage.k93;
import defpackage.kp;
import defpackage.mnc;
import defpackage.nqc;
import defpackage.nu9;
import defpackage.o2a;
import defpackage.oae;
import defpackage.ov7;
import defpackage.pc;
import defpackage.qv0;
import defpackage.tv0;
import defpackage.uv0;
import defpackage.vl;
import defpackage.w06;
import defpackage.x06;
import defpackage.yqb;
import defpackage.z3d;
import defpackage.zg4;
import java.util.ArrayList;
import ru.ok.messages.settings.FrgBaseSettings;
import ru.ok.messages.views.dialogs.ProgressDialog;

/* loaded from: classes2.dex */
public class FrgCachingSettings extends FrgBaseSettings implements tv0 {
    public final kp I1 = vl.o.a().c;
    public String J1 = "";
    public String[] K1;
    public uv0 L1;

    @Override // defpackage.tv0
    public final void G() {
        a aVarE = this.J0.E("ru.ok.messages.views.dialogs.ProgressDialog");
        if ((aVarE instanceof ProgressDialog ? (ProgressDialog) aVarE : null) != null) {
            return;
        }
        q1(cic.d1, false);
    }

    @Override // defpackage.tv0
    public final void J() {
        a06.H(0, V0(), i0(cic.c1));
    }

    @Override // defpackage.tv0
    public final void L() {
        a06.H(0, V0(), i0(cic.D));
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        this.L1.b();
        ((o2a) ((k93) this.t1.b)).m().f(mnc.SETTINGS_CACHE, eja.e);
    }

    @Override // defpackage.tv0
    public final void U() {
        a aVarE = this.J0.E("ru.ok.messages.views.dialogs.ProgressDialog");
        if ((aVarE instanceof ProgressDialog ? (ProgressDialog) aVarE : null) != null) {
            return;
        }
        r1();
    }

    @Override // defpackage.tv0
    public final void e(ArrayList arrayList) {
        RecyclerView recyclerView = new RecyclerView(V0(), null);
        e0();
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        recyclerView.setAdapter(new hz2(e0(), arrayList));
        ov7 ov7Var = new ov7(V0());
        int i = cic.g1;
        pc pcVar = ov7Var.a;
        pcVar.d = pcVar.a.getText(i);
        ov7Var.f(recyclerView).d(cic.f1, new x06(this, arrayList, 2)).a();
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return "SETTINGS_MEDIA_CACHING";
    }

    @Override // defpackage.tv0
    public final void l(String str) {
        this.J1 = str;
        if (this.s1) {
            w1();
        }
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final ArrayList s1() {
        ArrayList arrayList = new ArrayList();
        int i = yqb.setting_caching_time;
        String strI0 = i0(cic.Q0);
        kp kpVar = this.I1;
        int i2 = kpVar.g.getInt("app.media.caching.time", 0);
        arrayList.add(e4d.a(i, strI0, i2 != 1 ? i2 != 2 ? i2 != 3 ? i0(cic.R0) : i0(cic.U0) : i0(cic.S0) : i0(cic.T0)));
        int i3 = yqb.setting_caching_limit;
        String strI02 = i0(cic.O0);
        long j = kpVar.g.getLong("app.media.caching.limit", -1L);
        e4d e4dVarA = e4d.a(i3, strI02, j <= 0 ? i0(cic.P0) : dhe.w(j, false, null));
        e4dVarA.Z = true;
        arrayList.add(e4dVarA);
        arrayList.add(new e4d(yqb.setting_caching_clear_cache, i0(cic.g1), i0(cic.h1), this.J1, null, 1));
        return arrayList;
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final String t1() {
        return i0(cic.e1);
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final void u1(int i) {
        if (i == yqb.setting_caching_time) {
            String[] strArr = {i0(cic.R0), i0(cic.T0), i0(cic.S0), i0(cic.U0)};
            ov7 ov7Var = new ov7(V0());
            int i2 = cic.Q0;
            pc pcVar = ov7Var.a;
            pcVar.d = pcVar.a.getText(i2);
            x06 x06Var = new x06(this, strArr, 1);
            pc pcVar2 = ov7Var.a;
            pcVar2.p = strArr;
            pcVar2.r = x06Var;
            ov7Var.a();
            return;
        }
        if (i != yqb.setting_caching_limit) {
            if (i == yqb.setting_caching_clear_cache) {
                uv0 uv0Var = this.L1;
                synchronized (uv0Var) {
                    try {
                        if (uv0Var.k == null) {
                            uv0Var.h.U();
                            nu9 nu9VarN = uv0Var.c().r(uv0Var.f).n(uv0Var.g);
                            c97 c97Var = new c97(new qv0(uv0Var, 4), new qv0(uv0Var, 5), z3d.i);
                            nu9VarN.a(c97Var);
                            uv0Var.a(c97Var);
                        } else {
                            uv0Var.h.e((ArrayList) uv0Var.k.c);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            return;
        }
        jfd jfdVar = new jfd(e0());
        int i3 = this.v1.k;
        cfd configBuilder = jfdVar.getConfigBuilder();
        configBuilder.b = 0.0f;
        configBuilder.d = 0.0f;
        configBuilder.c = this.K1.length - 1;
        long j = this.I1.g.getLong("app.media.caching.limit", -1L);
        configBuilder.d = j == 536870912 ? 0 : j == 1073741824 ? 1 : j == 2147483648L ? 2 : j == 4294967296L ? 3 : 4;
        int i4 = this.v1.M;
        configBuilder.j = i4;
        configBuilder.r = i4;
        zg4 zg4Var = this.q1;
        int i5 = zg4Var.b;
        configBuilder.f = i5;
        configBuilder.k = i3;
        configBuilder.w = i3;
        configBuilder.g = i5;
        configBuilder.l = i3;
        configBuilder.G = 1.0f;
        int i6 = zg4Var.f;
        configBuilder.h = i6;
        configBuilder.i = zg4Var.h;
        configBuilder.E = true;
        configBuilder.D = -1;
        configBuilder.C = zg4Var.l;
        configBuilder.B = i3;
        configBuilder.W = true;
        configBuilder.A = true;
        configBuilder.m = this.K1.length - 1;
        configBuilder.K = zg4Var.e;
        configBuilder.L = i6;
        jfd jfdVar2 = configBuilder.a;
        jfdVar2.getClass();
        jfdVar2.b = configBuilder.b;
        jfdVar2.c = configBuilder.c;
        jfdVar2.o = configBuilder.d;
        jfdVar2.w0 = configBuilder.e;
        jfdVar2.x0 = configBuilder.f;
        jfdVar2.y0 = configBuilder.g;
        jfdVar2.z0 = configBuilder.h;
        jfdVar2.A0 = configBuilder.i;
        jfdVar2.B0 = configBuilder.j;
        jfdVar2.C0 = configBuilder.k;
        jfdVar2.D0 = configBuilder.l;
        jfdVar2.E0 = configBuilder.m;
        jfdVar2.F0 = configBuilder.n;
        jfdVar2.G0 = configBuilder.o;
        jfdVar2.H0 = configBuilder.p;
        jfdVar2.I0 = configBuilder.q;
        jfdVar2.J0 = configBuilder.r;
        jfdVar2.K0 = configBuilder.s;
        jfdVar2.L0 = configBuilder.t;
        jfdVar2.M0 = configBuilder.u;
        jfdVar2.N0 = configBuilder.v;
        jfdVar2.O0 = configBuilder.w;
        jfdVar2.P0 = configBuilder.x;
        jfdVar2.S0 = configBuilder.y;
        jfdVar2.Q0 = configBuilder.z;
        jfdVar2.R0 = configBuilder.A;
        cfd cfdVar = jfdVar2.v1;
        String[] strArr2 = cfdVar.F;
        jfdVar2.w1 = strArr2;
        jfdVar2.x1 = strArr2 != null && strArr2.length > 0;
        jfdVar2.y1 = cfdVar.G;
        jfdVar2.z1 = cfdVar.H;
        jfdVar2.A1 = cfdVar.I;
        jfdVar2.Q1 = cfdVar.J;
        jfdVar2.R1 = cfdVar.U;
        jfdVar2.T1 = cfdVar.T;
        jfdVar2.a1 = configBuilder.B;
        jfdVar2.b1 = configBuilder.C;
        jfdVar2.c1 = configBuilder.D;
        jfdVar2.B1 = configBuilder.E;
        jfdVar2.G1 = configBuilder.L;
        jfdVar2.F1 = configBuilder.K;
        jfdVar2.H1 = configBuilder.M;
        int i7 = configBuilder.N;
        jfdVar2.e1 = i7;
        jfdVar2.d1 = i7;
        int i8 = configBuilder.O;
        jfdVar2.g1 = i8;
        jfdVar2.f1 = i8;
        jfdVar2.X0 = configBuilder.Q;
        jfdVar2.W0 = configBuilder.P;
        jfdVar2.Y0 = configBuilder.S;
        jfdVar2.C1 = configBuilder.R;
        jfdVar2.T0 = configBuilder.V;
        jfdVar2.U0 = configBuilder.W;
        jfdVar2.d();
        jfdVar2.e();
        jfdVar2.c();
        jfdVar2.v1 = null;
        jfdVar2.requestLayout();
        jfdVar.setValueFormatListener(new w06(this));
        at7.g(jfdVar, this.q1.r);
        at7.f(jfdVar, this.q1.r);
        ov7 ov7Var2 = new ov7(V0());
        int i9 = cic.O0;
        pc pcVar3 = ov7Var2.a;
        pcVar3.d = pcVar3.a.getText(i9);
        ov7Var2.f(jfdVar).d(cic.G, new x06(this, jfdVar, 0)).a();
    }

    @Override // androidx.fragment.app.a
    public final void v0(Context context) {
        super.v0(context);
        this.K1 = new String[]{"512MB", "1GB", "2GB", "4GB", i0(cic.P0)};
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final void v1(int i, Object obj) {
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        ((o2a) ((k93) this.t1.b)).p().getClass();
        nqc nqcVar = (nqc) oae.b();
        this.L1 = new uv0((ed5) nqcVar.getAccessor().c(ed5.class), (h30) ((o2a) ((k93) this.t1.b)).getAccessor().c(h30.class), new hvf(e0()), nqcVar.u(), cnc.a(), de.a(), new w06(this), this);
    }
}
