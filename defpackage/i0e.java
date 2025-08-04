package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class i0e extends xy6 {
    public static String D(String str) throws IOException {
        List listU = myc.U(h0e.g0(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listU) {
            if (!h0e.c0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            int length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!iu7.G(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Integer num = (Integer) o23.g0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listU.size();
        int iA = p23.A(listU);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listU.iterator();
        int i = 0;
        while (true) {
            String strSubstring = null;
            if (!it2.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                o23.b0(arrayList3, sb, 0, null, 124);
                return sb.toString();
            }
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            String str3 = (String) next;
            if ((i != 0 && i != iA) || !h0e.c0(str3)) {
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(rf0.f(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i = i2;
        }
    }

    public static String E(String str) throws IOException {
        if (!(!h0e.c0("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listU = myc.U(h0e.g0(str));
        int length = str.length();
        listU.size();
        int iA = p23.A(listU);
        ArrayList arrayList = new ArrayList();
        Iterator it = listU.iterator();
        int i = 0;
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length);
                o23.b0(arrayList, sb, 0, null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            String str2 = (String) next;
            if ((i != 0 && i != iA) || !h0e.c0(str2)) {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!iu7.G(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && str2.startsWith("|", i3)) {
                    strSubstring = str2.substring(i3 + 1);
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i = i2;
        }
    }
}
