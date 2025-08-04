package defpackage;

import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public final class zsf implements Runnable {
    public static final String Z = a24.e0("WorkForegroundRunnable");
    public final ku5 X;
    public final bee Y;
    public final b4d a = new b4d();
    public final Context b;
    public final ztf c;
    public final hh7 o;

    public zsf(Context context, ztf ztfVar, hh7 hh7Var, atf atfVar, bee beeVar) {
        this.b = context;
        this.c = ztfVar;
        this.o = hh7Var;
        this.X = atfVar;
        this.Y = beeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.c.q || Build.VERSION.SDK_INT >= 31) {
            this.a.j(null);
            return;
        }
        b4d b4dVar = new b4d();
        duf dufVar = (duf) this.Y;
        ((m30) dufVar.c).execute(new zbe(this, 21, b4dVar));
        b4dVar.c(new q36((Object) this, (Object) b4dVar, false, 25), (m30) dufVar.c);
    }
}
