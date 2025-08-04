package defpackage;

import android.net.Uri;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class kbd {
    public final bd a;
    public final tt0 b;
    public final lk9 c;
    public final g15 d;
    public final luf e;

    public kbd(bd bdVar, tt0 tt0Var, lk9 lk9Var, g15 g15Var, luf lufVar) {
        this.a = bdVar;
        this.b = tt0Var;
        this.c = lk9Var;
        this.d = g15Var;
        this.e = lufVar;
    }

    public final ArrayList a(int i, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (uri == null || r1g.p(uri.toString())) {
                udd.s("kbd", "Failed to send media, uri is empty or null", null);
            } else {
                if (i == 7) {
                    this.a.g("ACTION_FILE_SEND", "share");
                }
                ugd ugdVar = new ugd(i, uri.toString());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(ugdVar);
                c1d c1dVar = new c1d(0L, arrayList2);
                c1dVar.o = true;
                c1dVar.m = str;
                c1dVar.n = null;
                arrayList.add(c1dVar);
            }
        }
        return arrayList;
    }

    public final void b(b9 b9Var, List list, String str, List list2) {
        List listEmptyList;
        udd.q("kbd", "share");
        if (b9Var == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = b9Var.b;
        hw4 hw4Var = hw4.a;
        if (i == 0 && !r1g.p((String) b9Var.c)) {
            arrayList.add(new h1d(0L, ((String) b9Var.c).trim(), true, hw4Var));
        }
        if (((ArrayList) b9Var.o) != null) {
            if (b9Var.E()) {
                arrayList.addAll(a(1, (String) b9Var.c, (ArrayList) b9Var.o));
            } else {
                if (!r1g.p((String) b9Var.c)) {
                    arrayList.add(new h1d(0L, ((String) b9Var.c).trim(), true, hw4Var));
                }
                arrayList.addAll(a(1, null, (ArrayList) b9Var.o));
            }
        }
        if (((ArrayList) b9Var.X) != null) {
            if (b9Var.E()) {
                arrayList.addAll(a(3, (String) b9Var.c, (ArrayList) b9Var.X));
            } else {
                if (!r1g.p((String) b9Var.c)) {
                    arrayList.add(new h1d(0L, ((String) b9Var.c).trim(), true, hw4Var));
                }
                arrayList.addAll(a(3, null, (ArrayList) b9Var.X));
            }
        }
        if (((ArrayList) b9Var.Y) != null) {
            if (!r1g.p((String) b9Var.c)) {
                arrayList.add(new h1d(0L, ((String) b9Var.c).trim(), true, hw4Var));
            }
            arrayList.addAll(a(7, null, (ArrayList) b9Var.Y));
        }
        if (!r1g.p((String) b9Var.Z)) {
            String str2 = (String) b9Var.Z;
            if (r1g.p(str2)) {
                listEmptyList = Collections.emptyList();
            } else {
                v0d v0dVar = new v0d(0L);
                v0dVar.l = str2;
                listEmptyList = Collections.singletonList(v0dVar);
            }
            arrayList.addAll(listEmptyList);
        }
        if (str != null) {
            String strTrim = str.trim();
            if (!arrayList.isEmpty() && !r1g.p(strTrim)) {
                arrayList.add(0, new h1d(0L, strTrim, true, list2 == null ? hw4Var : list2));
            }
        }
        udd.p("kbd", "share: queue size = %d; chats count = %d", Integer.valueOf(arrayList.size()), Integer.valueOf(list.size()));
        if (arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Long) it.next()).getClass();
                this.b.c(new oxc("file.local.unknown.error"));
            }
            ((r4a) this.d).c(new HandledException("Try to share empty queue. Description = %s chats size = %d, shareData = %s", str, Integer.valueOf(list.size()), b9Var), true);
            return;
        }
        this.c.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayDeque.add(((e1d) it2.next()).a());
        }
        udd.p("lk9", "tasks size = %d", Integer.valueOf(arrayDeque.size()));
        for (int i2 = 0; i2 < list.size(); i2++) {
            g0d g0dVar = new g0d(((Long) list.get(i2)).longValue(), new ArrayDeque(arrayDeque), 2);
            g0dVar.h = null;
            this.e.a(new g1d(g0dVar));
        }
    }
}
