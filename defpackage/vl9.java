package defpackage;

/* loaded from: classes2.dex */
public final class vl9 {
    public static final /* synthetic */ k77[] d;
    public static final String e;
    public final nj4 a;
    public final nj4 b;
    public final nj4 c;

    static {
        khb khbVar = new khb(vl9.class, "prefs", "getPrefs()Lru/ok/tamtam/Prefs;", 0);
        n7c n7cVar = m7c.a;
        d = new k77[]{khbVar, wn6.e(n7cVar, vl9.class, "discardServerDraftUseCase", "getDiscardServerDraftUseCase()Lru/ok/tamtam/draft/DiscardServerDraftUseCase;", 0), wn6.f(vl9.class, "downloadDraftUseCase", "getDownloadDraftUseCase()Lru/ok/tamtam/draft/DownloadDraftUseCase;", 0, n7cVar)};
        e = vl9.class.getName();
    }

    public vl9(nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3) {
        this.a = nj4Var;
        this.b = nj4Var2;
        this.c = nj4Var3;
    }

    public final g2b a() {
        k77 k77Var = d[0];
        return (g2b) this.a.get();
    }
}
