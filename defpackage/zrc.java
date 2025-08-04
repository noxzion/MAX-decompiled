package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes2.dex */
public final class zrc implements csc {
    public final t52 a;
    public final di3 b;
    public final gsc c;
    public final boolean d;
    public final csc e;
    public final csc f;

    public zrc(t52 t52Var, di3 di3Var, gsc gscVar, boolean z, asc ascVar, bsc bscVar) {
        this.a = t52Var;
        this.b = di3Var;
        this.c = gscVar;
        this.d = z;
        this.e = ascVar;
        this.f = bscVar;
    }

    @Override // defpackage.csc
    public final List a(String str) {
        ArrayList arrayList = new ArrayList();
        csc cscVar = this.f;
        if (cscVar != null) {
            arrayList.addAll(cscVar.a(str));
        }
        try {
            zb9 zb9Var = new zb9((Object) null);
            zb9 zb9Var2 = new zb9((Object) null);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            c(str, zb9Var, zb9Var2, arrayList2, arrayList3);
            ArrayList arrayListB = b(str, this.d, zb9Var, zb9Var2);
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayListB);
            if (arrayList.size() > 1) {
                t23.J(arrayList, new gu6(12));
            }
            arrayList.addAll(arrayList3);
        } catch (Throwable th) {
            udd.s("Fts", "failure to search", th);
        }
        if (arrayList.isEmpty()) {
            try {
                arrayList.addAll(this.e.a(str));
            } catch (Throwable th2) {
                udd.s("Fts", "failure to search by fallback strategy", th2);
            }
        }
        return arrayList;
    }

    public final ArrayList b(String str, boolean z, zb9 zb9Var, zb9 zb9Var2) {
        n16 n16VarE;
        pec pecVarA;
        Cursor cursorO;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        t52 t52Var = this.a;
        xdc xdcVar = ((hz3) ((a04) t52Var.l.get())).b;
        xdcVar.getClass();
        boolean zC0 = h0e.c0(str);
        List listS0 = hw4.a;
        if (!zC0 && (n16VarE = o16.e(str)) != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            m16 m16Var = n16VarE.a;
            m16 m16Var2 = m16Var.c;
            String str2 = m16Var.a;
            String str3 = m16Var.b;
            if (m16Var2 != null) {
                yp2 yp2VarC = xdcVar.c();
                m16 m16Var3 = m16Var.c;
                String str4 = m16Var3.a;
                yp2VarC.getClass();
                pecVarA = pec.a(4, "SELECT docid FROM chat_title WHERE originalTitle MATCH ? OR normalizedTitle MATCH ? OR normalizedTitleWithoutEmoji MATCH ? OR originalTitleWithoutEmoji MATCH ? || '*' ORDER BY sortTime DESC ");
                if (str3 == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str3);
                }
                if (str2 == null) {
                    pecVarA.W(2);
                } else {
                    pecVarA.f(2, str2);
                }
                if (str4 == null) {
                    pecVarA.W(3);
                } else {
                    pecVarA.f(3, str4);
                }
                String str5 = m16Var3.b;
                if (str5 == null) {
                    pecVarA.W(4);
                } else {
                    pecVarA.f(4, str5);
                }
                aec aecVar = yp2VarC.a;
                aecVar.b();
                cursorO = aecVar.o(pecVarA, null);
                try {
                    arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                    }
                    cursorO.close();
                    pecVarA.m();
                } finally {
                }
            } else {
                yp2 yp2VarC2 = xdcVar.c();
                yp2VarC2.getClass();
                pecVarA = pec.a(2, "SELECT docid FROM chat_title WHERE originalTitle MATCH ? OR normalizedTitle MATCH ? || '*' ORDER BY sortTime DESC ");
                if (str3 == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str3);
                }
                if (str2 == null) {
                    pecVarA.W(2);
                } else {
                    pecVarA.f(2, str2);
                }
                aec aecVar2 = yp2VarC2.a;
                aecVar2.b();
                cursorO = aecVar2.o(pecVarA, null);
                try {
                    ArrayList arrayList4 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList4.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                    }
                    cursorO.close();
                    pecVarA.m();
                    arrayList = arrayList4;
                } finally {
                }
            }
            linkedHashSet.addAll(arrayList);
            m16 m16Var4 = n16VarE.b;
            m16 m16Var5 = m16Var4.c;
            String str6 = m16Var4.a;
            String str7 = m16Var4.b;
            if (m16Var5 != null) {
                yp2 yp2VarC3 = xdcVar.c();
                m16 m16Var6 = m16Var4.c;
                String str8 = m16Var6.a;
                yp2VarC3.getClass();
                pecVarA = pec.a(4, "SELECT docid FROM chat_title WHERE originalTitle LIKE ? OR normalizedTitle LIKE ? OR normalizedTitleWithoutEmoji LIKE ? OR originalTitleWithoutEmoji LIKE ? ORDER BY sortTime DESC ");
                if (str7 == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str7);
                }
                if (str6 == null) {
                    pecVarA.W(2);
                } else {
                    pecVarA.f(2, str6);
                }
                if (str8 == null) {
                    pecVarA.W(3);
                } else {
                    pecVarA.f(3, str8);
                }
                String str9 = m16Var6.b;
                if (str9 == null) {
                    pecVarA.W(4);
                } else {
                    pecVarA.f(4, str9);
                }
                aec aecVar3 = yp2VarC3.a;
                aecVar3.b();
                cursorO = aecVar3.o(pecVarA, null);
                try {
                    arrayList2 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList2.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                    }
                } finally {
                }
            } else {
                yp2 yp2VarC4 = xdcVar.c();
                yp2VarC4.getClass();
                pecVarA = pec.a(2, "SELECT docid FROM chat_title WHERE originalTitle LIKE ? OR normalizedTitle LIKE ? ORDER BY sortTime DESC ");
                if (str7 == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str7);
                }
                if (str6 == null) {
                    pecVarA.W(2);
                } else {
                    pecVarA.f(2, str6);
                }
                aec aecVar4 = yp2VarC4.a;
                aecVar4.b();
                cursorO = aecVar4.o(pecVarA, null);
                try {
                    arrayList2 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList2.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                    }
                } finally {
                }
            }
            linkedHashSet.addAll(arrayList2);
            listS0 = o23.s0(linkedHashSet);
        }
        if (!ek8.J(listS0)) {
            EnumSet enumSet = z ? t52.M : t52.L;
            Iterator it = listS0.iterator();
            while (it.hasNext()) {
                i22 i22VarB = t52Var.B(((Long) it.next()).longValue());
                if (i22VarB != null && t52.m(i22VarB, enumSet, z, ((j2b) t52Var.n).e)) {
                    try {
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (i22VarB.A()) {
                        try {
                            if (!zb9Var2.d(i22VarB.a)) {
                                tf3 tf3VarK = i22VarB.k();
                                gsc gscVar = this.c;
                                if (tf3VarK != null) {
                                    try {
                                        if (!zb9Var.d(tf3VarK.n())) {
                                            arrayList3.add(gscVar.a(i22VarB, str));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        udd.s("t52", "iterateChatsByQuery fail", th);
                                    }
                                }
                                arrayList3.add(gscVar.a(i22VarB, str));
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                }
            }
        }
        if (arrayList3.size() > 1) {
            t23.J(arrayList3, new gu6(11));
        }
        return arrayList3;
    }

    public final void c(String str, zb9 zb9Var, zb9 zb9Var2, ArrayList arrayList, ArrayList arrayList2) {
        i22 i22VarE;
        gsc gscVar;
        n16 n16VarE;
        pec pecVarA;
        Cursor cursorO;
        ArrayList arrayList3;
        ArrayList arrayList4;
        di3 di3Var = this.b;
        ydc ydcVar = ((hz3) ((a04) di3Var.f.get())).d;
        ydcVar.getClass();
        boolean zC0 = h0e.c0(str);
        List listS0 = hw4.a;
        if (!zC0 && (n16VarE = o16.e(str)) != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            m16 m16Var = n16VarE.a;
            m16 m16Var2 = m16Var.c;
            String str2 = m16Var.a;
            String str3 = m16Var.b;
            if (m16Var2 != null) {
                do3 do3VarX = ydcVar.x();
                m16 m16Var3 = m16Var.c;
                String str4 = m16Var3.a;
                do3VarX.getClass();
                pecVarA = pec.a(5, "SELECT docid FROM contact_title WHERE (allOriginalTitles MATCH ? OR allNormalizedTitles MATCH ? OR link MATCH ? OR allNormalizedTitlesWithoutEmoji MATCH ? OR allOriginalTitlesWithoutEmoji MATCH ? || '*')");
                if (str3 == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str3);
                }
                if (str2 == null) {
                    pecVarA.W(2);
                } else {
                    pecVarA.f(2, str2);
                }
                if (str2 == null) {
                    pecVarA.W(3);
                } else {
                    pecVarA.f(3, str2);
                }
                if (str4 == null) {
                    pecVarA.W(4);
                } else {
                    pecVarA.f(4, str4);
                }
                String str5 = m16Var3.b;
                if (str5 == null) {
                    pecVarA.W(5);
                } else {
                    pecVarA.f(5, str5);
                }
                aec aecVar = do3VarX.a;
                aecVar.b();
                cursorO = aecVar.o(pecVarA, null);
                try {
                    arrayList3 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList3.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                    }
                    cursorO.close();
                    pecVarA.m();
                } finally {
                }
            } else {
                do3 do3VarX2 = ydcVar.x();
                do3VarX2.getClass();
                pecVarA = pec.a(3, "SELECT docid FROM contact_title WHERE allOriginalTitles MATCH ? OR allNormalizedTitles MATCH ? OR link MATCH ?");
                if (str3 == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str3);
                }
                if (str2 == null) {
                    pecVarA.W(2);
                } else {
                    pecVarA.f(2, str2);
                }
                if (str2 == null) {
                    pecVarA.W(3);
                } else {
                    pecVarA.f(3, str2);
                }
                aec aecVar2 = do3VarX2.a;
                aecVar2.b();
                cursorO = aecVar2.o(pecVarA, null);
                try {
                    arrayList3 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList3.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                    }
                    cursorO.close();
                    pecVarA.m();
                } finally {
                }
            }
            linkedHashSet.addAll(arrayList3);
            m16 m16Var4 = n16VarE.b;
            m16 m16Var5 = m16Var4.c;
            String str6 = m16Var4.a;
            String str7 = m16Var4.b;
            if (m16Var5 != null) {
                do3 do3VarX3 = ydcVar.x();
                m16 m16Var6 = m16Var4.c;
                String str8 = m16Var6.a;
                do3VarX3.getClass();
                pecVarA = pec.a(5, "SELECT docid FROM contact_title WHERE (allOriginalTitles LIKE ? OR allNormalizedTitles LIKE ? OR link LIKE ? OR allNormalizedTitlesWithoutEmoji LIKE ? OR allOriginalTitlesWithoutEmoji LIKE ?)");
                if (str7 == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str7);
                }
                if (str6 == null) {
                    pecVarA.W(2);
                } else {
                    pecVarA.f(2, str6);
                }
                if (str6 == null) {
                    pecVarA.W(3);
                } else {
                    pecVarA.f(3, str6);
                }
                if (str8 == null) {
                    pecVarA.W(4);
                } else {
                    pecVarA.f(4, str8);
                }
                String str9 = m16Var6.b;
                if (str9 == null) {
                    pecVarA.W(5);
                } else {
                    pecVarA.f(5, str9);
                }
                aec aecVar3 = do3VarX3.a;
                aecVar3.b();
                cursorO = aecVar3.o(pecVarA, null);
                try {
                    arrayList4 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList4.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                    }
                } finally {
                }
            } else {
                do3 do3VarX4 = ydcVar.x();
                do3VarX4.getClass();
                pecVarA = pec.a(3, "SELECT docid FROM contact_title WHERE (allOriginalTitles LIKE ? OR allNormalizedTitles LIKE ? OR link LIKE ?)");
                if (str7 == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str7);
                }
                if (str6 == null) {
                    pecVarA.W(2);
                } else {
                    pecVarA.f(2, str6);
                }
                if (str6 == null) {
                    pecVarA.W(3);
                } else {
                    pecVarA.f(3, str6);
                }
                aec aecVar4 = do3VarX4.a;
                aecVar4.b();
                cursorO = aecVar4.o(pecVarA, null);
                try {
                    arrayList4 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList4.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                    }
                } finally {
                }
            }
            linkedHashSet.addAll(arrayList4);
            listS0 = o23.s0(linkedHashSet);
        }
        if (ek8.J(listS0)) {
            return;
        }
        tf3 tf3VarI = di3Var.i(((j2b) di3Var.h).a.s(), false);
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            tf3 tf3Var = (tf3) di3Var.a.get((Long) it.next());
            if (tf3Var != null && tf3VarI != null && tf3Var != tf3VarI) {
                if (di3.s.contains(tf3Var.a.c.k)) {
                    try {
                        i22VarE = this.a.E(tf3Var.n());
                        gscVar = this.c;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (i22VarE == null || !i22VarE.A()) {
                        try {
                            arrayList2.add(gscVar.b(tf3Var, str));
                        } catch (Throwable th2) {
                            th = th2;
                            udd.s("ContactController", "iterateContactsByQuery fail", th);
                        }
                    } else {
                        try {
                            arrayList.add(gscVar.a(i22VarE, str));
                            try {
                                zb9Var2.a(i22VarE.a);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            try {
                                zb9Var.a(tf3Var.n());
                            } catch (Throwable th4) {
                                th = th4;
                                udd.s("ContactController", "iterateContactsByQuery fail", th);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                }
            }
        }
    }
}
