package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.protocol.HTTP;

/* loaded from: classes2.dex */
public final class gg5 implements gm6 {
    public static final lg8 d;
    public static final lg8 e;
    public static final Pattern f;
    public final t97 a;
    public final r7e b;
    public final zpe c;

    static {
        lg8 lg8VarA;
        Pattern pattern = lg8.d;
        lg8 lg8VarA2 = null;
        try {
            lg8VarA = oyb.A("application/x-binary; charset=x-user-defined");
        } catch (IllegalArgumentException unused) {
            lg8VarA = null;
        }
        d = lg8VarA;
        try {
            lg8VarA2 = oyb.A("application/octet-stream");
        } catch (IllegalArgumentException unused2) {
        }
        e = lg8VarA2;
        try {
            oyb.A("multipart/form-data");
        } catch (IllegalArgumentException unused3) {
        }
        f = Pattern.compile("^([0-9]+)-([0-9]+)/([0-9]+)");
    }

    public gg5(t97 t97Var, zpe zpeVar) {
        this.a = t97Var;
        this.c = zpeVar;
        this.b = new r7e(new xq(14, t97Var));
    }

    public static void a(gg5 gg5Var, m2d m2dVar, boolean z, String str) {
        m2dVar.d = z;
        m2dVar.e = str;
        zpe zpeVar = gg5Var.c;
        m2dVar.g = zpeVar.b();
        zpeVar.a(m2dVar.a());
    }

    public static long c(xbc xbcVar) throws eg5 {
        String strA;
        try {
            strA = xbcVar.Y.a("X-Reason");
        } catch (Exception unused) {
        }
        if (strA == null) {
            strA = null;
        }
        am6 am6VarO = pa2.o(xbcVar.o, strA);
        if (pa2.b.equals(am6VarO) || pa2.c.equals(am6VarO)) {
            udd.R("gg5", null, "getErrorUploadPositionFromResponse not loaded yet, starting upload from 0", Arrays.copyOf(new Object[0], 0));
            return 0L;
        }
        if (pa2.g.equals(am6VarO) || pa2.e.equals(am6VarO)) {
            udd.R("gg5", null, "getErrorUploadPositionFromResponse forbidden or bad request", Arrays.copyOf(new Object[]{am6VarO}, 1));
            return -1L;
        }
        udd.R("gg5", null, "getErrorUploadPositionFromResponse", Arrays.copyOf(new Object[]{am6VarO}, 1));
        throw new eg5(am6VarO);
    }

