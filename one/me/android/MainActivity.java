package one.me.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import com.google.android.gms.common.api.Status;
import com.google.android.play.core.review.ReviewException;
import defpackage.a06;
import defpackage.a5g;
import defpackage.a61;
import defpackage.ah1;
import defpackage.am7;
import defpackage.az1;
import defpackage.bm3;
import defpackage.ck5;
import defpackage.d4b;
import defpackage.d8;
import defpackage.efc;
import defpackage.ep1;
import defpackage.ez3;
import defpackage.f6g;
import defpackage.fca;
import defpackage.fn6;
import defpackage.fu4;
import defpackage.g37;
import defpackage.g4g;
import defpackage.gwf;
import defpackage.hhd;
import defpackage.ik5;
import defpackage.kc9;
import defpackage.lr4;
import defpackage.mj4;
import defpackage.n3g;
import defpackage.n6g;
import defpackage.n8;
import defpackage.nma;
import defpackage.noa;
import defpackage.nob;
import defpackage.nr7;
import defpackage.nya;
import defpackage.o23;
import defpackage.o2a;
import defpackage.ob7;
import defpackage.oma;
import defpackage.or7;
import defpackage.pba;
import defpackage.pf0;
import defpackage.phc;
import defpackage.pr7;
import defpackage.qr7;
import defpackage.r5;
import defpackage.r71;
import defpackage.rf9;
import defpackage.rr3;
import defpackage.rr7;
import defpackage.rrd;
import defpackage.s71;
import defpackage.sgc;
import defpackage.so1;
import defpackage.sr7;
import defpackage.tn7;
import defpackage.tt6;
import defpackage.ty6;
import defpackage.u0g;
import defpackage.udd;
import defpackage.uo7;
import defpackage.urd;
import defpackage.v11;
import defpackage.vba;
import defpackage.vde;
import defpackage.vgc;
import defpackage.voa;
import defpackage.vt6;
import defpackage.w71;
import defpackage.wp1;
import defpackage.wt6;
import defpackage.wx3;
import defpackage.x87;
import defpackage.xhd;
import defpackage.xr7;
import defpackage.xs7;
import defpackage.xt6;
import defpackage.y0f;
import defpackage.ysb;
import defpackage.z9;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.android.root.RootController;
import one.me.main.MainScreen;
import ru.ok.tamtam.logout.a;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lone/me/android/MainActivity;", "Lr5;", "Lefc;", "Ln8;", "<init>", "()V", "smc", "oneme_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class MainActivity extends r5 implements efc, n8 {
    public static final /* synthetic */ int e1 = 0;
    public sgc Y0;
    public final boolean Z0 = true;
    public w71 a1;
    public final fu4 b1;
    public final xr7 c1;
    public g37 d1;

    public MainActivity() {
        o2a o2aVar = o2a.a;
        this.b1 = (fu4) o2aVar.getAccessor().c(fu4.class);
        xr7 xr7Var = (xr7) o2aVar.getAccessor().c(xr7.class);
        this.c1 = xr7Var;
        xr7Var.getClass();
        oma omaVar = oma.MAIN_ACTIVITY_INIT_TO_RENDER;
        xr7Var.e.k(omaVar, new nma(omaVar, SystemClock.elapsedRealtime()));
        xr7Var.h = true;
    }

    @Override // defpackage.r5
    public final String Z() {
        return null;
    }

    @Override // defpackage.r5
    public final void c0(int i, int i2, Intent intent) {
        if (i != 102 || i2 == 0) {
            return;
        }
        ((voa) ((noa) o2a.a.getAccessor().c(noa.class))).c();
        a06.F(this, new fca(new vba(phc.n), d8.u(this, ysb.oneme_contact_saved_snackbar_title), null, new pba(0, 0, 7)));
    }

    @Override // defpackage.r5
    public final void d0() {
    }

    @Override // defpackage.efc
    public final sgc g() {
        sgc sgcVar = this.Y0;
        if (sgcVar != null) {
            return sgcVar;
        }
        return null;
    }

    @Override // defpackage.efc
    /* renamed from: h, reason: from getter */
    public final boolean getZ0() {
        return this.Z0;
    }

    public final void i0() {
        n6g n6gVarN;
        String str;
        ((xt6) o2a.a.getAccessor().c(xt6.class)).getClass();
        wt6 wt6Var = xt6.b;
        if (wt6Var != null) {
            xhd xhdVar = new xhd();
            wt6Var.a = this;
            wt6Var.d = xhdVar;
            Context applicationContext = getApplicationContext();
            if (applicationContext != null) {
                this = applicationContext;
            }
            d4b d4bVar = new d4b(new g4g(this));
            wt6Var.b = d4bVar;
            g4g g4gVar = (g4g) d4bVar.b;
            Object[] objArr = {g4gVar.b};
            mj4 mj4Var = g4g.c;
            mj4Var.b("requestInAppReview (%s)", objArr);
            f6g f6gVar = g4gVar.a;
            if (f6gVar == null) {
                Object[] objArr2 = new Object[0];
                if (Log.isLoggable("PlayCore", 6)) {
                    mj4.d(mj4Var.a, "Play Store app is either not installed or not the official version", objArr2);
                }
                Locale locale = Locale.getDefault();
                HashMap map = u0g.a;
                if (map.containsKey(-1)) {
                    str = ((String) map.get(-1)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) u0g.b.get(-1)) + ")";
                } else {
                    str = "";
                }
                n6gVarN = gwf.n(new ReviewException(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, str), null, null)));
            } else {
                vde vdeVar = new vde();
                f6gVar.a().post(new a5g(f6gVar, vdeVar, vdeVar, new n3g(g4gVar, vdeVar, vdeVar)));
                n6gVarN = vdeVar.a;
            }
            if (n6gVarN != null) {
                n6gVarN.i(new vt6(wt6Var, 0));
            }
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = MainActivity.class.getName();
        fn6 fn6Var = udd.e;
        Continuation continuation = null;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "@deep_link: onCreate: intent.data = " + getIntent().getData(), null);
        }
        this.c1.d(getIntent());
        az1 az1VarB = x87.b(this);
        az1VarB.setId(nob.root);
        urd.B(new pf0(this, continuation, 8), az1VarB);
        getWindow().setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        setContentView(az1VarB);
        lr4.a(this);
        super.onCreate(bundle);
        sgc sgcVarC = bm3.c(this, az1VarB, bundle);
        sgcVarC.e = 1;
        sgcVarC.Q(false);
        this.Y0 = sgcVarC;
        RootController rootControllerT = a06.t(this);
        o2a o2aVar = o2a.a;
        o2aVar.o().g(new nya(this, 11, rootControllerT));
        a06.G(this, null);
        y0f y0fVar = y0f.a;
        y0fVar.b().getClass();
        y0fVar.b().getClass();
        w71 w71Var = (w71) o2aVar.getAccessor().c(w71.class);
        E().a(this, w71Var.C0);
        udd.q("PipAppController", "CallIndicatorAppController attached");
        w71Var.Z = this;
        w71.c().a((s71) w71Var.B0.getValue());
        w71Var.g(true);
        ((ep1) w71Var.a).d((r71) w71Var.A0.getValue());
        w71Var.o.d(w71Var);
        this.a1 = w71Var;
        ez3.N(new ck5(((uo7) o2aVar.getAccessor().c(uo7.class)).stream(), new pr7(this, null), 5), xs7.A(this));
        ez3.N(new ck5(wx3.e(((a) o2aVar.getAccessor().c(a.class)).c(xs7.A(this)), this.a, ob7.o), new qr7(this, null), 5), xs7.A(this));
        ez3.N(new ck5(this.b1.a(), new rr7(this, null), 5), xs7.A(this));
        setIntent(null);
        int i = 3;
        ik5 ik5Var = new ik5(ez3.H(new ik5(new v11(am7.c(o2aVar.n().a.t()), new ik5(rf9.d, 2), new z9(i, continuation, 19), 4), 2), new nr7(this, null)), 18);
        MainScreen.Z.getClass();
        this.d1 = ez3.N(new ck5(new ik5(wx3.e(new v11(ik5Var, MainScreen.x0, new ah1(i, continuation, 2), 4), this.a, ob7.X), 2), new or7(this, null), 5), xs7.A(this));
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        w71 w71Var = this.a1;
        if (w71Var != null) {
            udd.q("PipAppController", "CallIndicatorAppController dettached");
            w71Var.Z = null;
            w71.c().K((s71) w71Var.B0.getValue());
            ((ep1) w71Var.a).G.remove((r71) w71Var.A0.getValue());
            w71Var.o.c(w71Var);
        }
    }

    @Override // defpackage.r5, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        a61 a61Var = (a61) ((w71) o2a.a.getAccessor().c(w71.class)).X.getValue();
        boolean zR = ((ep1) ((so1) a61Var.a.getValue())).r();
        boolean z = keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25);
        if (z && zR) {
            a61Var.a();
        } else {
            udd.q("HandleSilenceMode", "skip handle buttons, isIncoming=" + zR + " isNeededAction=" + z);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String name = MainActivity.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "@deep_link: onNewIntent: intent.data = " + intent.getData(), null);
        }
        this.c1.d(intent);
        super.onNewIntent(intent);
        a06.h(a06.t(this));
        o2a.a.o().g(new nya(this, 10, intent));
        a06.G(this, intent);
        setIntent(null);
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onPause() {
        super.onPause();
        kc9 kc9Var = ty6.a;
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        ((rrd) objArr[(i << 3) + i3]).g = true;
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.e83, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        w71 w71Var;
        Activity activity;
        super.onPictureInPictureModeChanged(z, configuration);
        if (z || (w71Var = this.a1) == null || (activity = w71Var.Z) == null) {
            return;
        }
        udd.q("PipAppController", "hide global pip");
        w71Var.i(false);
        sgc sgcVarC = w71.c();
        vgc vgcVar = (vgc) o23.f0(sgcVarC.e());
        if (!hhd.f(vgcVar != null ? vgcVar.b : null, ":call-pip")) {
            udd.q("PipAppController", "last screen wasn't pip, skip navigation to call.");
        } else if (((ep1) w71Var.a).q() && !wp1.a(sgcVarC)) {
            udd.q("PipAppController", "open active call after pip mode.");
            sr7.c.P1().b(":call-active", null);
        }
        rr3 rr3VarG = sgcVarC.g(":call-pip");
        if (rr3VarG != null) {
            sgcVarC.B(rr3VarG);
            if (sgcVarC.n()) {
                return;
            }
            activity.finish();
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onResume() {
        tt6 tt6VarI;
        super.onResume();
        o2a o2aVar = o2a.a;
        ((xt6) o2aVar.getAccessor().c(xt6.class)).getClass();
        wt6 wt6Var = xt6.b;
        if (wt6Var != null && (tt6VarI = o2aVar.i()) != null) {
            tt6VarI.k = wt6Var.e;
        }
        ty6.a();
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onStart() {
        super.onStart();
        i0();
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onStop() {
        tt6 tt6VarI;
        super.onStop();
        o2a o2aVar = o2a.a;
        ((xt6) o2aVar.getAccessor().c(xt6.class)).getClass();
        if (xt6.b == null || (tt6VarI = o2aVar.i()) == null) {
            return;
        }
        tt6VarI.k = null;
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        w71 w71Var = this.a1;
        if (w71Var != null) {
            w71Var.h();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            ty6.a();
        }
    }
}
