package defpackage;

import android.database.Cursor;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final /* synthetic */ class w42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t52 b;

    public /* synthetic */ w42(t52 t52Var, int i) {
        this.a = i;
        this.b = t52Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ArrayList arrayList;
        byte[] blob;
        int i;
        switch (this.a) {
            case 0:
                t52 t52Var = this.b;
                if (t52Var.i) {
                    return;
                }
                udd.q("t52", "load 1: start");
                if (t52Var.i) {
                    return;
                }
                ((lne) t52Var.A.get()).getClass();
                lne.a("ChatController.load()");
                long jNanoTime = System.nanoTime();
                bs bsVar = new bs(0);
                ArrayList arrayList2 = new ArrayList();
                nj4 nj4Var = t52Var.A;
                ((lne) nj4Var.get()).getClass();
                lne.a("ChatController.selectChats()");
                xdc xdcVar = ((hz3) ((a04) t52Var.l.get())).b;
                yp2 yp2VarC = xdcVar.c();
                yp2VarC.getClass();
                pec pecVarA = pec.a(0, "SELECT * FROM chats");
                aec aecVar = yp2VarC.a;
                aecVar.b();
                Cursor cursorO = aecVar.o(pecVarA, null);
                try {
                    int iO = gp0.o(cursorO, "id");
                    int iO2 = gp0.o(cursorO, "server_id");
                    int iO3 = gp0.o(cursorO, "data");
                    int iO4 = gp0.o(cursorO, "favourite_index");
                    int iO5 = gp0.o(cursorO, "sort_time");
                    int iO6 = gp0.o(cursorO, "cid");
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        long j = cursorO.getLong(iO);
                        long j2 = cursorO.getLong(iO2);
                        if (cursorO.isNull(iO3)) {
                            i = iO;
                            blob = null;
                        } else {
                            blob = cursorO.getBlob(iO3);
                            i = iO;
                        }
                        arrayList4.add(new o72(j, j2, yp2VarC.a().a(blob), cursorO.getLong(iO4), cursorO.getLong(iO5), cursorO.getLong(iO6)));
                        iO = i;
                    }
                    cursorO.close();
                    pecVarA.m();
                    TreeSet treeSet = new TreeSet(xdc.g);
                    Iterator it = arrayList4.iterator();
                    while (it.hasNext()) {
                        treeSet.add(xdcVar.a((o72) it.next()));
                    }
                    List<p62> listS0 = o23.s0(treeSet);
                    ((lne) nj4Var.get()).getClass();
                    Trace.endSection();
                    ArrayList arrayList5 = new ArrayList();
                    udd.q("t52", "load 2");
                    for (p62 p62Var : listS0) {
                        o62 o62Var = p62Var.c;
                        if (o62Var.b != n62.b || (!(o62Var.r0 == 1 || o62Var.i0) || o62Var.e.containsKey(Long.valueOf(t52Var.J())))) {
                            t52Var.U(p62Var.b, p62Var);
                            bsVar.add(Long.valueOf(p62Var.b));
                            long j3 = p62Var.c.j;
                            if (j3 > 0) {
                                arrayList = arrayList3;
                                arrayList.add(Long.valueOf(j3));
                            } else {
                                arrayList = arrayList3;
                            }
                            arrayList3 = arrayList;
                        } else {
                            arrayList5.add(p62Var);
                        }
                    }
                    ArrayList arrayList6 = arrayList3;
                    udd.q("t52", "load 3");
                    if (!arrayList5.isEmpty()) {
                        t52Var.y.b(new dr1(t52Var, 6, arrayList5));
                    }
                    udd.q("t52", "load 4");
                    ((lne) t52Var.A.get()).getClass();
                    lne.a("ChatController.load().processedChats");
                    yr yrVarL = ((to8) t52Var.s.get()).l(arrayList6);
                    udd.q("t52", "load 5");
                    ur urVar = new ur(bsVar);
                    while (urVar.hasNext()) {
                        p62 p62Var2 = (p62) t52Var.d.get((Long) urVar.next());
                        if (p62Var2 != null) {
                            i22 i22VarG = t52Var.g(p62Var2, (vo8) yrVarL.get(Long.valueOf(p62Var2.c.j)));
                            if (i22VarG.b.f(((j2b) t52Var.n).a.s())) {
                                t52Var.a = i22VarG;
                            }
                        }
                    }
                    udd.q("t52", "load 6");
                    ((lne) t52Var.A.get()).getClass();
                    Trace.endSection();
                    t52Var.i = true;
                    udd.q("t52", "load 7");
                    t52Var.j.b();
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        tn7 tn7Var = tn7.X;
                        Locale locale = Locale.ROOT;
                        fn6Var.d(tn7Var, "t52", "chats loaded to memory cache size: " + bsVar.size() + " by time " + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime) + "ms", null);
                    }
                    t52Var.m.c(new mw2(bsVar, true, true, null, null, 120));
                    ((lne) t52Var.A.get()).getClass();
                    Trace.endSection();
                    udd.q("t52", "load 8: finish");
                    return;
                } catch (Throwable th) {
                    cursorO.close();
                    pecVarA.m();
                    throw th;
                }
            default:
                t52 t52Var2 = this.b;
                t52Var2.f.clear();
                t52Var2.c.clear();
                t52Var2.g.clear();
                t52Var2.d.clear();
                t52Var2.b.clear();
                t52Var2.e.clear();
                t52Var2.h.clear();
                t52Var2.a = null;
                return;
        }
    }
}
