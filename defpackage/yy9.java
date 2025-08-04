package defpackage;

import org.apache.http.cookie.ClientCookie;

/* loaded from: classes2.dex */
public final class yy9 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public yy9(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public final f03 a() {
        return (f03) this.b.getValue();
    }

    public final Object b(String str, fp7 fp7Var) {
        long j;
        String str2;
        long jO = ((lqc) a()).o();
        long j2 = ((lqc) a()).g.getLong("user.contactsLastSync", 0L);
        long jE = ((lqc) a()).e("user.presenceLastSync", 0L);
        String name = yy9.class.getName();
        String strT = ez3.T(new Long(jO));
        String strT2 = ez3.T(new Long(j2));
        String strT3 = ez3.T(new Long(jE));
        StringBuilder sbJ = c3d.j("LoginTamTask: chatsLastSync = ", strT, ", contactLastSync = ", strT2, ", presenceLastSync = ");
        sbJ.append(strT3);
        udd.q(name, sbJ.toString());
        t97 t97Var = this.c;
        String strV = ((vqc) ((xzc) t97Var.getValue())).v(uqc.a, null);
        if (((vqc) ((xzc) t97Var.getValue())).g.getInt(ClientCookie.VERSION_ATTR, 1) < 6) {
            ((vqc) ((xzc) t97Var.getValue())).j(6, ClientCookie.VERSION_ATTR);
            j = 0;
            str2 = null;
        } else {
            j = jO;
            str2 = strV;
        }
        return ((sce) this.a.getValue()).e(new io7(str, ((rf4) this.d.getValue()).d(), j, j2, jE, str2, ((lqc) a()).g.getLong("user.callsLastSync", 0L), ((lqc) a()).g.getLong("app.last.login.time", 0L), ((lqc) a()).g.getLong("user.draftsLastSync", -1L)), fp7Var);
    }
}
