package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import org.json.HTTP;

/* loaded from: classes.dex */
public abstract class h0e extends p0e {
    public static Boolean A0(String str) {
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static CharSequence B0(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zG = iu7.G(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zG) {
                    break;
                }
                length--;
            } else if (zG) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static boolean R(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        if (charSequence2 instanceof String) {
            if (a0(charSequence, (String) charSequence2, 0, z, 2) < 0) {
                return false;
            }
        } else if (Y(charSequence, charSequence2, 0, charSequence.length(), z, false) < 0) {
            return false;
        }
        return true;
    }

    public static boolean S(CharSequence charSequence, char c) {
        return Z(charSequence, c, 0, false, 2) >= 0;
    }

    public static boolean T(CharSequence charSequence, char c) {
        return charSequence.length() > 0 && iu7.s(charSequence.charAt(V(charSequence)), c, false);
    }

    public static boolean U(String str, CharSequence charSequence) {
        return charSequence instanceof String ? ((String) charSequence).endsWith(str) : j0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static int V(CharSequence charSequence) {
        return charSequence.length() - 1;
    }

    public static Character W(int i, CharSequence charSequence) {
        if (i < 0 || i >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i));
    }

    public static final int X(int i, CharSequence charSequence, String str, boolean z) {
        return (z || !(charSequence instanceof String)) ? Y(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int Y(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        dz6 dz6Var;
        if (z2) {
            int iV = V(charSequence);
            if (i > iV) {
                i = iV;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            dz6Var = new dz6(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            dz6Var = new fz6(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = dz6Var.c;
        int i4 = dz6Var.b;
        int i5 = dz6Var.a;
        if (z3 && (charSequence2 instanceof String)) {
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (!p0e.N(0, i5, ((String) charSequence2).length(), (String) charSequence2, (String) charSequence, z)) {
                    if (i5 != i4) {
                        i5 += i3;
                    }
                }
                return i5;
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            while (!j0(charSequence2, 0, charSequence, i5, charSequence2.length(), z)) {
                if (i5 != i4) {
                    i5 += i3;
                }
            }
            return i5;
        }
        return -1;
    }

    public static int Z(CharSequence charSequence, char c, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return (z || !(charSequence instanceof String)) ? b0(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int a0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return X(i, charSequence, str, z);
    }

    public static final int b0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i);
        }
        if (i < 0) {
            i = 0;
        }
        int iV = V(charSequence);
        if (i > iV) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (iu7.s(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == iV) {
                return -1;
            }
            i++;
        }
    }

    public static boolean c0(CharSequence charSequence) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (!iu7.G(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char d0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(V(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int e0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = V(charSequence);
        }
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(cArr[0], i);
        }
        int iV = V(charSequence);
        if (i > iV) {
            i = iV;
        }
        while (-1 < i) {
            if (iu7.s(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static int f0(String str, CharSequence charSequence, int i) {
        int iV = (i & 2) != 0 ? V(charSequence) : 0;
        return !(charSequence instanceof String) ? Y(charSequence, str, iV, 0, false, true) : ((String) charSequence).lastIndexOf(str, iV);
    }

    public static vqe g0(CharSequence charSequence) {
        return r0(charSequence, new String[]{HTTP.CRLF, "\n", "\r"}, false, 6);
    }

    public static String h0(String str, int i, char c) {
        CharSequence charSequenceSubSequence;
        if (i < 0) {
            throw new IllegalArgumentException(rf0.f(i, "Desired length ", " is less than zero."));
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c);
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static ke4 i0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        n0(i);
        return new ke4(charSequence, 0, i, new q0e(Arrays.asList(strArr), z, 1));
    }

    public static final boolean j0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!iu7.s(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String k0(String str, String str2) {
        return t0(str2, str) ? str.substring(str2.length()) : str;
    }

    public static String l0(String str, String str2) {
        return U(str2, str) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static StringBuilder m0(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        if (i2 < i) {
            throw new IndexOutOfBoundsException(rf0.g("End index (", i2, ") is less than start index (", i, ")."));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final void n0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(wn6.h(i, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List o0(int i, CharSequence charSequence, String str, boolean z) {
        n0(i);
        int length = 0;
        int iX = X(0, charSequence, str, z);
        if (iX == -1 || i == 1) {
            return Collections.singletonList(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i2 = 10;
        if (z2 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        do {
            arrayList.add(charSequence.subSequence(length, iX).toString());
            length = str.length() + iX;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iX = X(length, charSequence, str, z);
        } while (iX != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List p0(CharSequence charSequence, char[] cArr) {
        boolean z = false;
        if (cArr.length == 1) {
            return o0(0, charSequence, String.valueOf(cArr[0]), false);
        }
        n0(0);
        ke4<fz6> ke4Var = new ke4(charSequence, 0, 0, new q0e(cArr, z, 0));
        ArrayList arrayList = new ArrayList(q23.H(new ds(3, ke4Var), 10));
        for (fz6 fz6Var : ke4Var) {
            arrayList.add(charSequence.subSequence(fz6Var.a, fz6Var.b + 1).toString());
        }
        return arrayList;
    }

    public static List q0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return o0(0, charSequence, str, z);
            }
        }
        ke4<fz6> ke4VarI0 = i0(charSequence, strArr, z, 0);
        ArrayList arrayList = new ArrayList(q23.H(new ds(3, ke4VarI0), 10));
        for (fz6 fz6Var : ke4VarI0) {
            arrayList.add(charSequence.subSequence(fz6Var.a, fz6Var.b + 1).toString());
        }
        return arrayList;
    }

    public static vqe r0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return new vqe(i0(charSequence, strArr, z, 0), new c0(9, charSequence));
    }

    public static boolean s0(CharSequence charSequence, char c) {
        return charSequence.length() > 0 && iu7.s(charSequence.charAt(0), c, false);
    }

    public static boolean t0(String str, CharSequence charSequence) {
        return ((charSequence instanceof String) && (str instanceof String)) ? p0e.Q((String) charSequence, str, false) : j0(charSequence, 0, str, 0, str.length(), false);
    }

    public static String u0(String str, String str2) {
        int iA0 = a0(str, str2, 0, false, 6);
        return iA0 == -1 ? str : str.substring(str2.length() + iA0, str.length());
    }

    public static String v0(String str) {
        int iE0 = e0(str, '.', 0, 6);
        return iE0 == -1 ? str : str.substring(iE0 + 1, str.length());
    }

    public static String w0(String str, String str2) {
        int iA0 = a0(str, str2, 0, false, 6);
        return iA0 == -1 ? str : str.substring(0, iA0);
    }

    public static CharSequence x0(int i, CharSequence charSequence) {
        if (i < 0) {
            throw new IllegalArgumentException(rf0.f(i, "Requested character count ", " is less than zero.").toString());
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    public static String y0(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(rf0.f(i, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static String z0(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(rf0.f(i, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(length - i);
    }
}
