package defpackage;

import android.content.Context;
import android.os.Looper;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes.dex */
public final class q35 {
    public final Context a;
    public z7e b;
    public final p3e c;
    public p3e d;
    public p3e e;
    public p3e f;
    public final p3e g;
    public final e26 h;
    public Looper i;
    public final int j;
    public final k20 k;
    public final int l;
    public final boolean m;
    public final xtc n;
    public final long o;
    public final long p;
    public final long q;
    public final a94 r;
    public long s;
    public final long t;
    public boolean u;
    public boolean v;
    public final String w;

    public q35(Context context) {
        this(context, new o35(context, 0), new o35(context, 1));
    }

    public final n45 a() {
        oyb.k(!this.v);
        this.v = true;
        return new n45(this);
    }

    public q35(Context context, p3e p3eVar, p3e p3eVar2) {
        o35 o35Var = new o35(context, 5);
        d93 d93Var = new d93(4);
        o35 o35Var2 = new o35(context, 7);
        i74 i74Var = new i74(17);
        context.getClass();
        this.a = context;
        this.c = p3eVar;
        this.d = p3eVar2;
        this.e = o35Var;
        this.f = d93Var;
        this.g = o35Var2;
        this.h = i74Var;
        this.i = oze.w();
        this.k = k20.g;
        this.l = 1;
        this.m = true;
        this.n = xtc.c;
        this.o = MultiFileUploader.UPLOAD_NEXT_INTERVAL;
        this.p = 15000L;
        this.q = CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS;
        this.r = new a94(1, oze.S(20L), 0.999f, oze.S(500L));
        this.b = z7e.a;
        this.s = 500L;
        this.t = 2000L;
        this.u = true;
        this.w = "";
        this.j = -1000;
    }
}
