package defpackage;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes2.dex */
public final class xce implements the {
    public static final /* synthetic */ int B0 = 0;
    public wce A0;
    public final di3 X;
    public final t52 Y;
    public final float Z = 100.0f;
    public final Context a;
    public final j2b b;
    public final x7 c;
    public final n1b o;
    public xi4 w0;
    public c97 x0;
    public wce y0;
    public wce z0;

    public xce(Context context, j2b j2bVar, x7 x7Var, n1b n1bVar, t52 t52Var, di3 di3Var) throws Exception {
        this.a = context;
        this.b = j2bVar;
        this.c = x7Var;
        this.o = n1bVar;
        this.Y = t52Var;
        this.X = di3Var;
        wce.b0 = this;
        c();
    }

    public final void a(String str, boolean z) {
        if (z) {
            this.z0 = null;
            this.b.c.l("app.theme", str);
            km4.y0.n(this.a).l(str);
        }
        this.y0 = null;
        grd grdVar = wce.c0;
        grdVar.setValue(null);
        this.o.a();
        this.X.e();
        this.Y.s();
        wce wceVarC = c();
        this.y0 = wceVarC;
        grdVar.setValue(wceVarC);
        Iterator it = this.c.a.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) ((WeakReference) it.next()).get();
            if (activity instanceof r5) {
                udd.q("xce", "changeTamTheme: call recreate for ".concat(activity.getClass().getName()));
                r5 r5Var = (r5) activity;
                wce wceVar = this.y0;
                if (r5Var.h0()) {
                    r5Var.R0 = wceVar;
                    try {
                        r5Var.a0();
                        r5.X(wceVar, r5Var.P().c.f());
                    } catch (Exception unused) {
                        r5Var.recreate();
                    }
                } else {
                    r5Var.recreate();
                }
            }
        }
    }

    public final void b(boolean z) {
        c97 c97Var;
        if (this.b.c.g.getString("app.night.mode", "app.night.mode.system").equals("app.night.mode")) {
            return;
        }
        if (z || (c97Var = this.x0) == null || c97Var.h()) {
            wce wceVarD = d();
            if (wceVarD.e.equals(c().e)) {
                return;
            }
            if (z) {
                c97 c97Var2 = this.x0;
                if (c97Var2 != null) {
                    if (!c97Var2.h()) {
                        c97 c97Var3 = this.x0;
                        c97Var3.getClass();
                        bj4.a(c97Var3);
                    }
                    this.x0 = null;
                }
                StringBuilder sb = new StringBuilder("checkNightModeState: change theme to ");
                String str = wceVarD.e;
                sb.append(str);
                udd.q("xce", sb.toString());
                a(str, false);
            } else {
                udd.q("xce", "changeThemeAfterNightModeCheck: schedule theme change after delay");
                nu9 nu9VarN = ms9.u(MultiFileUploader.UPLOAD_NEXT_INTERVAL, TimeUnit.MILLISECONDS, cnc.a()).n(de.a());
                c97 c97Var4 = new c97(new kce(6), new kce(7), new f5(18, this));
                nu9VarN.a(c97Var4);
                this.x0 = c97Var4;
            }
            if (z) {
                f();
            }
        }
    }

    public final wce c() throws Exception {
        if (this.y0 == null) {
            wce wceVarD = d();
            this.y0 = wceVarD;
            wce.c0.setValue(wceVarD);
        }
        return this.y0;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7 A[EDGE_INSN: B:80:0x00a7->B:42:0x00a7 BREAK  A[LOOP:1: B:21:0x0059->B:81:?]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.wce d() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xce.d():wce");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e() {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xce.e():boolean");
    }

    public final void f() {
        long jC;
        xi4 xi4Var = this.w0;
        if (xi4Var != null) {
            if (!xi4Var.h()) {
                this.w0.f();
            }
            this.w0 = null;
        }
        j2b j2bVar = this.b;
        if (!j2bVar.c.g.getString("app.night.mode", "app.night.mode.system").equals("app.night.mode")) {
            kp kpVar = j2bVar.c;
            if (kpVar.g.getString("app.night.mode", "app.night.mode.system").equals("app.night.mode.schedule")) {
                l04 l04VarG = l04.g(System.currentTimeMillis(), TimeZone.getDefault());
                x97 x97Var = kpVar.g;
                Integer numValueOf = Integer.valueOf(x97Var.getInt("app.night.mode.start.h", 23));
                Integer numValueOf2 = Integer.valueOf(x97Var.getInt("app.night.mode.start.m", 0));
                x97 x97Var2 = kpVar.g;
                Integer numValueOf3 = Integer.valueOf(x97Var2.getInt("app.night.mode.end.h", 8));
                Integer numValueOf4 = Integer.valueOf(x97Var2.getInt("app.night.mode.end.m", 0));
                l04 l04Var = new l04(l04VarG.a, l04VarG.b, l04VarG.c, numValueOf, numValueOf2, 0, 0);
                l04 l04Var2 = new l04(l04VarG.a, l04VarG.b, l04VarG.c, numValueOf3, numValueOf4, 0, 0);
                if (l04Var.compareTo(l04VarG) < 0) {
                    l04Var = l04Var.l(1);
                }
                if (l04Var2.compareTo(l04VarG) < 0) {
                    l04Var2 = l04Var2.l(1);
                }
                if (l04Var.compareTo(l04Var2) >= 0) {
                    l04Var = l04Var2;
                }
                if (l04VarG.n(1, 2, 3) && l04Var.n(1, 2, 3)) {
                    l04Var.f();
                    int iC = l04Var.c() - 2400001;
                    l04VarG.f();
                    jC = (iC - (l04VarG.c() - 2400001)) * 86400;
                } else {
                    jC = 0;
                }
                long jK = (jC - l04VarG.k()) + l04Var.k();
                udd.q("xce", "createScheduledJobsIfNeed: next time to check: " + l04Var.toString() + " delay: " + jK);
                this.w0 = de.a().c(new pzb(29, this), jK, TimeUnit.SECONDS);
            }
        }
    }

    @Override // defpackage.the
    public final wce t() {
        return c();
    }
}
