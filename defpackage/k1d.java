package defpackage;

/* loaded from: classes2.dex */
public final class k1d extends c0d {
    public final long b;

    public k1d(long j) {
        this.b = j;
    }

    @Override // defpackage.c0d
    public final void x() {
        t52 t52VarB = b();
        t52VarB.getClass();
        StringBuilder sb = new StringBuilder("storeChatFromCache chatId = ");
        long j = this.b;
        sb.append(j);
        udd.q("t52", sb.toString());
        p62 p62VarZ = t52VarB.z(j);
        if (p62VarZ != null) {
            ((hz3) ((a04) t52VarB.l.get())).b.g(j, p62VarZ.c);
            return;
        }
        udd.s("t52", "storeChatFromCache, chatId = " + j, null);
    }
}
