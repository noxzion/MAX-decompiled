package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class la6 {
    public final zk X;
    public final Looper Y;
    public final int Z;
    public final Context a;
    public final String b;
    public final qe4 c;
    public final nk o;
    public final fzf w0;
    public final hk9 x0;
    public final qa6 y0;

    public la6(Context context, qe4 qe4Var, GoogleSignInOptions googleSignInOptions, hk9 hk9Var) {
        this(context, qe4Var, googleSignInOptions, new ka6(hk9Var, Looper.getMainLooper()));
    }

    public final b0d a() {
        b0d b0dVar = new b0d(6);
        b0dVar.c = null;
        Set setEmptySet = Collections.emptySet();
        if (((bs) b0dVar.o) == null) {
            b0dVar.o = new bs(0);
        }
        ((bs) b0dVar.o).addAll(setEmptySet);
        Context context = this.a;
        b0dVar.X = context.getClass().getName();
        b0dVar.b = context.getPackageName();
        return b0dVar;
    }

    public final n6g b(ih7 ih7Var, int i) {
        a24.p(ih7Var, "Listener key cannot be null.");
        qa6 qa6Var = this.y0;
        qa6Var.getClass();
        vde vdeVar = new vde();
        qa6Var.e(vdeVar, i, this);
        ozf ozfVar = new ozf(new c0g(ih7Var, vdeVar), qa6Var.x0.get(), this);
        z59 z59Var = qa6Var.B0;
        z59Var.sendMessage(z59Var.obtainMessage(13, ozfVar));
        return vdeVar.a;
    }

    public final n6g c(int i, ms6 ms6Var) {
        vde vdeVar = new vde();
        qa6 qa6Var = this.y0;
        qa6Var.getClass();
        qa6Var.e(vdeVar, ms6Var.b, this);
        ozf ozfVar = new ozf(new d0g(i, ms6Var, vdeVar, this.x0), qa6Var.x0.get(), this);
        z59 z59Var = qa6Var.B0;
        z59Var.sendMessage(z59Var.obtainMessage(4, ozfVar));
        return vdeVar.a;
    }

    public la6(Context context, qe4 qe4Var, nk nkVar, ka6 ka6Var) {
        a24.p(context, "Null context is not permitted.");
        a24.p(qe4Var, "Api must not be null.");
        a24.p(ka6Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        a24.p(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.b = attributionTag;
        this.c = qe4Var;
        this.o = nkVar;
        this.Y = ka6Var.b;
        this.X = new zk(qe4Var, nkVar, attributionTag);
        this.w0 = new fzf(this);
        qa6 qa6VarF = qa6.f(applicationContext);
        this.y0 = qa6VarF;
        this.Z = qa6VarF.w0.getAndIncrement();
        this.x0 = ka6Var.a;
        z59 z59Var = qa6VarF.B0;
        z59Var.sendMessage(z59Var.obtainMessage(7, this));
    }
}
