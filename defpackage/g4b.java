package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class g4b {
    public static final /* synthetic */ k77[] d = {new khb(g4b.class, "discardServerDraftUseCase", "getDiscardServerDraftUseCase()Lru/ok/tamtam/draft/DiscardServerDraftUseCase;", 0), wn6.e(m7c.a, g4b.class, "downloadDraftUseCase", "getDownloadDraftUseCase()Lru/ok/tamtam/draft/DownloadDraftUseCase;", 0)};
    public static final String e = g4b.class.getName();
    public final g2b a;
    public final nj4 b;
    public final nj4 c;

    public g4b(g2b g2bVar, nj4 nj4Var, nj4 nj4Var2) {
        this.a = g2bVar;
        this.b = nj4Var;
        this.c = nj4Var2;
    }

    public final void a(pm4 pm4Var, long j) {
        Map map;
        Map map2;
        Map map3;
        Map map4;
        String str = e;
        udd.q(str, "execute: draftsNews=" + pm4Var + ", serverTime=" + j + "ms");
        j2b j2bVar = (j2b) this.a;
        j2bVar.a.k("user.draftsLastSync", Long.valueOf(j));
        if (!j2bVar.b.s()) {
            udd.q(str, "Drafts sync disabled");
            return;
        }
        if (pm4Var == null) {
            return;
        }
        em4 em4Var = pm4Var.a;
        Map map5 = em4Var != null ? em4Var.a : null;
        nj4 nj4Var = this.b;
        k77[] k77VarArr = d;
        if (map5 != null && !map5.isEmpty() && em4Var != null && (map4 = em4Var.a) != null) {
            for (Map.Entry entry : map4.entrySet()) {
                k77 k77Var = k77VarArr[0];
                ((ph4) nj4Var.get()).a(((Number) entry.getValue()).longValue(), (Long) entry.getKey(), null);
            }
        }
        em4 em4Var2 = pm4Var.b;
        Map map6 = em4Var2 != null ? em4Var2.a : null;
        if (map6 != null && !map6.isEmpty() && em4Var2 != null && (map3 = em4Var2.a) != null) {
            for (Map.Entry entry2 : map3.entrySet()) {
                k77 k77Var2 = k77VarArr[0];
                ((ph4) nj4Var.get()).a(((Number) entry2.getValue()).longValue(), null, (Long) entry2.getKey());
            }
        }
        Map map7 = em4Var != null ? em4Var.b : null;
        nj4 nj4Var2 = this.c;
        if (map7 != null && !map7.isEmpty() && em4Var != null && (map2 = em4Var.b) != null) {
            for (Map.Entry entry3 : map2.entrySet()) {
                k77 k77Var3 = k77VarArr[1];
                ((ck4) nj4Var2.get()).a((Long) entry3.getKey(), null, (nzc) entry3.getValue());
            }
        }
        Map map8 = em4Var2 != null ? em4Var2.b : null;
        if (map8 == null || map8.isEmpty() || em4Var2 == null || (map = em4Var2.b) == null) {
            return;
        }
        for (Map.Entry entry4 : map.entrySet()) {
            long jLongValue = ((Number) entry4.getKey()).longValue();
            nzc nzcVar = (nzc) entry4.getValue();
            k77 k77Var4 = k77VarArr[1];
            ((ck4) nj4Var2.get()).a(null, Long.valueOf(jLongValue), nzcVar);
        }
    }
}
