package defpackage;

import android.content.Context;
import android.content.pm.ShortcutManager;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ydd implements pp7 {
    public static final /* synthetic */ k77[] z0;
    public final t97 X;
    public final t97 Y;
    public final r7e Z;
    public final Context a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final r7e x0;
    public final e3 w0 = hwf.t();
    public final String y0 = ydd.class.getName();

    static {
        hc9 hc9Var = new hc9(ydd.class, "shortcutsJob", "getShortcutsJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        z0 = new k77[]{hc9Var};
    }

    public ydd(Context context, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        this.a = context;
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var4;
        this.X = t97Var6;
        this.Y = t97Var7;
        this.Z = new r7e(new qo1(t97Var5, t97Var3, 4));
        this.x0 = new r7e(new nya(this, 20, t97Var6));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.ydd r7, defpackage.i22 r8, kotlin.coroutines.Continuation r9) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ydd.b(ydd, i22, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.pp7
    public final void a() {
        c();
    }

    public final void c() {
        try {
            Context context = this.a;
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeAllDynamicShortcuts();
            udd.E(context).getClass();
            Iterator it = udd.D(context).iterator();
            if (it.hasNext()) {
                hr1.r(it.next());
                throw null;
            }
        } catch (Throwable th) {
            udd.s(this.y0, "clear: failed", th);
        }
    }

    public final void d() {
        qod qodVarE = xs7.E((ou3) this.Z.getValue(), null, ru3.b, new xdd(this, null), 1);
        this.w0.o1(this, z0[0], qodVarE);
    }
}
