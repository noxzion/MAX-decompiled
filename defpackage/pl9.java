package defpackage;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class pl9 {
    public final g2b a;
    public final tt0 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;

    public pl9(g2b g2bVar, tt0 tt0Var, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = g2bVar;
        this.b = tt0Var;
        this.c = t97Var;
        this.d = t97Var2;
        this.e = t97Var3;
    }

    public final void a(ra3 ra3Var, zb9 zb9Var) {
        udd.q("NotifConfigLogic", "onChatsAndFolders: step 1: chats");
        Map map = ra3Var.c;
        bs bsVar = new bs(0);
        if (map != null) {
            bs bsVar2 = new bs(0);
            for (Map.Entry entry : map.entrySet()) {
                long jLongValue = ((Number) entry.getKey()).longValue();
                tn2 tn2Var = (tn2) entry.getValue();
                i22 i22VarY = ((t52) this.c.getValue()).y(jLongValue);
                if (i22VarY == null) {
                    t52 t52Var = (t52) this.c.getValue();
                    t52Var.getClass();
                    y52 y52Var = new y52();
                    y52Var.b = n62.b;
                    y52Var.a = jLongValue;
                    y52Var.l = jLongValue;
                    y52Var.c = m62.o;
                    y52Var.r0 = 2;
                    long jD = ((hz3) ((a04) t52Var.l.get())).b.d(new o62(y52Var));
                    t52Var.U(jD, t52Var.X(jD));
                    i22VarY = t52Var.h0(jD, false);
                }
                long j = i22VarY.a;
                bsVar.add(Long.valueOf(jLongValue));
                if (!zb9Var.d(j)) {
                    t52 t52Var2 = (t52) this.c.getValue();
                    t52Var2.getClass();
                    udd.p("t52", "changeChatConfiguration, chatId = %d, chatSettings = %s", Long.valueOf(j), tn2Var);
                    t52Var2.h(j, false, new zx1(7, tn2Var));
                    bsVar2.add(Long.valueOf(j));
                }
            }
            if (!bsVar2.isEmpty()) {
                this.b.c(new mw2(bsVar2, true, false, null, null, 124));
            }
        }
        udd.q("NotifConfigLogic", "onChatsAndFolders: step 2: folders");
        u72 u72Var = ra3Var.e;
        if (u72Var != null) {
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "NotifConfigLogic", "onChatsAndFolders: step 2: folders not null " + ((v72) this.d.getValue()), null);
            }
            ((b92) ((v72) this.d.getValue())).f(u72Var.b, u72Var.a);
        }
        if (!bsVar.isEmpty()) {
            b92 b92Var = (b92) ((v72) this.d.getValue());
            qod qodVar = b92Var.L0;
            if (qodVar != null) {
                qodVar.cancel((CancellationException) null);
            }
            b92Var.L0 = xs7.E(b92Var.Z, b92Var.Y, null, new x82(b92Var, null), 2);
        }
        udd.q("NotifConfigLogic", "onChatsAndFolders: post config event");
        this.b.c(new wt(2));
    }

    public final void b(ra3 ra3Var, boolean z) {
        udd.q("NotifConfigLogic", "onConfiguration = " + ra3Var);
        udd.q("NotifConfigLogic", "onConfiguration: step 1: hash");
        String str = ra3Var.a;
        g2b g2bVar = this.a;
        if (str != null) {
            ((j2b) g2bVar).b.l("hash", str);
        }
        udd.q("NotifConfigLogic", "onConfiguration: step 2: serverSettings");
        tt0 tt0Var = this.b;
        zzc zzcVar = ra3Var.b;
        if (zzcVar != null) {
            yzc yzcVar = ((j2b) g2bVar).b;
            Map map = zzcVar.b;
            if (map == null) {
                map = iw4.a;
            }
            yzcVar.getClass();
            String strC = ete.c(yzcVar.v(PmsKey.proxy, null));
            PmsKey pmsKey = PmsKey.f93proxydomains;
            hw4 hw4Var = hw4.a;
            List listG = yzcVar.g(pmsKey.name(), hw4Var);
            SharedPreferences.Editor editorEdit = yzcVar.g.edit();
            for (Map.Entry entry : map.entrySet()) {
                f3.h(editorEdit, (String) entry.getKey(), entry.getValue());
            }
            ((te5) editorEdit).apply();
            bs bsVar = yzcVar.h;
            if (strC != null) {
                String strC2 = ete.c(yzcVar.v(PmsKey.proxy, null));
                if (!strC.equals(strC2)) {
                    bsVar.getClass();
                    ur urVar = new ur(bsVar);
                    while (urVar.hasNext()) {
                        ((wzc) urVar.next()).a(strC, strC2);
                    }
                }
            }
            if (map.containsKey("debug-mode")) {
                try {
                    ((jk0) yzcVar.i.getValue()).c(Integer.valueOf(((Number) map.get("debug-mode")).intValue()));
                } catch (Throwable th) {
                    udd.S(yzcVar.e, "could not parse debug mode", th);
                }
            }
            List listG2 = yzcVar.g(PmsKey.f93proxydomains.name(), hw4Var);
            if (!hhd.f(listG, listG2)) {
                bsVar.getClass();
                ur urVar2 = new ur(bsVar);
                while (urVar2.hasNext()) {
                    ((wzc) urVar2.next()).b(listG, listG2);
                }
            }
            Iterator it = yzcVar.m.iterator();
            while (it.hasNext()) {
                ((vzc) it.next()).a();
            }
            if (map.containsKey("react-errors")) {
                yzcVar.j.b();
            }
            tt0Var.c(new kzc());
        }
        udd.q("NotifConfigLogic", "onConfiguration: step 3: user settings");
        gze gzeVar = ra3Var.d;
        if (gzeVar != null) {
            j2b j2bVar = (j2b) g2bVar;
            j2bVar.c.w(gzeVar);
            if (hhd.f(gzeVar.u, Boolean.FALSE)) {
                i03 i03Var = j2bVar.a;
                i03Var.l("app.pin_" + i03Var.s(), null);
            }
            oa3 oa3Var = (oa3) this.e.getValue();
            oa3Var.getClass();
            xs7.E(oa3Var.b, null, null, new na3(oa3Var, null), 3);
        }
        if (z) {
            udd.q("NotifConfigLogic", "onConfiguration: post config event");
            tt0Var.c(new wt(2));
        } else {
            udd.q("NotifConfigLogic", "onConfiguration: step 5: chats settings");
            a(ra3Var, tq7.a);
        }
    }
}
