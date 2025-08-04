package defpackage;

/* loaded from: classes2.dex */
public final class ph4 {
    public final t97 a;

    public ph4(t97 t97Var) {
        this.a = t97Var;
    }

    public final void a(long j, Long l, Long l2) {
        udd.q("ph4", "execute: chatId=" + l + ", contactId=" + l2 + ", serverTime=" + j);
        t97 t97Var = this.a;
        i22 i22VarE = (l == null || l.longValue() == 0) ? (l2 == null || l2.longValue() == 0) ? null : ((t52) t97Var.getValue()).E(l2.longValue()) : ((t52) t97Var.getValue()).y(l.longValue());
        if (i22VarE == null) {
            udd.T("ph4", "Chat is null. Ignore", new Object[0]);
            return;
        }
        j4a j4aVar = i22VarE.b.f0;
        if (j4aVar == null) {
            udd.H("ph4", "draft is null, ignore", null);
            return;
        }
        Long lB = j4aVar.b();
        if ((lB != null ? lB.longValue() : 0L) > j) {
            udd.T("ph4", "try to rewrite draft by old, ignore it!", new Object[0]);
        } else {
            udd.q("ph4", "Discard server draft");
            ((t52) t97Var.getValue()).p(i22VarE.a);
        }
    }
}
