package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class wd8 extends Service {
    public static final /* synthetic */ int A0 = 0;
    public l18 Y;
    public final fx Z;
    public q18 a;
    public uc8 w0;
    public final rd8 x0;
    public final cd8 y0;
    public final nxc z0;
    public final x3a b = new x3a(18, this);
    public final l18 c = new l18(this, "android.media.session.MediaController", -1, -1, null);
    public final ArrayList o = new ArrayList();
    public final yr X = new yr(0);

    public wd8(cd8 cd8Var) {
        fx fxVar = new fx();
        fxVar.b = this;
        this.Z = fxVar;
        this.x0 = rd8.a(cd8Var.f);
        this.y0 = cd8Var;
        this.z0 = new nxc(cd8Var);
    }

    public final void a(uc8 uc8Var) {
        attachBaseContext(this.y0.f);
        onCreate();
        if (uc8Var == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.w0 != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.w0 = uc8Var;
        q18 q18Var = this.a;
        q18Var.getClass();
        ((wd8) q18Var.d).Z.d(new p36((Object) q18Var, (Object) uc8Var, false, 11));
    }

    public final nu7 b(Bundle bundle) {
        q18 q18Var = this.a;
        q18Var.getClass();
        pd8 pd8VarK = q18Var.K();
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        ic8 ic8Var = new ic8(pd8VarK, 0, 0, this.x0.b(pd8VarK), null, bundle);
        AtomicReference atomicReference = new AtomicReference();
        ga3 ga3Var = new ga3(false, 1);
        oze.W(this.y0.l, new wc3(this, atomicReference, ic8Var, ga3Var, 8));
        try {
            ga3Var.a();
            gc8 gc8Var = (gc8) atomicReference.get();
            gc8Var.getClass();
            this.z0.l(pd8VarK, ic8Var, gc8Var.a, gc8Var.b);
            return am7.c;
        } catch (InterruptedException e) {
            ez3.B("Couldn't get a result from onConnect", e);
            return null;
        }
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        q18 q18Var = this.a;
        q18Var.getClass();
        o18 o18Var = (o18) q18Var.b;
        o18Var.getClass();
        return o18Var.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        q18 q18Var = new q18(this);
        this.a = q18Var;
        q18Var.J();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.Z.b = null;
    }
}
