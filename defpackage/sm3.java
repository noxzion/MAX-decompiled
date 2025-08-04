package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public class sm3 extends ol implements qce {
    public final long X;
    public final Object Y;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sm3(int i, long j, long j2, Object obj) {
        super(j);
        this.o = i;
        this.X = j2;
        this.Y = obj;
    }

    private final void v(lbe lbeVar) {
    }

    public void c(lbe lbeVar) {
        switch (this.o) {
            case 0:
                tm3 tm3Var = (tm3) lbeVar;
                if (this.X > 0) {
                    Map map = tm3Var.c;
                    pl plVar = this.c;
                    if (plVar == null) {
                        plVar = null;
                    }
                    map.put(Long.valueOf(((lqc) ((f03) plVar.e.getValue())).s()), m2b.c);
                }
                pl plVar2 = this.c;
                ((q2b) (plVar2 != null ? plVar2 : null).M.getValue()).h(tm3Var.o, fu7.n(tm3Var.c));
                t52 t52VarM = m();
                Map map2 = tm3Var.c;
                t52VarM.getClass();
                udd.q("t52", "invalidateChatsContacts, contactsIds.size() = " + new ArrayList(map2.keySet()).size());
                for (i22 i22Var : t52VarM.D(t52.I)) {
                    ArrayList arrayListI = i22Var.i();
                    ArrayList arrayList = new ArrayList(arrayListI.size());
                    Iterator it = arrayListI.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(Long.valueOf(((tf3) it.next()).n()));
                        } catch (Throwable th) {
                            throw new RuntimeException(th);
                        }
                    }
                    if (!Collections.disjoint(r0, arrayList)) {
                        i22Var.l0((di3) t52VarM.r.get());
                    }
                }
                return;
            case 1:
                c((r89) lbeVar);
                return;
            default:
                return;
        }
    }

    public void d(uae uaeVar) {
        switch (this.o) {
            case 0:
                l().c(new jh0(this.a, uaeVar));
                break;
            case 1:
                pl plVar = this.c;
                if (plVar == null) {
                    plVar = null;
                }
                plVar.b().c(new t89(this.a, uaeVar, this.X, (List) this.Y));
                break;
            default:
                l().c(new jh0(this.a, uaeVar));
                break;
        }
    }

    @Override // defpackage.ol
    public final ibe i() {
        switch (this.o) {
            case 0:
                pn2 pn2Var = new pn2((dfa) null, 9);
                long[] jArr = (long[]) this.Y;
                if (jArr != null) {
                    pn2Var.i("contactIds", jArr);
                }
                long j = this.X;
                if (j > 0) {
                    pn2Var.n(j, "sync");
                }
                return pn2Var;
            case 1:
                return new pn2(this.X, (List) this.Y);
            default:
                long j2 = this.X;
                if (j2 == 0) {
                    return null;
                }
                e00 e00Var = (e00) this.Y;
                String str = e00Var != null ? e00Var.a : null;
                l99 l99Var = new l99(null);
                l99Var.n(j2, ApiProtocol.PARAM_CHAT_ID);
                if (str != null) {
                    l99Var.s("type", str);
                }
                return l99Var;
        }
    }

    /* renamed from: u */
    public void c(r89 r89Var) {
        i22 i22Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ym8 ym8Var : r89Var.o) {
            if (ym8Var.X != ms8.c) {
                arrayList2.add(ym8Var);
                arrayList.add(Long.valueOf(ym8Var.a));
            }
        }
        if (!arrayList2.isEmpty()) {
            pl plVar = this.c;
            if (plVar == null) {
                plVar = null;
            }
            i22 i22VarY = plVar.c().y(r89Var.c);
            if (i22VarY != null) {
                pl plVar2 = this.c;
                if (plVar2 == null) {
                    plVar2 = null;
                }
                to8 to8VarD = plVar2.d();
                List list = r89Var.o;
                pl plVar3 = this.c;
                if (plVar3 == null) {
                    plVar3 = null;
                }
                to8VarD.g(i22VarY.a, ((j2b) ((g2b) plVar3.c.getValue())).a.s(), list);
            }
            i22Var = i22VarY;
        } else {
            i22Var = null;
        }
        pl plVar4 = this.c;
        if (plVar4 == null) {
            plVar4 = null;
        }
        plVar4.b().c(new u89(this.a, this.X, arrayList, r89Var.o, (List) this.Y));
        if (i22Var != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ym8 ym8Var2 = (ym8) it.next();
                pl plVar5 = this.c;
                if (plVar5 == null) {
                    plVar5 = null;
                }
                vo8 vo8VarJ = plVar5.d().j(i22Var.a, ym8Var2.a);
                if (vo8VarJ != null) {
                    pl plVar6 = this.c;
                    if (plVar6 == null) {
                        plVar6 = null;
                    }
                    plVar6.b().c(new ove(i22Var.a, vo8VarJ.b, 0));
                }
            }
        }
        pl plVar7 = this.c;
        o1d.y((luf) (plVar7 != null ? plVar7 : null).g.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm3(long j, long[] jArr, long j2) {
        super(j);
        this.o = 0;
        this.Y = jArr;
        this.X = j2;
    }
}
