package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class i2d extends ol implements qce {
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i2d(long j, int i) {
        super(j);
        this.o = i;
    }

    private final void u(uae uaeVar) {
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        switch (this.o) {
            case 0:
                k2d k2dVar = (k2d) lbeVar;
                ((j2b) r()).b.k("app-update-type", Long.valueOf(k2dVar.X));
                if (k2dVar.X != 1) {
                    if (k2dVar.c != null) {
                        yzc yzcVar = ((j2b) r()).b;
                        String str = k2dVar.c;
                        yzcVar.getClass();
                        String strC = ete.c(str);
                        PmsKey pmsKey = PmsKey.proxy;
                        String strC2 = ete.c(yzcVar.v(pmsKey, null));
                        if (!hhd.f(strC, strC2)) {
                            yzcVar.l(pmsKey.name(), strC);
                            bs bsVar = yzcVar.h;
                            bsVar.getClass();
                            ur urVar = new ur(bsVar);
                            while (urVar.hasNext()) {
                                ((wzc) urVar.next()).a(strC2, strC);
                            }
                        }
                    }
                    if (k2dVar.o != null) {
                        ((j2b) r()).a.l("app.location.country.code", k2dVar.o);
                    }
                    yzc yzcVar2 = ((j2b) r()).b;
                    List listEmptyList = k2dVar.Y == null ? Collections.emptyList() : new ArrayList(k2dVar.Y);
                    yzcVar2.getClass();
                    PmsKey pmsKey2 = PmsKey.f93proxydomains;
                    List listG = yzcVar2.g(pmsKey2.name(), hw4.a);
                    if (!hhd.f(listG, listEmptyList)) {
                        SharedPreferences.Editor editorEdit = yzcVar2.g.edit();
                        f3.h(editorEdit, pmsKey2.name(), listEmptyList);
                        ((te5) editorEdit).apply();
                        bs bsVar2 = yzcVar2.h;
                        bsVar2.getClass();
                        ur urVar2 = new ur(bsVar2);
                        while (urVar2.hasNext()) {
                            ((wzc) urVar2.next()).b(listG, listEmptyList);
                        }
                    }
                    l().c(new wt(this.a, 11));
                    String strF = k().f();
                    if (strF != null && strF.length() != 0 && !k().e()) {
                        pl plVar = this.c;
                        ((bp7) (plVar != null ? plVar : null).j.getValue()).r();
                        break;
                    }
                } else {
                    pl plVar2 = this.c;
                    if (plVar2 == null) {
                        plVar2 = null;
                    }
                    h0a h0aVar = (h0a) plVar2.i.getValue();
                    h0aVar.d.getClass();
                    ((i03) h0aVar.b).l("version.force.update.received", "25.7.2");
                    pl plVar3 = this.c;
                    ((h0a) (plVar3 != null ? plVar3 : null).i.getValue()).b();
                    break;
                }
                break;
            default:
                l().c(new t3d(this.a, ((s3d) lbeVar).c));
                break;
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        switch (this.o) {
            case 0:
                pl plVar = this.c;
                if (plVar == null) {
                    plVar = null;
                }
                l2d l2dVar = (l2d) plVar.h.getValue();
                l2dVar.getClass();
                String str = l2d.f;
                udd.q(str, "onSessionInitFail, error = " + uaeVar);
                if (!"session.state".equals(uaeVar.b)) {
                    if (!(uaeVar instanceof lae)) {
                        if ("proto.state".equals(uaeVar.b)) {
                            k77 k77Var = l2d.e[0];
                            ((r4a) ((g15) l2dVar.a.get())).c(new TamErrorException(uaeVar), true);
                        }
                        k77 k77Var2 = l2d.e[3];
                        ((dce) l2dVar.d.get()).i();
                        break;
                    } else {
                        k77[] k77VarArr = l2d.e;
                        k77 k77Var3 = k77VarArr[1];
                        if (((h3d) ((f3d) l2dVar.b.get())).h == 2) {
                            k77 k77Var4 = k77VarArr[2];
                            gy9 gy9Var = (gy9) ((pk) l2dVar.c.get());
                            gy9.v(gy9Var, new i2d(((j2b) gy9Var.z()).a.n(), 0));
                            break;
                        }
                    }
                } else {
                    udd.q(str, "session state error: " + uaeVar.c + " do nothing");
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ol
    public final ibe i() {
        switch (this.o) {
            case 0:
                pl plVar = this.c;
                if (plVar == null) {
                    plVar = null;
                }
                uye uyeVarH = ((rf4) plVar.b.getValue()).h();
                pl plVar2 = this.c;
                if (plVar2 == null) {
                    plVar2 = null;
                }
                String strA = ((rf4) plVar2.b.getValue()).a();
                long jD = ((j2b) r()).a.D();
                pl plVar3 = this.c;
                if (plVar3 == null) {
                    plVar3 = null;
                }
                String str = (String) ((tf4) ((rf4) plVar3.b.getValue())).l.get();
                j2d j2dVar = new j2d(null);
                HashMap map = new HashMap();
                map.put("deviceType", uyeVarH.a);
                map.put("pushDeviceType", m4b.c(uyeVarH.j));
                map.put("appVersion", uyeVarH.b);
                map.put("buildNumber", Integer.valueOf(uyeVarH.c));
                String str2 = uyeVarH.d;
                if (str2 != null && str2.length() != 0) {
                    map.put("appKey", str2);
                }
                map.put("osVersion", uyeVarH.e);
                map.put("locale", uyeVarH.f);
                map.put("deviceLocale", uyeVarH.g);
                map.put("deviceName", uyeVarH.h);
                map.put("screen", uyeVarH.i);
                map.put("timezone", uyeVarH.k.getID());
                j2dVar.p("userAgent", map);
                j2dVar.s("deviceId", strA);
                j2dVar.n(jD, "clientSessionId");
                if (r1g.q(str)) {
                    j2dVar.s("mt_instanceid", str);
                }
                return j2dVar;
            default:
                return new bm9((dfa) null, 9);
        }
    }
}