    public static long e(xbc xbcVar) {
        ye6 ye6Var = xbcVar.Y;
        String strA = ye6Var.a("X-Last-Known-Byte");
        if (strA == null) {
            strA = null;
        }
        if (strA == null) {
            return 0L;
        }
        String strA2 = ye6Var.a("X-Last-Known-Byte");
        try {
            return Long.parseLong(strA2 != null ? strA2 : null) + 1;
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static void f(qm6 qm6Var) {
        if (qm6Var.w0.get()) {
            return;
        }
        qm6Var.Y.b(new oc4(28, qm6Var));
    }

    public final lac b(File file, String str, sm6 sm6Var, lg8 lg8Var, long j, m2d m2dVar, qm6 qm6Var, int i) {
        s86 s86Var = new s86();
        s86Var.a = sm6Var;
        s86Var.p(UUID.randomUUID().toString());
        int i2 = zc3.$EnumSwitchMapping$0[this.c.c().ordinal()];
        fg5 fg5Var = new fg5(file, lg8Var, j, m2dVar, qm6Var, (i2 == 1 || i2 == 2) ? 32768 : i2 != 3 ? 4096 : 16384);
        if (i != 5) {
            String string = TextUtils.isEmpty(str) ? Integer.toString(file.getName().hashCode()) : Uri.encode(str);
            Locale locale = Locale.ENGLISH;
            long length = file.length();
            StringBuilder sbK = hr1.k(j, "bytes ", "-/");
            sbK.append(length);
            String string2 = sbK.toString();
            String strH = rf0.h("attachment; filename=", string);
            ((xe6) s86Var.c).f("Content-Range", string2);
            ((xe6) s86Var.c).f("Content-Disposition", strH);
            s86Var.m(HttpPost.METHOD_NAME, fg5Var);
            return s86Var.j();
        }
        String name = TextUtils.isEmpty(str) ? file.getName() : Uri.encode(str);
        String string3 = UUID.randomUUID().toString();
        uu0 uu0Var = new uu0(string3.getBytes(e22.a));
        uu0Var.b = string3;
        lg8 lg8Var2 = ka9.j;
        ArrayList arrayList = new ArrayList();
        lg8 lg8Var3 = ka9.j;
        if (!hhd.f(lg8Var3.b, "multipart")) {
            throw new IllegalArgumentException(("multipart != " + lg8Var3).toString());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=");
        bm3.b(sb, "file");
        if (name != null) {
            sb.append("; filename=");
            bm3.b(sb, name);
        }
        String string4 = sb.toString();
        ArrayList arrayList2 = new ArrayList(20);
        z3d.j("Content-Disposition");
        arrayList2.add("Content-Disposition");
        arrayList2.add(h0e.B0(string4).toString());
        Object[] array = arrayList2.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        ye6 ye6Var = new ye6((String[]) array);
        if (ye6Var.a(HTTP.CONTENT_TYPE) != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
        }
        if (ye6Var.a(HTTP.CONTENT_LEN) != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
        }
        arrayList.add(new ja9(ye6Var, fg5Var));
        if (!(!arrayList.isEmpty())) {
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }
        ka9 ka9Var = new ka9(uu0Var, lg8Var3, nze.w(arrayList));
        Locale locale2 = Locale.ENGLISH;
        String strH2 = rf0.h("attachment; filename=", name);
        ((xe6) s86Var.c).f("Content-type", lg8Var3.a);
        ((xe6) s86Var.c).f("Content-Disposition", strH2);
        s86Var.m(HttpPost.METHOD_NAME, ka9Var);
        return s86Var.j();
    }

    public final long d(sm6 sm6Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(20);
        String string = UUID.randomUUID().toString();
        if (string == null) {
            linkedHashMap.remove(Object.class);
        } else {
            if (linkedHashMap.isEmpty()) {
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap.put(Object.class, Object.class.cast(string));
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        ye6 ye6Var = new ye6((String[]) array);
        byte[] bArr = nze.a;
        xbc xbcVarF = ((qw9) this.a.getValue()).b(new lac(sm6Var, HttpGet.METHOD_NAME, ye6Var, null, linkedHashMap.isEmpty() ? iw4.a : Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap)))).f();
        f1c f1cVar = xbcVarF.Z;
        try {
            if (!xbcVarF.m() || f1cVar == null) {
                long jC = c(xbcVarF);
                if (f1cVar != null) {
                    f1cVar.close();
                }
                return jC;
            }
            String strU = f1cVar.U();
            udd.q("gg5", "getUploadPosition body result: ".concat(strU));
            Matcher matcher = f.matcher(strU);
            if (matcher.find()) {
                long j = Long.parseLong(matcher.group(2));
                udd.q("gg5", "getUploadPosition result: ".concat(strU));
                f1cVar.close();
                return j;
            }
            udd.s("gg5", "getUploadPosition unexpected response from server, range not found: ".concat(strU), null);
            this.c.d("unexpected range header: ".concat(strU));
            f1cVar.close();
            return -1L;
        } catch (Throwable th) {
            if (f1cVar != null) {
                try {
                    f1cVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final long g(sm6 sm6Var) {
        s86 s86Var = new s86();
        s86Var.a = sm6Var;
        s86Var.p(UUID.randomUUID().toString());
        s86Var.m(HttpPost.METHOD_NAME, new cg5(0));
        xbc xbcVarF = ((qw9) this.a.getValue()).b(s86Var.j()).f();
        f1c f1cVar = xbcVarF.Z;
        try {
            if (xbcVarF.m()) {
                return e(xbcVarF);
            }
            long jC = c(xbcVarF);
            if (f1cVar != null) {
                f1cVar.close();
            }
            return jC;
        } finally {
            if (f1cVar != null) {
                f1cVar.close();
            }
        }
    }
}
