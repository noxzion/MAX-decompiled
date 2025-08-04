package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class o16 {
    public static final p7c a = new p7c("[^\\p{L}\\p{N}\\p{P}\\p{Z}]");

    public static m16 a(String str) {
        if (h0e.c0(str)) {
            return null;
        }
        String strK = gsc.k(str);
        String upperCase = str.toUpperCase(Locale.getDefault());
        p7c p7cVar = a;
        String strB = p7cVar.b("", strK);
        m16 m16Var = strB.length() > 0 ? new m16(strB, p7cVar.b("", upperCase), null) : null;
        return new m16(strK, upperCase, (hhd.f(m16Var != null ? m16Var.b : null, upperCase) && hhd.f(m16Var.a, strK)) ? null : m16Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static m16 b(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ii3 ii3Var = (ii3) it.next();
            if (!ii3Var.equals(ii3.e)) {
                String strA = ii3Var.a();
                if (strA.length() != 0) {
                    m16Var = strA;
                }
            }
            if (m16Var != null) {
                arrayList.add(m16Var);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m16 m16VarA = a((String) it2.next());
            if (m16VarA != null) {
                arrayList2.add(m16VarA);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        Iterator it3 = arrayList2.iterator();
        int i = 0;
        while (it3.hasNext()) {
            int i2 = i + 1;
            m16 m16Var = (m16) it3.next();
            sb.append(m16Var.a);
            sb2.append(m16Var.b);
            m16 m16Var2 = m16Var.c;
            String str = m16Var2 != null ? m16Var2.b : null;
            if (str != null && str.length() != 0) {
                sb4.append(m16Var2 != null ? m16Var2.b : null);
            }
            String str2 = m16Var2 != null ? m16Var2.a : null;
            if (str2 != null && str2.length() != 0) {
                sb3.append(m16Var2 != null ? m16Var2.a : null);
            }
            if (i != p23.A(arrayList2)) {
                sb.append(',');
                sb2.append(',');
                if (sb4.length() > 0) {
                    sb4.append(',');
                }
                if (sb3.length() > 0) {
                    sb3.append(',');
                }
            }
            i = i2;
        }
        return new m16(sb.toString(), sb2.toString(), (sb3.length() > 0 || sb4.length() > 0) ? new m16(sb3.toString(), sb4.toString(), null) : null);
    }

    public static String c(String str) {
        return wn6.i("*", str, "*");
    }

    public static String d(String str) {
        return wn6.i("%", str, "%");
    }

    public static n16 e(String str) {
        m16 m16VarA = a(str);
        if (m16VarA == null) {
            return null;
        }
        String str2 = m16VarA.b;
        String strC = c(str2);
        String str3 = m16VarA.a;
        String strC2 = c(str3);
        m16 m16Var = m16VarA.c;
        return new n16(new m16(strC2, strC, m16Var != null ? m16.a(m16Var, c(m16Var.b)) : null), new m16(d(str3), d(str2), m16Var != null ? m16.a(m16Var, d(m16Var.b)) : null));
    }
}
