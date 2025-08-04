package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public abstract class t5a {
    public static final Pattern a = Pattern.compile("[^\\p{L}\\p{Nd} ]+");

    public static CharSequence a(CharSequence charSequence, w6a w6aVar) {
        if (charSequence.length() == 0) {
            return "";
        }
        nu4 nu4Var = w6aVar.j;
        if (nu4Var.a(0, charSequence)) {
            List listC = nu4Var.c(charSequence);
            if (!listC.isEmpty()) {
                return (CharSequence) o23.V(listC);
            }
        }
        String strReplaceAll = a.matcher(charSequence).replaceAll("");
        if (strReplaceAll.length() == 0 || h0e.c0(strReplaceAll)) {
            if (charSequence.length() <= 0) {
                return "";
            }
            if (charSequence.length() != 0) {
                return String.valueOf(charSequence.charAt(0));
            }
            throw new NoSuchElementException("Char sequence is empty.");
        }
        List listQ0 = h0e.q0(strReplaceAll, new String[]{" "}, false, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ0) {
            if (!h0e.c0((String) obj)) {
                arrayList.add(obj);
            }
        }
        StringBuilder sb = new StringBuilder();
        int iMin = Math.min(arrayList.size(), 2);
        for (int i = 0; i < iMin; i++) {
            String str = (String) arrayList.get(i);
            if (str.length() != 0 && !h0e.c0(str)) {
                sb.append(Character.toUpperCase(str.charAt(0)));
            }
        }
        return sb.toString();
    }

    public static String b(CharSequence charSequence, CharSequence charSequence2) {
        int i = charSequence2 == null ? 1 : 2;
        Pattern pattern = a;
        String strReplaceAll = pattern.matcher(charSequence).replaceAll("");
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        String strReplaceAll2 = pattern.matcher(charSequence2).replaceAll("");
        StringBuilder sb = new StringBuilder();
        List listB = p23.B(strReplaceAll.length() == 0 ? null : Character.valueOf(strReplaceAll.charAt(0)), strReplaceAll2.length() != 0 ? Character.valueOf(strReplaceAll2.charAt(0)) : null);
        for (int i2 = 0; i2 < i; i2++) {
            Character ch = (Character) o23.Y(i2, listB);
            if (ch != null) {
                sb.append(ch.charValue());
            }
        }
        return sb.toString();
    }
}
