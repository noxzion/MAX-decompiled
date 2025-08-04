package defpackage;

import android.content.Intent;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class xr7 {
    public final pae a;
    public final t97 b;
    public final t97 c;
    public final ContextScope d;
    public final jc9 e;
    public final LinkedHashMap f;
    public long g;
    public boolean h;
    public boolean i;

    public xr7(t97 t97Var, t97 t97Var2, pae paeVar) {
        this.a = paeVar;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = n1g.a(((n3a) paeVar).b());
        long[] jArr = llc.a;
        this.e = new jc9();
        this.f = new LinkedHashMap();
        this.g = -1L;
        this.h = true;
    }

    public final void a(List list) {
        oma omaVar = oma.CHAT_INIT_TO_RENDER;
        jc9 jc9Var = this.e;
        nma nmaVar = (nma) jc9Var.f(omaVar);
        if (nmaVar == null || nmaVar.e != -1) {
            return;
        }
        nma nmaVar2 = (nma) jc9Var.f(omaVar);
        if (nmaVar2 != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            nmaVar2.e = jElapsedRealtime - nmaVar2.b;
            nmaVar2.h = list;
            f(jElapsedRealtime);
        }
        if (!this.i) {
            this.g = ((i03) ((f03) this.b.getValue())).D();
        }
        ((uma) this.c.getValue()).d(1, 0);
    }

    public final void b(List list) {
        oma omaVar = oma.CHATS_INIT_TO_RENDER;
        jc9 jc9Var = this.e;
        nma nmaVar = (nma) jc9Var.f(omaVar);
        if (nmaVar == null || nmaVar.e != -1) {
            return;
        }
        nma nmaVar2 = (nma) jc9Var.f(omaVar);
        if (nmaVar2 != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            nmaVar2.e = jElapsedRealtime - nmaVar2.b;
            nmaVar2.h = list;
            nma nmaVar3 = (nma) jc9Var.f(oma.FOLDERS_INIT_TO_RENDER);
            if (nmaVar3 == null || nmaVar3.e != -1) {
                f(jElapsedRealtime);
            }
        }
        ((uma) this.c.getValue()).e(1, 0);
    }

    public final qma c(lma lmaVar) {
        lg7 lg7VarA;
        nma nmaVar;
        oma omaVar = oma.MAIN_ACTIVITY_INIT_TO_RENDER;
        jc9 jc9Var = this.e;
        nma nmaVar2 = (nma) jc9Var.f(omaVar);
        long j = 0;
        if (nmaVar2 != null) {
            if (!this.h) {
                nmaVar2 = null;
            }
            if (nmaVar2 != null) {
                nmaVar2.f = 0L;
                j = 1;
            }
        }
        oma omaVar2 = oma.FOLDERS_INIT_TO_RENDER;
        nma nmaVar3 = (nma) jc9Var.f(omaVar2);
        lma lmaVar2 = lma.EVENT_OPEN_CHATS;
        long j2 = -1;
        if (nmaVar3 != null) {
            if (lmaVar != lmaVar2) {
                nmaVar3 = null;
            }
            if (nmaVar3 != null) {
                nmaVar3.f = j;
                j++;
                if (this.h) {
                    nma nmaVar4 = (nma) jc9Var.f(omaVar);
                    nmaVar3.g = nmaVar4 != null ? nmaVar4.f : -1L;
                }
            }
        }
        oma omaVar3 = oma.CHATS_INIT_TO_RENDER;
        nma nmaVar5 = (nma) jc9Var.f(omaVar3);
        if (nmaVar5 != null) {
            if (lmaVar != lmaVar2) {
                nmaVar5 = null;
            }
            if (nmaVar5 != null) {
                nmaVar5.f = j;
                j++;
                if (this.h) {
                    nma nmaVar6 = (nma) jc9Var.f(omaVar);
                    nmaVar5.g = nmaVar6 != null ? nmaVar6.f : -1L;
                }
            }
        }
        oma omaVar4 = oma.CHAT_INIT_TO_RENDER;
        nma nmaVar7 = (nma) jc9Var.f(omaVar4);
        if (nmaVar7 != null) {
            if (lmaVar != lma.EVENT_OPEN_CHAT) {
                nmaVar7 = null;
            }
            if (nmaVar7 != null) {
                nmaVar7.f = j;
                if (this.h) {
                    nma nmaVar8 = (nma) jc9Var.f(omaVar);
                    nmaVar7.g = nmaVar8 != null ? nmaVar8.f : -1L;
                }
            }
        }
        int iOrdinal = lmaVar.ordinal();
        if (iOrdinal == 1) {
            lg7 lg7VarC = hwf.c();
            if (!this.h) {
                return null;
            }
            nma nmaVar9 = (nma) jc9Var.f(omaVar);
            if (nmaVar9 != null) {
                j2 = nmaVar9.e;
                lg7VarC.add(nmaVar9);
            }
            nma nmaVar10 = (nma) jc9Var.f(omaVar2);
            if (nmaVar10 != null) {
                lg7VarC.add(nmaVar10);
            }
            nma nmaVar11 = (nma) jc9Var.f(omaVar3);
            if (nmaVar11 != null) {
                lg7VarC.add(nmaVar11);
            }
            lg7VarA = hwf.a(lg7VarC);
        } else {
            if (iOrdinal != 2) {
                return null;
            }
            lg7 lg7VarC2 = hwf.c();
            if (this.h && (nmaVar = (nma) jc9Var.f(omaVar)) != null) {
                j2 = nmaVar.e;
                lg7VarC2.add(nmaVar);
            }
            nma nmaVar12 = (nma) jc9Var.f(omaVar4);
            if (nmaVar12 == null) {
                return null;
            }
            if (!this.h) {
                j2 = nmaVar12.e;
            }
            lg7VarC2.add(nmaVar12);
            lg7VarA = hwf.a(lg7VarC2);
        }
        this.h = false;
        return new qma(j2, lg7VarA);
    }

    public final void d(Intent intent) {
        int iHashCode;
        String action = intent.getAction();
        this.i = action == null || ((iHashCode = action.hashCode()) == -1173447682 ? !action.equals("android.intent.action.MAIN") : !(iHashCode == -1173264947 ? action.equals("android.intent.action.SEND") : iHashCode == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE")));
    }

    public final void e(lma lmaVar, List list) {
        g37 g37Var = (g37) this.f.remove(lmaVar);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.e.i(((nma) it.next()).a);
        }
        this.i = false;
    }

    public final void f(long j) {
        nma nmaVar = (nma) this.e.f(oma.MAIN_ACTIVITY_INIT_TO_RENDER);
        if (nmaVar != null) {
            if (nmaVar.e != -1) {
                nmaVar = null;
            }
            if (nmaVar != null) {
                nmaVar.e = j - nmaVar.b;
            }
        }
    }
}
