package defpackage;

import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class wo7 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;

    public wo7(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
    }

    public final void a(uae uaeVar) {
        ((j2b) ((g2b) this.a.getValue())).a.k("user.lastSentLogTime", 0L);
        ((j2b) ((g2b) this.a.getValue())).a.k("user.lastSentCriticalLogTime", 0L);
        udd.t("wo7", "onLoginFail", uaeVar);
        if ("login.blocked".equals(uaeVar.b) || "login.flood".equals(uaeVar.b) || "login.token".equals(uaeVar.b)) {
            ((j2b) ((g2b) this.a.getValue())).a.l("server.loginError", uaeVar.b);
            ((zy9) this.b.getValue()).g(true);
            return;
        }
        if ("session.state".equals(uaeVar.b)) {
            udd.q("wo7", "session state error: " + uaeVar.c + " do nothing");
            return;
        }
        if (uaeVar instanceof lae) {
            if (((zy9) this.b.getValue()).d() && ((h3d) ((f3d) this.d.getValue())).h == 2) {
                ((bp7) this.e.getValue()).r();
                return;
            }
            return;
        }
        if ("proto.state".equals(uaeVar.b)) {
            ((r4a) ((g15) this.c.getValue())).c(new TamErrorException(uaeVar), true);
        }
        ((dce) this.f.getValue()).i();
    }
}
