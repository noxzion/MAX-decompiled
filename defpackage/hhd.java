package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.format.Time;
import android.util.Base64;
import android.util.Size;
import android.util.SparseArray;
import android.view.View;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.android.concurrent.SingleCoreActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class hhd {
    public static boolean a;
    public static final jk9 b = new jk9();
    public static final kk9 c = new kk9();
    public static final /* synthetic */ int d = 0;

    public static String A(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    public static final ArrayList D(ov0 ov0Var) throws NoSuchAlgorithmException {
        String strEncodeToString;
        try {
            ArrayList arrayList = new ArrayList(1);
            if (ov0Var.b()) {
                strEncodeToString = ov0Var.c();
            } else {
                byte[] bytes = ov0Var.c().getBytes(Charset.forName("UTF-8"));
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                    messageDigest.update(bytes, 0, bytes.length);
                    strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(e);
                }
            }
            arrayList.add(strEncodeToString);
            return arrayList;
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static final Object E(View view, int i) {
        Object tag = view.getTag();
        SparseArray sparseArray = tag instanceof SparseArray ? (SparseArray) tag : null;
        if (sparseArray != null) {
            return sparseArray.get(i);
        }
        return null;
    }

    public static boolean F(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean G(Context context) {
        try {
            boolean z = true;
            if (context.getPackageManager().getComponentEnabledSetting(new ComponentName("ru.oneme.app", SingleCoreActivity.class.getName())) != 1) {
                z = false;
            }
            a = z;
            String name = hhd.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, name, "isEnabled=" + a, null);
            }
            return a;
        } catch (Throwable th) {
            udd.s(hhd.class.getName(), "fail to get component", th);
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x052d  */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v158 */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v54, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.ym8 H(defpackage.ws8 r53) {
        /*
            Method dump skipped, instructions count: 2296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhd.H(ws8):ym8");
    }

    public static hu3 I(hu3 hu3Var, hu3 hu3Var2) {
        return hu3Var2 == bw4.a ? hu3Var : (hu3) hu3Var2.fold(hu3Var, p33.c);
    }

    public static String J(tn7 tn7Var, String str, String str2, Long l) {
        StringBuilder sb = new StringBuilder();
        long jLongValue = l.longValue();
        ThreadLocal threadLocal = nn7.h;
        kn7 kn7Var = (kn7) threadLocal.get();
        if (kn7Var == null) {
            kn7Var = new kn7();
            threadLocal.set(kn7Var);
        }
        String string = kn7Var.d;
        if (kn7Var.c != jLongValue || string == null) {
            Time time = kn7Var.a;
            time.set(jLongValue);
            StringBuilder sb2 = kn7Var.b;
            sb2.setLength(0);
            int i = (int) (jLongValue % 1000);
            d(sb2, time.month + 1);
            sb2.append('-');
            d(sb2, time.monthDay);
            sb2.append(' ');
            d(sb2, time.hour);
            sb2.append(':');
            d(sb2, time.minute);
            sb2.append(':');
            d(sb2, time.second);
            sb2.append('.');
            if (i < 10) {
                sb2.append('0');
            }
            if (i < 100) {
                sb2.append('0');
            }
            sb2.append(i);
            string = sb2.toString();
            kn7Var.d = string;
            kn7Var.c = jLongValue;
        }
        sb.append(string);
        sb.append(' ');
        sb.append(tn7Var.b);
        sb.append(' ');
        sb.append(str);
        sb.append(' ');
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }

    public static void M() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static j8e N(ry ryVar, Bundle bundle, String str) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList == null) {
            return null;
        }
        ryVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            oy oyVar = (oy) ryVar.a.get(it.next());
            if (oyVar != null) {
                arrayList.add(oyVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new j8e(ryVar.c, arrayList, stringArrayList);
    }

    public static void O(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static final void P(int i, View view, Object obj) {
        Object tag = view.getTag();
        SparseArray sparseArray = tag instanceof SparseArray ? (SparseArray) tag : null;
        if (sparseArray == null) {
            sparseArray = new SparseArray(2);
            view.setTag(sparseArray);
        }
        sparseArray.put(i, obj);
    }

    public static final xi5 Q(dyc dycVar, u16 u16Var, u16 u16Var2) {
        return new xi5(dycVar, new lxc(u16Var, 7, u16Var2), pyc.a);
    }

    public static final j56 a(Context context) throws Resources.NotFoundException {
        Size sizeW = gwf.w(context);
        wia wiaVar = context.getResources().getConfiguration().orientation == 1 ? new wia(Integer.valueOf(sizeW.getWidth()), Integer.valueOf(sizeW.getHeight())) : new wia(Integer.valueOf(sizeW.getHeight()), Integer.valueOf(sizeW.getWidth()));
        int iIntValue = ((Number) wiaVar.a).intValue();
        int iIntValue2 = ((Number) wiaVar.b).intValue();
        int iMax = Math.max(3, iIntValue / context.getResources().getDimensionPixelSize(r9a.a));
        int i = iIntValue / iMax;
        int iX = a24.X(2 * dh4.c().getDisplayMetrics().density);
        int iW = a24.W(((sizeW.getWidth() / iMax) - ((iMax - 1) * iX)) * 0.7d);
        int iW2 = a24.W(Math.ceil(((iIntValue2 * iMax) / i) * 1.8d));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(r9a.b);
        return new j56(i, iW2, iMax, iX, iW, dimensionPixelSize <= 0 ? null : new hbc(0.0f, dimensionPixelSize, dimensionPixelSize, 12));
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        for (Object obj2 : spannableStringBuilder.getSpans(i, i2, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i && spannableStringBuilder.getSpanEnd(obj2) == i2 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i, i2, 33);
    }

    public static void c(it4 it4Var, Set set) {
        List<hv3> listEmptyList;
        List listAsList;
        List listEmptyList2;
        List list;
        Throwable th = null;
        String string = ((j2b) ((g2b) it4Var.b)).a.g.getString("app.pushProxyList", null);
        if (F(string)) {
            udd.q("hhd", "getProxiesFromPushString: empty string");
            listEmptyList = Collections.emptyList();
        } else {
            String[] strArrSplit = string.split("\\s*;\\s*");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            int length = strArrSplit.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                String[] strArrSplit2 = strArrSplit[i2].split("\\s*>\\s*");
                if (strArrSplit2.length != 2) {
                    udd.s("hhd", "getProxiesFromPushString: failed to parse, no country from proxies delimiter", th);
                } else {
                    String str = strArrSplit2[i];
                    if (F(str)) {
                        udd.q("hhd", "getCountriesFromString: empty string");
                        listAsList = Collections.emptyList();
                    } else {
                        listAsList = Arrays.asList(str.split("\\s*,\\s*"));
                    }
                    String str2 = strArrSplit2[1];
                    if (F(str2)) {
                        udd.n("hhd", "getProxiesFromString: empty string");
                        listEmptyList2 = Collections.emptyList();
                    } else {
                        String[] strArrSplit3 = str2.replace("\"", "").split("\\s*,\\s*");
                        if (strArrSplit3.length == 0) {
                            udd.T("hhd", "data field have no data", new Object[i]);
                            listEmptyList2 = Collections.emptyList();
                        } else {
                            ArrayList arrayList2 = new ArrayList(strArrSplit3.length);
                            int length2 = strArrSplit3.length;
                            int i3 = i;
                            while (i3 < length2) {
                                String[] strArrSplit4 = strArrSplit3[i3].split("\\s*:\\s*");
                                if (strArrSplit4.length >= 2) {
                                    String strTrim = strArrSplit4[i].trim();
                                    String strTrim2 = strArrSplit4[1].trim();
                                    if (!strTrim.isEmpty() && !strTrim2.isEmpty()) {
                                        arrayList2.add(new cd3(strTrim, strTrim2, true));
                                    }
                                }
                                i3++;
                                i = 0;
                            }
                            listEmptyList2 = arrayList2;
                        }
                    }
                    arrayList.add(new hv3(listAsList, listEmptyList2));
                }
                i2++;
                th = null;
                i = 0;
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList == null || listEmptyList.isEmpty()) {
            return;
        }
        String string2 = ((j2b) ((g2b) it4Var.b)).a.g.getString("app.location.country.code", null);
        if (F(string2)) {
            return;
        }
        String strTrim3 = string2.toLowerCase().trim();
        for (hv3 hv3Var : listEmptyList) {
            Iterator it = hv3Var.a.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).toLowerCase().trim().equals(strTrim3) && (list = hv3Var.b) != null && !list.isEmpty()) {
                    set.addAll(list);
                }
            }
        }
    }

    public static void d(StringBuilder sb, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb.append(i);
    }

    public static boolean f(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static final Object h(fr6 fr6Var, tr6 tr6Var, long j, Object obj, er3 er3Var) {
        ub5 ub5Var = new ub5(fr6Var.a(tr6Var, obj), null);
        return j == Long.MAX_VALUE ? n1g.f(new rb5(ub5Var, null), er3Var) : ez3.m0(j, ub5Var, er3Var);
    }

    public static String i(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        int iF0 = h0e.f0(".", str2, 6);
        if (iF0 != -1) {
            str2 = str2.substring(1 + iF0, str2.length());
        }
        return j(str, str2);
    }

    public static String j(String str, String str2) {
        StringBuilder sbL = hr1.l(str);
        if (str2 != null && str2.length() != 0) {
            sbL.append(' ');
            sbL.append(str2);
        }
        return h0e.B0(sbL.toString()).toString();
    }

    public static void n(int i, Collection collection) {
        boolean zContains = collection.contains(Integer.valueOf(i));
        Locale locale = Locale.US;
        String strA = A(i);
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(A(((Integer) it.next()).intValue()));
        }
        e07.j(c3d.i("Effects target ", strA, " is not in the supported list ", "[" + String.join(", ", arrayList) + "]", "."), zContains);
    }

    public static int o(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int p(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static void q(Context context, String str) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Copied Text", str));
    }

    public static cd3 r(it4 it4Var) {
        String strB = ((j2b) ((g2b) it4Var.b)).a.B();
        j2b j2bVar = (j2b) ((g2b) it4Var.b);
        String strC = j2bVar.a.C();
        if (F(strB) || F(strC)) {
            return null;
        }
        return new cd3(strB, strC, j2bVar.a.c("server.useTls", true));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s(defpackage.fr6 r8, defpackage.tr6 r9, long r10, java.lang.Object r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            boolean r0 = r14 instanceof defpackage.qb5
            if (r0 == 0) goto L14
            r0 = r14
            qb5 r0 = (defpackage.qb5) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            qb5 r0 = new qb5
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.Y
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.Z
            r7 = 1
            if (r1 == 0) goto L35
            if (r1 != r7) goto L2d
            boolean r13 = r6.X
            tr6 r9 = r6.o
            defpackage.wx3.H(r14)
            goto L49
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            defpackage.wx3.H(r14)
            r6.o = r9
            r6.X = r13
            r6.Z = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            java.lang.Object r14 = h(r1, r2, r3, r5, r6)
            if (r14 != r0) goto L49
            return r0
        L49:
            e13 r14 = (defpackage.e13) r14
            r8 = 0
            if (r14 != 0) goto L4f
            return r8
        L4f:
            java.lang.Object r10 = r14.e0()
            b13 r10 = (defpackage.b13) r10
            boolean r11 = r10 instanceof com.facebook.imagepipeline.image.CloseableStaticBitmap
            r12 = 0
            if (r11 == 0) goto L61
            com.facebook.imagepipeline.image.CloseableStaticBitmap r10 = (com.facebook.imagepipeline.image.CloseableStaticBitmap) r10
            android.graphics.Bitmap r9 = r10.getUnderlyingBitmap()
            goto L83
        L61:
            boolean r11 = r10 instanceof defpackage.f13
            if (r11 == 0) goto L93
            f13 r10 = (defpackage.f13) r10
            android.graphics.drawable.Drawable r10 = r10.J()
            if (r10 == 0) goto L81
            hbc r9 = r9.i
            r11 = 200(0xc8, float:2.8E-43)
            if (r9 == 0) goto L76
            int r14 = r9.a
            goto L77
        L76:
            r14 = r11
        L77:
            if (r9 == 0) goto L7b
            int r11 = r9.b
        L7b:
            android.graphics.Bitmap r9 = defpackage.d8.E(r10, r14, r11)
        L7f:
            r7 = r12
            goto L83
        L81:
            r9 = r8
            goto L7f
        L83:
            if (r13 == 0) goto L92
            if (r7 == 0) goto L92
            if (r9 == 0) goto L91
            android.graphics.Bitmap$Config r8 = r9.getConfig()
            android.graphics.Bitmap r8 = r9.copy(r8, r12)
        L91:
            return r8
        L92:
            return r9
        L93:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhd.s(fr6, tr6, long, java.lang.Object, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object t(fr6 fr6Var, tr6 tr6Var, long j, Object obj, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            obj = null;
        }
        return s(fr6Var, tr6Var, j2, obj, true, continuation);
    }

    public static List v(it4 it4Var) {
        String string = ((j2b) ((g2b) it4Var.b)).a.g.getString("app.currentProxyList", null);
        if (F(string)) {
            return Collections.emptyList();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    cd3 cd3VarA = cd3.a((JSONObject) jSONArray.get(i));
                    if (cd3VarA != null) {
                        arrayList.add(cd3VarA);
                    }
                } catch (JSONException e) {
                    udd.s("hhd", "parse proxy from string exception " + e.getMessage(), null);
                }
            }
            return arrayList;
        } catch (JSONException e2) {
            udd.s("hhd", "parse from string exception " + e2.getMessage(), null);
            return Collections.emptyList();
        }
    }

    public static final boolean y() {
        return Build.VERSION.SDK_INT <= 32 || ((Boolean) z0f.a.getValue()).booleanValue();
    }

    public abstract int B();

    public abstract int C();

    public abstract void K(i1 i1Var, i1 i1Var2);

    public abstract void L(i1 i1Var, Thread thread);

    public abstract boolean e(int i, int i2);

    public abstract boolean g(int i, int i2);

    public abstract boolean k(k1 k1Var, v0 v0Var, v0 v0Var2);

    public abstract boolean l(k1 k1Var, Object obj, Object obj2);

    public abstract boolean m(k1 k1Var, i1 i1Var, i1 i1Var2);

    public abstract void u(Rect rect, Rect rect2);

    public abstract v0 w(k1 k1Var);

    public abstract i1 x(k1 k1Var);

    public Object z(int i, int i2) {
        return null;
    }
}
