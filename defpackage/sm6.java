package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class sm6 {
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final List g;
    public final String h;
    public final String i;

    public sm6(String str, String str2, String str3, String str4, int i, ArrayList arrayList, String str5, String str6) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = arrayList;
        this.h = str5;
        this.i = str6;
        this.a = hhd.f(str, "https");
    }

    public final String a() {
        if (this.d.length() == 0) {
            return "";
        }
        int length = this.b.length() + 3;
        String str = this.i;
        int iZ = h0e.Z(str, ':', length, false, 4) + 1;
        int iZ2 = h0e.Z(str, '@', 0, false, 6);
        if (str != null) {
            return str.substring(iZ, iZ2);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String b() {
        int length = this.b.length() + 3;
        String str = this.i;
        int iZ = h0e.Z(str, '/', length, false, 4);
        return str.substring(iZ, nze.f(str, iZ, str.length(), "?#"));
    }

    public final ArrayList c() {
        int length = this.b.length() + 3;
        String str = this.i;
        int iZ = h0e.Z(str, '/', length, false, 4);
        int iF = nze.f(str, iZ, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iZ < iF) {
            int i = iZ + 1;
            int iE = nze.e('/', i, iF, str);
            arrayList.add(str.substring(i, iE));
            iZ = iE;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int iZ = h0e.Z(str, '?', 0, false, 6) + 1;
        return str.substring(iZ, nze.e('#', iZ, str.length(), str));
    }

    public final String e() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.b.length() + 3;
        String str = this.i;
        int iF = nze.f(str, length, str.length(), ":@");
        if (str != null) {
            return str.substring(length, iF);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof sm6) && hhd.f(((sm6) obj).i, this.i);
    }

    public final u93 f() {
        u93 u93Var = new u93();
        String str = this.b;
        u93Var.e = str;
        u93Var.f = e();
        u93Var.g = a();
        u93Var.h = this.e;
        int i = smc.i(str);
        int i2 = this.f;
        if (i2 == i) {
            i2 = -1;
        }
        u93Var.b = i2;
        ArrayList arrayList = u93Var.c;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        u93Var.d = strD != null ? smc.n(smc.a(strD, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
        if (this.h != null) {
            String str2 = this.i;
            int iZ = h0e.Z(str2, '#', 0, false, 6) + 1;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str2.substring(iZ);
        }
        u93Var.i = strSubstring;
        return u93Var;
    }

    public final String g() {
        u93 u93Var;
        try {
            u93Var = new u93();
            u93Var.j(this, "/...");
        } catch (IllegalArgumentException unused) {
            u93Var = null;
        }
        u93Var.getClass();
        u93Var.f = smc.a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        u93Var.g = smc.a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return u93Var.b().i;
    }

    public final URI h() {
        u93 u93VarF = f();
        String str = (String) u93VarF.h;
        u93VarF.h = str != null ? Pattern.compile("[\"<>^`{|}]").matcher(str).replaceAll("") : null;
        ArrayList arrayList = u93VarF.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, smc.a((String) arrayList.get(i), 0, 0, "[]", true, true, false, false, 227));
        }
        ArrayList arrayList2 = u93VarF.d;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? smc.a(str2, 0, 0, "\\^`{|}", true, true, true, false, 195) : null);
            }
        }
        String str3 = (String) u93VarF.i;
        u93VarF.i = str3 != null ? smc.a(str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163) : null;
        String string = u93VarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").matcher(string).replaceAll(""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return this.i;
    }
}
