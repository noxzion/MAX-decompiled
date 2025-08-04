package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import java.util.Set;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class hr6 {
    public final k54 a;
    public final y76 b;
    public final m54 c;
    public final Context d;
    public final vl4 e;
    public final ai4 f;
    public final k74 g;
    public final h25 h;
    public final kk9 i;
    public final t3e j;
    public final sh4 k;
    public final lk9 l;
    public final bm3 m;
    public final g0b n;
    public final nfc o;
    public final Set p;
    public final qw4 q;
    public final qw4 r;
    public final boolean s;
    public final sh4 t;
    public final b2b u;
    public final di9 v;
    public final boolean w;
    public final zl3 x;
    public final bqc y;

    public hr6(gr6 gr6Var) {
        kk9 kk9Var;
        n06.s();
        jn jnVar = gr6Var.k;
        jnVar.getClass();
        di9 di9Var = new di9();
        jnVar.getClass();
        di9Var.a = jnVar.b;
        di9Var.b = new bqc();
        di9Var.c = (uz3) jnVar.c;
        di9Var.d = (kp0) jnVar.o;
        this.v = di9Var;
        Object systemService = gr6Var.b.getSystemService("activity");
        if (systemService == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.a = new k54((ActivityManager) systemService);
        this.b = new y76(7);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        m54 m54Var = gr6Var.a;
        this.c = m54Var == null ? m54.p() : m54Var;
        Context context = gr6Var.b;
        if (context == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.d = context;
        this.e = gr6Var.c;
        this.g = new k74();
        synchronized (kk9.class) {
            try {
                if (kk9.a == null) {
                    kk9.a = new kk9();
                }
                kk9Var = kk9.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i = kk9Var;
        this.j = ez3.d;
        sh4 sh4Var = gr6Var.e;
        if (sh4Var == null) {
            Context context2 = gr6Var.b;
            n06.s();
            sh4Var = new sh4(new rh4(context2));
        }
        this.k = sh4Var;
        this.l = lk9.g();
        n06.s();
        bm3 bm3Var = gr6Var.f;
        this.m = bm3Var == null ? new wm6() : bm3Var;
        g0b g0bVar = gr6Var.g;
        g0bVar = g0bVar == null ? new g0b(new f0b(new otf())) : g0bVar;
        this.n = g0bVar;
        this.o = new nfc(26);
        Set set = gr6Var.h;
        this.p = set == null ? qw4.a : set;
        qw4 qw4Var = qw4.a;
        this.q = qw4Var;
        this.r = qw4Var;
        this.s = true;
        sh4 sh4Var2 = gr6Var.i;
        this.t = sh4Var2 != null ? sh4Var2 : sh4Var;
        this.u = gr6Var.j;
        int i = g0bVar.a.c.d;
        h25 h25Var = gr6Var.d;
        h25 h25Var2 = h25Var;
        if (h25Var == null) {
            s86 s86Var = new s86();
            s86Var.a = Executors.newFixedThreadPool(2, new zf9("FrescoIoBoundExecutor", 1));
            s86Var.b = Executors.newFixedThreadPool(i, new zf9("FrescoDecodeExecutor", 1));
            s86Var.c = Executors.newFixedThreadPool(i, new zf9("FrescoBackgroundExecutor", 1));
            s86Var.o = Executors.newFixedThreadPool(1, new zf9("FrescoLightWeightBackgroundExecutor", 1));
            s86Var.X = Executors.newScheduledThreadPool(i, new zf9("FrescoBackgroundExecutor", 1));
            h25Var2 = s86Var;
        }
        this.h = h25Var2;
        this.w = true;
        this.x = gr6Var.l;
        this.y = new bqc();
        zl3 zl3Var = new zl3();
        nfc nfcVar = new nfc(14, false);
        nfcVar.b = zl3Var;
        this.f = new ai4(nfcVar, this);
        n06.s();
    }
}
