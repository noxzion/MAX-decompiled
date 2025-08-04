package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class m14 {
    public static final /* synthetic */ k77[] j;
    public static final String k;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final ContextScope f;
    public long h;
    public final e3 e = hwf.t();
    public d14 g = d14.f;
    public final AtomicInteger i = new AtomicInteger(0);

    static {
        hc9 hc9Var = new hc9(m14.class, "notifyJob", "getNotifyJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        j = new k77[]{hc9Var};
        k = m14.class.getName();
    }

    public m14(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.f = n1g.a(((n3a) ((pae) t97Var5.getValue())).a().limitedParallelism(1, "notifs"));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.m14 r21, defpackage.d14 r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m14.a(m14, d14, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ed, code lost:
    
        r11.getClass();
        r0 = "failure";
        defpackage.udd.s("DebounceNotificationDispatcher", "failure", r13);
        r12 = null;
        r11 = (defpackage.r4a) ((defpackage.g15) r11.b.getValue());
        r11.c(r13, false);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2, types: [g14, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v3, types: [g14, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v5, types: [r4a] */
    /* JADX WARN: Type inference failed for: r11v9, types: [r4a] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d2 -> B:47:0x00ed). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.d14 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m14.b(d14, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(u16 u16Var) {
        xs7.E(this.f, null, null, new h14(this, u16Var, null), 3);
    }
}
