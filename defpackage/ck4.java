package defpackage;

/* loaded from: classes2.dex */
public final class ck4 {
    public static final /* synthetic */ k77[] h;
    public static final String i;
    public final nj4 a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;
    public final nj4 e;
    public final nj4 f;
    public final nj4 g;

    static {
        khb khbVar = new khb(ck4.class, "chatController", "getChatController()Lru/ok/tamtam/chats/ChatController;", 0);
        n7c n7cVar = m7c.a;
        h = new k77[]{khbVar, wn6.e(n7cVar, ck4.class, "contactController", "getContactController()Lru/ok/tamtam/contacts/ContactController;", 0), wn6.f(ck4.class, "draftSerializer", "getDraftSerializer()Lru/ok/tamtam/draft/DraftSerializer;", 0, n7cVar), wn6.f(ck4.class, "messageController", "getMessageController()Lru/ok/tamtam/messages/MessageController;", 0, n7cVar), wn6.f(ck4.class, "api", "getApi()Lru/ok/tamtam/api/Api;", 0, n7cVar), wn6.f(ck4.class, "tamTamObservables", "getTamTamObservables()Lru/ok/tamtam/rx/TamTamObservables;", 0, n7cVar), wn6.f(ck4.class, "ioNetworkScheduler", "getIoNetworkScheduler()Lio/reactivex/rxjava3/core/Scheduler;", 0, n7cVar)};
        i = ck4.class.getName();
    }

    public ck4(nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3, nj4 nj4Var4, nj4 nj4Var5, nj4 nj4Var6, nj4 nj4Var7) {
        this.a = nj4Var;
        this.b = nj4Var2;
        this.c = nj4Var3;
        this.d = nj4Var4;
        this.e = nj4Var5;
        this.f = nj4Var6;
        this.g = nj4Var7;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2 A[PHI: r8
  0x00e2: PHI (r8v3 java.lang.Long) = (r8v2 java.lang.Long), (r8v1 java.lang.Long) binds: [B:47:0x00f8, B:42:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.Long r13, java.lang.Long r14, defpackage.nzc r15) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck4.a(java.lang.Long, java.lang.Long, nzc):void");
    }

    public final t52 b() {
        k77 k77Var = h[0];
        return (t52) this.a.get();
    }

    public final void c(i22 i22Var, nzc nzcVar) {
        udd.q(i, "Save server draft");
        k77 k77Var = h[2];
        b().k(i22Var.a, nzcVar.g, ((dm4) this.c.get()).b(i22Var.a, nzcVar));
    }
}
