package defpackage;

import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.logout.a;

/* loaded from: classes.dex */
public final class q49 implements lr2 {
    public final s5a a;
    public final int b = 10;
    public final t97 c;
    public final ju3 d;
    public final ju3 e;
    public final ContextScope f;
    public final r7e g;
    public qod h;

    public q49(s5a s5aVar, pae paeVar, a aVar, t97 t97Var, t97 t97Var2) {
        this.a = s5aVar;
        this.c = t97Var;
        n3a n3aVar = (n3a) paeVar;
        ju3 ju3VarLimitedParallelism = n3aVar.b().limitedParallelism(1, "mini-chats-io");
        this.d = ju3VarLimitedParallelism;
        this.e = n3aVar.a().limitedParallelism(1, "mini-chats-computation");
        ContextScope contextScopeA = n1g.a(ju3VarLimitedParallelism);
        this.f = contextScopeA;
        this.g = new r7e(new zu4(this, t97Var2, 18));
        String name = q49.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "instance created " + this, null);
        }
        xs7.E(contextScopeA, null, null, new i49(aVar, this, null), 3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:11|30|(1:32)(1:33)|48|34|38|(1:40)(1:41)|42|(1:44)|45|15|(2:17|(3:22|(2:24|(1:21))|(1:50)(12:29|30|(0)(0)|48|34|38|(0)(0)|42|(0)|45|15|(2:46|47)(0)))(3:19|(0)|(0)(0)))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f1, code lost:
    
        defpackage.udd.s(r7.getClass().getName(), "fail to decode protospans", r0);
        r0 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:22:0x0097, B:19:0x008f], limit reached: 48 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095 A[PHI: r8
  0x0095: PHI (r8v5 java.lang.Object) = (r8v3 java.lang.Object), (r8v6 java.lang.Object) binds: [B:25:0x00b1, B:20:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b8 -> B:30:0x00bc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.q49 r39, java.util.List r40, kotlin.coroutines.Continuation r41) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q49.a(q49, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
