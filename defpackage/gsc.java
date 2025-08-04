package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: classes2.dex */
public final class gsc {
    public static final vj9 b = new vj9();
    public final t97 a;

    public gsc(t97 t97Var) {
        this.a = t97Var;
    }

    public static List c(ArrayList arrayList, List list) {
        return (List) list.stream().filter(new esc(arrayList, (Set) arrayList.stream().filter(new ei3(1)).map(new fi3(3)).collect(Collectors.toCollection(new tj(2))), (Set) arrayList.stream().filter(new ei3(2)).map(new fi3(4)).collect(Collectors.toCollection(new tj(2))), 0)).collect(Collectors.toList());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0050 A[ADDED_TO_REGION, FALL_THROUGH, REMOVE, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean i(char r2) {
        /*
            boolean r0 = java.lang.Character.isWhitespace(r2)
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            r0 = 91
            if (r2 == r0) goto L50
            r0 = 123(0x7b, float:1.72E-43)
            if (r2 == r0) goto L50
            r0 = 160(0xa0, float:2.24E-43)
            if (r2 == r0) goto L50
            r0 = 8239(0x202f, float:1.1545E-41)
            if (r2 == r0) goto L50
            r0 = 8287(0x205f, float:1.1613E-41)
            if (r2 == r0) goto L50
            r0 = 8470(0x2116, float:1.1869E-41)
            if (r2 == r0) goto L50
            r0 = 12288(0x3000, float:1.7219E-41)
            if (r2 == r0) goto L50
            r0 = 93
            if (r2 == r0) goto L50
            r0 = 94
            if (r2 == r0) goto L50
            r0 = 125(0x7d, float:1.75E-43)
            if (r2 == r0) goto L50
            r0 = 126(0x7e, float:1.77E-43)
            if (r2 == r0) goto L50
            r0 = 8232(0x2028, float:1.1535E-41)
            if (r2 == r0) goto L50
            r0 = 8233(0x2029, float:1.1537E-41)
            if (r2 == r0) goto L50
            switch(r2) {
                case 33: goto L50;
                case 34: goto L50;
                case 35: goto L50;
                default: goto L3f;
            }
        L3f:
            switch(r2) {
                case 40: goto L50;
                case 41: goto L50;
                case 42: goto L50;
                default: goto L42;
            }
        L42:
            switch(r2) {
                case 44: goto L50;
                case 45: goto L50;
                case 46: goto L50;
                case 47: goto L50;
                default: goto L45;
            }
        L45:
            switch(r2) {
                case 58: goto L50;
                case 59: goto L50;
                case 60: goto L50;
                default: goto L48;
            }
        L48:
            switch(r2) {
                case 62: goto L50;
                case 63: goto L50;
                case 64: goto L50;
                default: goto L4b;
            }
        L4b:
            switch(r2) {
                case 8192: goto L50;
                case 8193: goto L50;
                case 8194: goto L50;
                case 8195: goto L50;
                case 8196: goto L50;
                case 8197: goto L50;
                case 8198: goto L50;
                case 8199: goto L50;
                case 8200: goto L50;
                case 8201: goto L50;
                case 8202: goto L50;
                case 8203: goto L50;
                case 8204: goto L50;
                case 8205: goto L50;
                default: goto L4e;
            }
        L4e:
            r2 = 0
            return r2
        L50:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gsc.i(char):boolean");
    }

    public static int j(String str, int i, String str2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length() && i3 < i) {
            if (Character.isLetter(str.charAt(i2))) {
                boolean z2 = false;
                int i4 = i3;
                int i5 = i2;
                while (i2 < Math.min(i5 + 3, str.length()) && !z2) {
                    int i6 = i2 + 1;
                    String strK = k(str.substring(i5, i6));
                    int i7 = i4;
                    while (true) {
                        if (i7 < Math.min(i4 + 3, str2.length())) {
                            int i8 = i7 + 1;
                            if (!strK.equals(str2.substring(i4, i8))) {
                                i7 = i8;
                            } else {
                                if (z && i4 + 1 >= i) {
                                    return i5;
                                }
                                z2 = true;
                                i5 = i2;
                                i4 = i7;
                            }
                        }
                    }
                    i2 = i6;
                }
                if (!z2) {
                    StringBuilder sbJ = c3d.j("cannot correctly find composed index: original ", str, ", query = ", str2, ", index = ");
                    sbJ.append(str2);
                    udd.s("gsc", sbJ.toString(), null);
                    return -1;
                }
                i2 = i5;
                i3 = i4;
            }
            i2++;
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:70:0x00ee. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String k(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gsc.k(java.lang.String):java.lang.String");
    }

    public final prc a(i22 i22Var, String str) {
        List listE = e(i22Var.p(), str);
        if (listE.isEmpty()) {
            String strC = ehe.c(i22Var.b.I);
            if (!r1g.p(strC)) {
                listE = e(strC, str);
            }
            tf3 tf3VarK = i22Var.k();
            if (listE.isEmpty() && tf3VarK != null) {
                listE = b(tf3VarK, str).c;
            }
        }
        return new prc(1, null, listE, i22Var, null, null, 0L, null);
    }

    public final prc b(tf3 tf3Var, String str) {
        int i = 3;
        List list = (List) new ps9(new n73(i, new nv9[]{new au9(ms9.j(tf3Var.i()), new lpa(23), i), ms9.m(tf3Var.j())}).i(z3d.g, 2), new lpa(24), 1).v().e();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(e((String) it.next(), str));
        }
        return new prc(4, null, arrayList, null, tf3Var, null, 0L, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List d(java.lang.String r7, java.util.List r8) {
        /*
            r6 = this;
            boolean r0 = defpackage.r1g.p(r7)
            if (r0 == 0) goto Lb
            java.util.List r6 = java.util.Collections.emptyList()
            return r6
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        L14:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L99
            java.lang.Object r1 = r8.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = defpackage.r1g.p(r1)
            if (r2 == 0) goto L27
            goto L14
        L27:
            java.lang.String r2 = r7.toLowerCase()
            java.lang.String r3 = r1.toLowerCase()
            r4 = 0
            int r2 = r2.indexOf(r3, r4)
        L34:
            if (r2 < 0) goto L14
            int r3 = r7.length()
            if (r2 >= r3) goto L14
            if (r2 == 0) goto L7d
            int r3 = r2 + (-1)
            char r4 = r7.charAt(r3)
            boolean r4 = i(r4)
            if (r4 != 0) goto L7d
            char r4 = r7.charAt(r2)
            boolean r4 = i(r4)
            if (r4 != 0) goto L7d
            if (r2 < 0) goto L8a
            int r4 = r7.length()
            if (r2 < r4) goto L5d
            goto L8a
        L5d:
            t97 r4 = r6.a
            java.lang.Object r5 = r4.getValue()
            w6a r5 = (defpackage.w6a) r5
            nu4 r5 = r5.j
            boolean r3 = r5.a(r3, r7)
            if (r3 != 0) goto L7d
            java.lang.Object r3 = r4.getValue()
            w6a r3 = (defpackage.w6a) r3
            int r4 = r2 + (-2)
            nu4 r3 = r3.j
            boolean r3 = r3.a(r4, r7)
            if (r3 == 0) goto L8a
        L7d:
            fsc r3 = new fsc
            int r4 = r1.length()
            int r4 = r4 + r2
            r3.<init>(r2, r4)
            r0.add(r3)
        L8a:
            int r2 = r2 + 1
            java.lang.String r3 = r7.toLowerCase()
            java.lang.String r4 = r1.toLowerCase()
            int r2 = r3.indexOf(r4, r2)
            goto L34
        L99:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gsc.d(java.lang.String, java.util.List):java.util.List");
    }

    public final List e(String str, String str2) {
        int iJ;
        if (r1g.p(str) || r1g.p(str2)) {
            return Collections.emptyList();
        }
        HashSet hashSet = new HashSet();
        String[] strArrL = l(str);
        String[] strArrL2 = l(str2);
        for (String str3 : strArrL) {
            String strK = k(str3);
            for (String str4 : strArrL2) {
                if (str3.regionMatches(true, 0, str4, 0, str4.length())) {
                    hashSet.add(str4);
                } else {
                    String strK2 = k(str4);
                    if (strK.startsWith(strK2)) {
                        int iJ2 = j(str3, 0, strK, true);
                        if (iJ2 >= 0 && (iJ = j(str3, strK2.length(), strK, false)) > iJ2) {
                            hashSet.add(str3.substring(iJ2, iJ));
                        }
                    }
                }
            }
        }
        return new ArrayList(hashSet);
    }

    public final boolean f(i22 i22Var, String str) {
        return h(i22Var.p(), str) || h(ehe.b(i22Var.b.I), str) || (i22Var.k() != null && g(i22Var.k(), str));
    }

    public final boolean g(tf3 tf3Var, final String str) {
        if (r1g.p(str)) {
            return true;
        }
        List listI = tf3Var.i();
        String strJ = tf3Var.j();
        if (r1g.p(str)) {
            return true;
        }
        Predicate predicate = new Predicate() { // from class: dsc
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                String str2 = (String) obj;
                gsc gscVar = this.a;
                gscVar.getClass();
                return !r1g.p(str2) && gscVar.h(str2, str);
            }
        };
        if (predicate.test(ehe.b(strJ))) {
            return true;
        }
        return listI.stream().map(new fi3(5)).anyMatch(predicate);
    }

    public final boolean h(String str, String str2) {
        if (r1g.p(str2)) {
            return true;
        }
        String strTrim = str.trim();
        String[] strArrL = l(str2.trim());
        if (strArrL.length != 0) {
            String[] strArr = new String[strArrL.length];
            for (int i = 0; i < strArrL.length; i++) {
                strArr[i] = k(strArrL[i]);
            }
            String[] strArrL2 = l(strTrim);
            for (int i2 = 0; i2 < strArrL.length; i2++) {
                String str3 = strArrL[i2];
                String str4 = strArr[i2];
                boolean z = false;
                for (String str5 : strArrL2) {
                    if (str5.regionMatches(true, 0, str3, 0, str3.length()) || k(str5).startsWith(str4)) {
                        z = true;
                    }
                }
                if (z) {
                }
            }
            return true;
        }
        return false;
    }

    public final String[] l(String str) {
        return ehe.d(str, (w6a) this.a.getValue());
    }
}
