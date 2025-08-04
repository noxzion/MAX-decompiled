package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class xoa implements moa {
    public final t97 a;
    public final t97 b;
    public final tt0 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final g15 h;
    public volatile long i;
    public volatile boolean j;
    public final HashMap k = new HashMap();

    public xoa(t97 t97Var, t97 t97Var2, tt0 tt0Var, t97 t97Var3, r7e r7eVar, t97 t97Var4, t97 t97Var5, g15 g15Var) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = tt0Var;
        this.d = t97Var3;
        this.e = r7eVar;
        this.f = t97Var4;
        this.g = t97Var5;
        this.h = g15Var;
        tt0Var.d(this);
    }

    @Override // defpackage.moa
    public final void a(ArrayList arrayList) {
        udd.q("xoa", "onPhonebookUpdated");
        c();
    }

    public final void b(List list, Map map, Map map2) {
        udd.p("xoa", "onSyncSuccess: contacts=%s, phones=%s, requested=%s", Integer.valueOf(list.size()), Integer.valueOf(map.size()), Integer.valueOf(map2.size()));
        int size = list.size();
        t97 t97Var = this.f;
        if (size > 0) {
            long jS = ((j2b) ((g2b) this.d.getValue())).a.s();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                uj3 uj3Var = (uj3) it.next();
                if (uj3Var.a == jS) {
                    list.remove(uj3Var);
                    break;
                }
            }
            ((gy9) ((pk) this.b.getValue())).u((List) list.stream().map(new fi3(2)).collect(Collectors.toList()));
            ((di3) t97Var.getValue()).u(list);
        }
        boolean z = false;
        for (String str : map.keySet()) {
            HashMap map3 = this.k;
            Integer num = (Integer) map3.get(str);
            int iIntValue = num != null ? num.intValue() + 1 : 1;
            map3.put(str, Integer.valueOf(iIntValue));
            if (!z && iIntValue >= 10) {
                ((r4a) this.h).c(new HandledException("Contacts sync cycle"), true);
                z = true;
            }
        }
        t97 t97Var2 = this.a;
        oec oecVar = ((hz3) ((a04) t97Var2.getValue())).e;
        ((OneMeRoomDatabase) oecVar.a.m()).q(new sbc(map, 4, oecVar));
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            map2.remove((String) it2.next());
        }
        udd.p("xoa", "markInvalidPhones: invalid phones: %s", Integer.valueOf(map2.size()));
        if (!map2.isEmpty()) {
            oec oecVar2 = ((hz3) ((a04) t97Var2.getValue())).e;
            Set<String> setKeySet = map2.keySet();
            aec aecVar = oecVar2.c().a;
            aecVar.b();
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE phones SET type = ? WHERE type = ? AND phone in (");
            a06.e(sb, setKeySet.size());
            sb.append(")");
            yz5 yz5VarD = aecVar.d(sb.toString());
            yz5VarD.j(1, 2);
            yz5VarD.j(2, 0);
            int i = 3;
            for (String str2 : setKeySet) {
                if (str2 == null) {
                    yz5VarD.W(i);
                } else {
                    yz5VarD.f(i, str2);
                }
                i++;
            }
            aecVar.c();
            try {
                yz5VarD.n();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            oec oecVar3 = ((hz3) ((a04) t97Var2.getValue())).e;
            Long l = (Long) entry.getValue();
            l.longValue();
            oecVar3.getClass();
            ioa ioaVar = (ioa) o23.X(oecVar3.f(Collections.singletonList(l)));
            if (ioaVar != null) {
                arrayList.add(ioaVar);
            }
        }
        Set setY = ((di3) t97Var.getValue()).y(arrayList);
        if (!setY.isEmpty()) {
            ((nae) this.g.getValue()).f(setY);
        }
        this.c.c(new epa());
        ((qmc) this.e.getValue()).c(new woa(this, 0), 1L, TimeUnit.SECONDS);
    }

    public final void c() {
        udd.n("xoa", "sync");
        if (this.j) {
            udd.n("xoa", "sync in progress, return");
        } else {
            this.j = true;
            ((qmc) this.e.getValue()).b(new woa(this, 1));
        }
    }

    public final void d() {
        String str;
        Integer num;
        udd.q("xoa", "syncInternal");
        udd.q("xoa", "select unsynced phones");
        HashMap map = new HashMap();
        dpa dpaVarC = ((hz3) ((a04) this.a.getValue())).e.c();
        dpaVarC.getClass();
        pec pecVarA = pec.a(1, "SELECT * FROM phones WHERE type = ?");
        pecVarA.j(1, 0);
        aec aecVar = dpaVarC.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "phonebook_id");
            int iO3 = gp0.o(cursorO, "contact_id");
            int iO4 = gp0.o(cursorO, "phone");
            int iO5 = gp0.o(cursorO, "server_phone");
            int iO6 = gp0.o(cursorO, "email");
            int iO7 = gp0.o(cursorO, "first_name");
            int iO8 = gp0.o(cursorO, "last_name");
            int iO9 = gp0.o(cursorO, "avatar_path");
            int iO10 = gp0.o(cursorO, "type");
            String str2 = "xoa";
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(new joa(cursorO.getLong(iO), cursorO.getLong(iO2), cursorO.getInt(iO3), cursorO.isNull(iO4) ? null : cursorO.getString(iO4), cursorO.getLong(iO5), cursorO.isNull(iO6) ? null : cursorO.getString(iO6), cursorO.isNull(iO7) ? null : cursorO.getString(iO7), cursorO.isNull(iO8) ? null : cursorO.getString(iO8), cursorO.isNull(iO9) ? null : cursorO.getString(iO9), us8.b(cursorO.getInt(iO10))));
            }
            cursorO.close();
            pecVarA.m();
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(oec.d((joa) it.next()));
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ioa ioaVar = (ioa) it2.next();
                map.put(ioaVar.X, new lm3(ioaVar.w0, ioaVar.x0));
                if (map.size() == 100) {
                    break;
                }
            }
            if (!map.isEmpty()) {
                for (Map.Entry entry : this.k.entrySet()) {
                    if (!map.containsKey(entry.getKey()) || (num = (Integer) entry.getValue()) == null || num.intValue() < 10) {
                        str = str2;
                    } else {
                        str = str2;
                        udd.q(str, "syncInternal: already synced, skip");
                        map.remove(entry.getKey());
                    }
                    str2 = str;
                }
            }
            String str3 = str2;
            udd.p(str3, "syncInternal: unsyncedPhones size=%s", Integer.valueOf(map.size()));
            if (map.size() == 0) {
                this.j = false;
                udd.q(str3, "syncInternal: everything synced, return");
            } else {
                gy9 gy9Var = (gy9) ((pk) this.b.getValue());
                this.i = gy9.v(gy9Var, new q92(((j2b) gy9Var.z()).a.n(), map, 2));
            }
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }

    @a1e
    public void onEvent(k7e k7eVar) {
        udd.n("xoa", "SyncResultEvent");
        ((qmc) this.e.getValue()).b(new hg9(this, 12, k7eVar));
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        if (jh0Var.a == this.i) {
            udd.p("xoa", "BaseErrorEvent :%s", jh0Var);
            this.j = false;
        }
    }
}
