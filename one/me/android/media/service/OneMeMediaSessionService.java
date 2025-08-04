package one.me.android.media.service;

import android.content.Intent;
import android.os.Bundle;
import defpackage.e8c;
import defpackage.fn6;
import defpackage.g44;
import defpackage.hk9;
import defpackage.k94;
import defpackage.kc8;
import defpackage.l38;
import defpackage.mn;
import defpackage.n05;
import defpackage.n1g;
import defpackage.n3a;
import defpackage.n3e;
import defpackage.n45;
import defpackage.oyb;
import defpackage.p6a;
import defpackage.pae;
import defpackage.po5;
import defpackage.q35;
import defpackage.qe8;
import defpackage.sz3;
import defpackage.tn7;
import defpackage.udd;
import defpackage.vd8;
import defpackage.ws6;
import defpackage.x87;
import defpackage.xs7;
import kotlin.Metadata;
import kotlinx.coroutines.internal.ContextScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/android/media/service/OneMeMediaSessionService;", "Lvd8;", "<init>", "()V", "media_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class OneMeMediaSessionService extends vd8 {
    public kc8 w0;
    public ContextScope x0;

    @Override // defpackage.vd8, android.app.Service
    public final void onCreate() {
        kc8 kc8Var;
        int i = 2;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "OneMeMediaSessionService", "onCreate", null);
        }
        super.onCreate();
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, "OneMeMediaSessionService", "createMediaSession", null);
        }
        q35 q35Var = new q35(this);
        qe8 qe8Var = (qe8) l38.a.getAccessor().c(qe8.class);
        oyb.k(!q35Var.v);
        qe8Var.getClass();
        q35Var.d = new k94(i, qe8Var);
        n45 n45VarA = q35Var.a();
        n05 n05Var = new n05();
        g44 g44Var = n45VarA.H0;
        g44Var.getClass();
        g44Var.Y.a(n05Var);
        try {
            Bundle bundle = Bundle.EMPTY;
            po5 po5Var = ws6.b;
            kc8Var = new kc8(this, n45VarA, e8c.X, new hk9(14), bundle, bundle, new mn(4, new sz3(this)));
        } catch (RuntimeException e) {
            udd.s("OneMeMediaSessionService", "Failed to create media session", e);
            n45VarA.release();
            kc8Var = null;
        }
        this.w0 = kc8Var;
        if (kc8Var != null) {
            n3e n3eVarC = x87.c();
            l38 l38Var = l38.a;
            ContextScope contextScopeA = n1g.a(n3eVarC.plus(((n3a) ((pae) l38Var.getAccessor().c(pae.class))).c().getImmediate()));
            this.x0 = contextScopeA;
            xs7.E(contextScopeA, ((n3a) ((pae) l38Var.getAccessor().c(pae.class))).b(), null, new p6a(2, null), 2);
        }
    }

    @Override // defpackage.vd8, android.app.Service
    public final void onDestroy() {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "OneMeMediaSessionService", "onDestroy", null);
        }
        ContextScope contextScope = this.x0;
        if (contextScope != null) {
            n1g.c(contextScope, null);
        }
        this.x0 = null;
        kc8 kc8Var = this.w0;
        if (kc8Var != null) {
            kc8Var.c().release();
            try {
                synchronized (kc8.b) {
                    kc8.c.remove(kc8Var.a.i);
                }
                kc8Var.a.r();
            } catch (Exception unused) {
            }
            this.w0 = null;
        }
        super.onDestroy();
    }

    @Override // defpackage.vd8, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "OneMeMediaSessionService", "onStartCommand, intent=" + intent + ", flags=" + i + ", startId=" + i2, null);
        }
        if (this.w0 != null) {
            super.onStartCommand(intent, i, i2);
            return 1;
        }
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.w0, "OneMeMediaSessionService", "onStartCommand, media session is null, abort service", null);
        }
        stopSelf();
        return 2;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        stopSelf();
    }
}
