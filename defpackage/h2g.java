package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.media3.common.ParserException;
import androidx.recyclerview.widget.RecyclerView;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ScopeCoroutine;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class h2g implements jx4 {
    public static final x3a a = new x3a(28, "SAMPLED_TRACE");
    public static final u57 b = new u57(2);
    public static boolean c;

    public static void A(Drawable drawable, ColorStateList colorStateList) {
        um4.h(drawable, colorStateList);
    }

    public static void B(Drawable drawable, PorterDuff.Mode mode) {
        um4.i(drawable, mode);
    }

    public static boolean C(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    public static final Object D(ScopeCoroutine scopeCoroutine, ScopeCoroutine scopeCoroutine2, i26 i26Var) {
        Object r73Var;
        Object objMakeCompletingOnce$kotlinx_coroutines_core;
        try {
            ete.g(2, i26Var);
            r73Var = i26Var.invoke(scopeCoroutine2, scopeCoroutine);
        } catch (Throwable th) {
            r73Var = new r73(th, false);
        }
        pu3 pu3Var = pu3.a;
        if (r73Var == pu3Var || (objMakeCompletingOnce$kotlinx_coroutines_core = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(r73Var)) == j47.b) {
            return pu3Var;
        }
        if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof r73) {
            throw ((r73) objMakeCompletingOnce$kotlinx_coroutines_core).a;
        }
        return j47.a(objMakeCompletingOnce$kotlinx_coroutines_core);
    }

    public static final JSONArray E(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object objF : list) {
            if (objF instanceof List) {
                objF = E((List) objF);
            } else if (objF instanceof Map) {
                objF = F((Map) objF);
            }
            jSONArray.put(objF);
        }
        return jSONArray;
    }

    public static final JSONObject F(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof List) {
                value = E((List) value);
            } else if (value instanceof Map) {
                value = F((Map) value);
            }
            jSONObject.putOpt(String.valueOf(key), value);
        }
        return jSONObject;
    }

    public static boolean G(int i, ija ijaVar, boolean z) throws ParserException {
        if (ijaVar.a() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.a(null, "too short header: " + ijaVar.a());
        }
        if (ijaVar.u() != i) {
            if (z) {
                return false;
            }
            throw ParserException.a(null, "expected header type " + Integer.toHexString(i));
        }
        if (ijaVar.u() == 118 && ijaVar.u() == 111 && ijaVar.u() == 114 && ijaVar.u() == 98 && ijaVar.u() == 105 && ijaVar.u() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.a(null, "expected characters 'vorbis'");
    }

    public static Parcelable H(String str, Bundle bundle) {
        ClassLoader classLoader = h2g.class.getClassLoader();
        a24.o(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static void I(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        Parcelable parcelableH = H("MapOptions", bundle);
        if (parcelableH != null) {
            J(bundle2, "MapOptions", parcelableH);
        }
        Parcelable parcelableH2 = H("StreetViewPanoramaOptions", bundle);
        if (parcelableH2 != null) {
            J(bundle2, "StreetViewPanoramaOptions", parcelableH2);
        }
        Parcelable parcelableH3 = H("camera", bundle);
        if (parcelableH3 != null) {
            J(bundle2, "camera", parcelableH3);
        }
        if (bundle.containsKey("position")) {
            bundle2.putString("position", bundle.getString("position"));
        }
        if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
            bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        }
    }

    public static void J(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = h2g.class.getClassLoader();
        a24.o(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }

    public static uyc a(String str, d8 d8Var, syc[] sycVarArr) {
        if (!(!h0e.c0(str))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        }
        if (!(!d8Var.equals(t0e.f))) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead".toString());
        }
        bd4 bd4Var = new bd4(str);
        return new uyc(str, d8Var, ((ArrayList) bd4Var.o).size(), cs.g0(sycVarArr), bd4Var);
    }

    public static boolean b(ela[] elaVarArr, ela[] elaVarArr2) {
        if (elaVarArr == null || elaVarArr2 == null || elaVarArr.length != elaVarArr2.length) {
            return false;
        }
        for (int i = 0; i < elaVarArr.length; i++) {
            ela elaVar = elaVarArr[i];
            char c2 = elaVar.a;
            ela elaVar2 = elaVarArr2[i];
            if (c2 != elaVar2.a || elaVar.b.length != elaVar2.b.length) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v7, types: [kcc] */
    public static void c(View view, pda pdaVar) {
        Object[] spans;
        dyc kccVar;
        int i = 2;
        int i2 = 0;
        int i3 = 1;
        dyc dycVar = pw4.a;
        if (view instanceof mhe) {
            ((mhe) view).onThemeChanged(pdaVar);
            return;
        }
        Collection linkedHashSet = null;
        if (!(view instanceof RecyclerView)) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                CharSequence text = textView.getText();
                Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
                if (spanned == null || (spans = spanned.getSpans(0, textView.getText().length(), Object.class)) == null) {
                    return;
                }
                int length = spans.length;
                while (i2 < length) {
                    Object obj = spans[i2];
                    mhe mheVar = obj instanceof mhe ? (mhe) obj : null;
                    if (mheVar != null) {
                        mheVar.onThemeChanged(pdaVar);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        boolean z = false;
        for (int i4 = 0; i4 < itemDecorationCount; i4++) {
            int itemDecorationCount2 = recyclerView.getItemDecorationCount();
            if (i4 < 0 || i4 >= itemDecorationCount2) {
                throw new IndexOutOfBoundsException(i4 + " is an invalid index for size " + itemDecorationCount2);
            }
            Object obj2 = (l6c) recyclerView.H0.get(i4);
            mhe mheVar2 = obj2 instanceof mhe ? (mhe) obj2 : null;
            if (mheVar2 != null) {
                mheVar2.onThemeChanged(pdaVar);
                z = true;
            }
        }
        if (z) {
            recyclerView.Y();
        }
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            t6c t6cVar = (t6c) declaredField.get(recyclerView);
            Field declaredField2 = t6c.class.getDeclaredField("a");
            declaredField2.setAccessible(true);
            Object obj3 = declaredField2.get(t6cVar);
            List list = obj3 instanceof List ? (List) obj3 : null;
            List list2 = hw4.a;
            if (list == null) {
                list = list2;
            }
            Field declaredField3 = t6c.class.getDeclaredField("c");
            declaredField3.setAccessible(true);
            Object obj4 = declaredField3.get(t6cVar);
            List list3 = obj4 instanceof List ? (List) obj4 : null;
            if (list3 != null) {
                list2 = list3;
            }
            f6c adapter = recyclerView.getAdapter();
            if (adapter != null) {
                fz6 fz6VarS = gwf.S(0, adapter.j());
                linkedHashSet = new LinkedHashSet();
                Iterator it = fz6VarS.iterator();
                while (((ez6) it).c) {
                    linkedHashSet.add(Integer.valueOf(adapter.l(((ez6) it).a())));
                }
            }
            if (linkedHashSet == null) {
                linkedHashSet = qw4.a;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                b7c recycledView = recyclerView.getRecycledViewPool().getRecycledView(iIntValue);
                u23.L(arrayList, recycledView == null ? dycVar : new ij4(new ke(6, recycledView), i3, new q8(iIntValue, i2, recyclerView)));
            }
            kccVar = new vqe(myc.P(cs.K(new dyc[]{myc.P(cs.K(new List[]{list, list2}), x51.x0), new es(i, arrayList)}), x51.w0), new o8(i3));
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (!(kccVar instanceof kcc)) {
            dycVar = kccVar;
        }
        myc.J(myc.R(hhd.Q(dycVar, new o8(i2), new p8(i2, pdaVar)), new p8(i3, pdaVar)));
    }

    public static float[] d(int i, float[] fArr) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:44:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0095 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.ela[] e(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2g.e(java.lang.String):ela[]");
    }

    public static Path f(String str) {
        Path path = new Path();
        try {
            u(e(str), path);
            return path;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error in parsing ".concat(str), e);
        }
    }

    public static ela[] g(ela[] elaVarArr) {
        ela[] elaVarArr2 = new ela[elaVarArr.length];
        for (int i = 0; i < elaVarArr.length; i++) {
            elaVarArr2[i] = new ela(elaVarArr[i]);
        }
        return elaVarArr2;
    }

    public static final void h(File file) throws IOException {
        if (!file.exists() || ng5.J(file)) {
            return;
        }
        throw new IOException("Can't delete " + file);
    }

    public static boolean i() {
        Context context;
        SharedPreferences sharedPreferences;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            ih5.b();
            ih5 ih5VarB = ih5.b();
            ih5VarB.a();
            context = ih5VarB.a;
            sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        } catch (PackageManager.NameNotFoundException | IllegalStateException unused) {
        }
        if (sharedPreferences.contains("export_to_big_query")) {
            return sharedPreferences.getBoolean("export_to_big_query", false);
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
            return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
        }
        return false;
    }

    public static Map j(wwc wwcVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB0 = wwcVar.b0();
        while (itB0.hasNext()) {
            Object objV = wwcVar.V(itB0.next());
            Object j7cVar = linkedHashMap.get(objV);
            if (j7cVar == null && !linkedHashMap.containsKey(objV)) {
                j7cVar = new j7c();
            }
            j7c j7cVar2 = (j7c) j7cVar;
            j7cVar2.a++;
            linkedHashMap.put(objV, j7cVar2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if ((entry instanceof z67) && !(entry instanceof c77)) {
                ete.b0(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry.setValue(Integer.valueOf(((j7c) entry.getValue()).a));
        }
        ete.f(linkedHashMap);
        return linkedHashMap;
    }

    public static TextDirectionHeuristic k(efe efeVar) {
        return efeVar == gfe.a ? TextDirectionHeuristics.LTR : efeVar == gfe.b ? TextDirectionHeuristics.RTL : efeVar == gfe.c ? TextDirectionHeuristics.FIRSTSTRONG_LTR : efeVar == gfe.d ? TextDirectionHeuristics.FIRSTSTRONG_RTL : efeVar == gfe.e ? TextDirectionHeuristics.ANYRTL_LTR : efeVar == ffe.c ? TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.FIRSTSTRONG_LTR;
    }

    public static final ju3 l(aec aecVar) {
        Map map = aecVar.k;
        Object objR = map.get("QueryDispatcher");
        if (objR == null) {
            Executor executor = aecVar.b;
            if (executor == null) {
                executor = null;
            }
            objR = kjd.r(executor);
            map.put("QueryDispatcher", objR);
        }
        return (ju3) objR;
    }

    public static final ju3 m(aec aecVar) {
        Map map = aecVar.k;
        Object objR = map.get("TransactionDispatcher");
        if (objR == null) {
            qm qmVar = aecVar.c;
            if (qmVar == null) {
                qmVar = null;
            }
            objR = kjd.r(qmVar);
            map.put("TransactionDispatcher", objR);
        }
        return (ju3) objR;
    }

    public static int n(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static final int o(int i) {
        if (i == 0) {
            return 0;
        }
        return Color.parseColor(String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i & 16777215)}, 1)));
    }

    public static boolean p(int i) {
        return (i & 32768) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void q(android.content.Intent r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2g.q(android.content.Intent):void");
    }

    public static void r(String str, Bundle bundle) {
        try {
            ih5.b();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException unused) {
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException unused2) {
                }
            }
            String str2 = wq3.q(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            ih5 ih5VarB = ih5.b();
            ih5VarB.a();
            hr1.r(ih5VarB.d.a(cd.class));
        } catch (IllegalStateException unused3) {
        }
    }

    public static final String s(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (iu7.G(cCharAt)) {
                sb.append(cCharAt);
            } else {
                sb.append('*');
            }
        }
        return sb.toString();
    }

    public static final void t(File file) {
        if (!file.exists()) {
            if (file.mkdirs()) {
                return;
            }
            throw new IOException("Can't create " + file);
        }
        if (file.isDirectory()) {
            return;
        }
        throw new IOException(file + " is not a directory");
    }

    public static void u(ela[] elaVarArr, Path path) {
        int i;
        int i2;
        char c2;
        int i3;
        int i4;
        ela elaVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        ela[] elaVarArr2 = elaVarArr;
        int i5 = 6;
        float[] fArr = new float[6];
        int length = elaVarArr2.length;
        int i6 = 0;
        char c3 = 'm';
        while (i6 < length) {
            ela elaVar2 = elaVarArr2[i6];
            char c4 = elaVar2.a;
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr[2];
            float f16 = fArr[3];
            float f17 = fArr[4];
            float f18 = fArr[5];
            switch (c4) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = i5;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f17, f18);
                    f13 = f17;
                    f15 = f13;
                    f14 = f18;
                    f16 = f14;
                default:
                    i = 2;
                    break;
            }
            float f19 = f17;
            float f20 = f18;
            float f21 = f13;
            float f22 = f14;
            int i7 = 0;
            while (true) {
                float[] fArr2 = elaVar2.b;
                if (i7 < fArr2.length) {
                    if (c4 != 'A') {
                        if (c4 != 'C') {
                            if (c4 == 'H') {
                                i2 = i7;
                                c2 = c4;
                                i3 = i6;
                                i4 = length;
                                elaVar = elaVar2;
                                path.lineTo(fArr2[i2], f22);
                                f21 = fArr2[i2];
                            } else if (c4 == 'Q') {
                                i2 = i7;
                                c2 = c4;
                                i3 = i6;
                                i4 = length;
                                elaVar = elaVar2;
                                float f23 = fArr2[i2];
                                int i8 = i2 + 1;
                                float f24 = fArr2[i8];
                                int i9 = i2 + 2;
                                int i10 = i2 + 3;
                                path.quadTo(f23, f24, fArr2[i9], fArr2[i10]);
                                f = fArr2[i2];
                                f2 = fArr2[i8];
                                f21 = fArr2[i9];
                                f22 = fArr2[i10];
                            } else if (c4 == 'V') {
                                i2 = i7;
                                c2 = c4;
                                i3 = i6;
                                i4 = length;
                                elaVar = elaVar2;
                                path.lineTo(f21, fArr2[i2]);
                                f22 = fArr2[i2];
                            } else if (c4 != 'a') {
                                if (c4 != 'c') {
                                    if (c4 != 'h') {
                                        if (c4 == 'q') {
                                            i2 = i7;
                                            float f25 = f22;
                                            float f26 = f21;
                                            int i11 = i2 + 1;
                                            int i12 = i2 + 2;
                                            int i13 = i2 + 3;
                                            path.rQuadTo(fArr2[i2], fArr2[i11], fArr2[i12], fArr2[i13]);
                                            float f27 = f26 + fArr2[i2];
                                            float f28 = fArr2[i11] + f25;
                                            float f29 = f26 + fArr2[i12];
                                            f22 = f25 + fArr2[i13];
                                            f16 = f28;
                                            f15 = f27;
                                            c2 = c4;
                                            i3 = i6;
                                            i4 = length;
                                            f21 = f29;
                                        } else if (c4 == 'v') {
                                            i2 = i7;
                                            path.rLineTo(0.0f, fArr2[i2]);
                                            f22 += fArr2[i2];
                                        } else if (c4 == 'L') {
                                            i2 = i7;
                                            int i14 = i2 + 1;
                                            path.lineTo(fArr2[i2], fArr2[i14]);
                                            f21 = fArr2[i2];
                                            f22 = fArr2[i14];
                                        } else if (c4 == 'M') {
                                            i2 = i7;
                                            f21 = fArr2[i2];
                                            f22 = fArr2[i2 + 1];
                                            if (i2 > 0) {
                                                path.lineTo(f21, f22);
                                            } else {
                                                path.moveTo(f21, f22);
                                                f20 = f22;
                                                f19 = f21;
                                            }
                                        } else if (c4 == 'S') {
                                            i2 = i7;
                                            float f30 = f22;
                                            float f31 = f21;
                                            if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                                f7 = (f30 * 2.0f) - f16;
                                                f8 = (f31 * 2.0f) - f15;
                                            } else {
                                                f8 = f31;
                                                f7 = f30;
                                            }
                                            int i15 = i2 + 1;
                                            int i16 = i2 + 2;
                                            int i17 = i2 + 3;
                                            path.cubicTo(f8, f7, fArr2[i2], fArr2[i15], fArr2[i16], fArr2[i17]);
                                            float f32 = fArr2[i2];
                                            float f33 = fArr2[i15];
                                            f21 = fArr2[i16];
                                            f22 = fArr2[i17];
                                            f16 = f33;
                                            f15 = f32;
                                        } else if (c4 == 'T') {
                                            i2 = i7;
                                            float f34 = f22;
                                            float f35 = f21;
                                            if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                                f3 = (f35 * 2.0f) - f15;
                                                f4 = (f34 * 2.0f) - f16;
                                            } else {
                                                f3 = f35;
                                                f4 = f34;
                                            }
                                            int i18 = i2 + 1;
                                            path.quadTo(f3, f4, fArr2[i2], fArr2[i18]);
                                            f5 = fArr2[i2];
                                            f6 = fArr2[i18];
                                        } else if (c4 == 'l') {
                                            i2 = i7;
                                            int i19 = i2 + 1;
                                            path.rLineTo(fArr2[i2], fArr2[i19]);
                                            f21 += fArr2[i2];
                                            f22 += fArr2[i19];
                                        } else if (c4 == 'm') {
                                            i2 = i7;
                                            float f36 = fArr2[i2];
                                            f21 += f36;
                                            float f37 = fArr2[i2 + 1];
                                            f22 += f37;
                                            if (i2 > 0) {
                                                path.rLineTo(f36, f37);
                                            } else {
                                                path.rMoveTo(f36, f37);
                                                f20 = f22;
                                                f19 = f21;
                                            }
                                        } else if (c4 == 's') {
                                            if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                                float f38 = f21 - f15;
                                                f9 = f22 - f16;
                                                f10 = f38;
                                            } else {
                                                f9 = 0.0f;
                                                f10 = 0.0f;
                                            }
                                            int i20 = i7 + 1;
                                            int i21 = i7 + 2;
                                            int i22 = i7 + 3;
                                            i2 = i7;
                                            float f39 = f22;
                                            float f40 = f21;
                                            path.rCubicTo(f10, f9, fArr2[i7], fArr2[i20], fArr2[i21], fArr2[i22]);
                                            f3 = f40 + fArr2[i2];
                                            f4 = f39 + fArr2[i20];
                                            f5 = f40 + fArr2[i21];
                                            f6 = fArr2[i22] + f39;
                                        } else if (c4 != 't') {
                                            i2 = i7;
                                        } else {
                                            if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                                f11 = f21 - f15;
                                                f12 = f22 - f16;
                                            } else {
                                                f12 = 0.0f;
                                                f11 = 0.0f;
                                            }
                                            int i23 = i7 + 1;
                                            path.rQuadTo(f11, f12, fArr2[i7], fArr2[i23]);
                                            float f41 = f11 + f21;
                                            float f42 = f12 + f22;
                                            f21 += fArr2[i7];
                                            f22 += fArr2[i23];
                                            f16 = f42;
                                            i2 = i7;
                                            c2 = c4;
                                            i3 = i6;
                                            i4 = length;
                                            f15 = f41;
                                        }
                                        elaVar = elaVar2;
                                    } else {
                                        i2 = i7;
                                        path.rLineTo(fArr2[i2], 0.0f);
                                        f21 += fArr2[i2];
                                    }
                                    c2 = c4;
                                    i3 = i6;
                                    i4 = length;
                                    elaVar = elaVar2;
                                } else {
                                    i2 = i7;
                                    float f43 = f22;
                                    float f44 = f21;
                                    int i24 = i2 + 2;
                                    int i25 = i2 + 3;
                                    int i26 = i2 + 4;
                                    int i27 = i2 + 5;
                                    path.rCubicTo(fArr2[i2], fArr2[i2 + 1], fArr2[i24], fArr2[i25], fArr2[i26], fArr2[i27]);
                                    f3 = f44 + fArr2[i24];
                                    f4 = f43 + fArr2[i25];
                                    f5 = f44 + fArr2[i26];
                                    f6 = fArr2[i27] + f43;
                                }
                                f16 = f4;
                                f15 = f3;
                                c2 = c4;
                                i3 = i6;
                                i4 = length;
                                f21 = f5;
                                f22 = f6;
                                elaVar = elaVar2;
                            } else {
                                i2 = i7;
                                float f45 = f22;
                                float f46 = f21;
                                int i28 = i2 + 5;
                                int i29 = i2 + 6;
                                c2 = c4;
                                i4 = length;
                                elaVar = elaVar2;
                                i3 = i6;
                                ela.a(path, f46, f45, fArr2[i28] + f46, fArr2[i29] + f45, fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                                f21 = f46 + fArr2[i28];
                                f22 = f45 + fArr2[i29];
                            }
                            i7 = i2 + i;
                            elaVar2 = elaVar;
                            length = i4;
                            c3 = c2;
                            c4 = c3;
                            i6 = i3;
                        } else {
                            i2 = i7;
                            c2 = c4;
                            i3 = i6;
                            i4 = length;
                            elaVar = elaVar2;
                            int i30 = i2 + 2;
                            int i31 = i2 + 3;
                            int i32 = i2 + 4;
                            int i33 = i2 + 5;
                            path.cubicTo(fArr2[i2], fArr2[i2 + 1], fArr2[i30], fArr2[i31], fArr2[i32], fArr2[i33]);
                            f21 = fArr2[i32];
                            f22 = fArr2[i33];
                            f = fArr2[i30];
                            f2 = fArr2[i31];
                        }
                        f15 = f;
                        f16 = f2;
                        i7 = i2 + i;
                        elaVar2 = elaVar;
                        length = i4;
                        c3 = c2;
                        c4 = c3;
                        i6 = i3;
                    } else {
                        i2 = i7;
                        c2 = c4;
                        i3 = i6;
                        i4 = length;
                        elaVar = elaVar2;
                        int i34 = i2 + 5;
                        int i35 = i2 + 6;
                        ela.a(path, f21, f22, fArr2[i34], fArr2[i35], fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                        f21 = fArr2[i34];
                        f22 = fArr2[i35];
                    }
                    f16 = f22;
                    f15 = f21;
                    i7 = i2 + i;
                    elaVar2 = elaVar;
                    length = i4;
                    c3 = c2;
                    c4 = c3;
                    i6 = i3;
                }
            }
            fArr[0] = f21;
            fArr[1] = f22;
            fArr[2] = f15;
            fArr[3] = f16;
            fArr[4] = f19;
            fArr[5] = f20;
            c3 = elaVar2.a;
            i6++;
            elaVarArr2 = elaVarArr;
            length = length;
            i5 = 6;
        }
    }

    public static a39 v(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            int i2 = oze.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                ez3.j0("Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(oua.a(new ija(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e) {
                    ez3.k0("Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new vdf(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new a39(arrayList);
    }

    public static final void w(dy dyVar, bk bkVar) {
        DataInputStream dataInputStream;
        qe4 qe4Var;
        Object objValueOf;
        FileInputStream fileInputStreamC = dyVar.c();
        if (fileInputStreamC != null) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStreamC, 8192);
            try {
                dataInputStream = new DataInputStream(bufferedInputStream);
                try {
                    qe4Var = new qe4(29);
                } finally {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    urd.l(bufferedInputStream, th);
                    throw th2;
                }
            }
            while (dataInputStream.available() > 0) {
                String utf = dataInputStream.readUTF();
                int unsignedByte = dataInputStream.readUnsignedByte();
                dte.b.getClass();
                switch (((dte) ju7.Q(dte.c, Integer.valueOf(unsignedByte))).ordinal()) {
                    case 0:
                        objValueOf = Integer.valueOf(dataInputStream.readInt());
                        continue;
                        bkVar.invoke(utf, objValueOf);
                    case 1:
                        objValueOf = Float.valueOf(dataInputStream.readFloat());
                        continue;
                        bkVar.invoke(utf, objValueOf);
                    case 2:
                        objValueOf = Long.valueOf(dataInputStream.readLong());
                        continue;
                        bkVar.invoke(utf, objValueOf);
                    case 3:
                        objValueOf = dataInputStream.readUTF();
                        continue;
                        bkVar.invoke(utf, objValueOf);
                    case 4:
                        objValueOf = a06.J(dataInputStream.readUTF());
                        continue;
                        bkVar.invoke(utf, objValueOf);
                    case 5:
                        objValueOf = Boolean.valueOf(dataInputStream.readBoolean());
                        continue;
                        bkVar.invoke(utf, objValueOf);
                    case 6:
                        objValueOf = ct0.F(dataInputStream, qe4Var);
                        continue;
                        bkVar.invoke(utf, objValueOf);
                    case 7:
                        objValueOf = a06.J(ct0.F(dataInputStream, qe4Var));
                        continue;
                        bkVar.invoke(utf, objValueOf);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
            urd.l(dataInputStream, null);
            urd.l(bufferedInputStream, null);
        }
    }

    public static c9 x(ija ijaVar, boolean z, boolean z2) throws ParserException {
        if (z) {
            G(3, ijaVar, false);
        }
        ijaVar.s((int) ijaVar.l(), f22.c);
        long jL = ijaVar.l();
        String[] strArr = new String[(int) jL];
        for (int i = 0; i < jL; i++) {
            strArr[i] = ijaVar.s((int) ijaVar.l(), f22.c);
        }
        if (z2 && (ijaVar.u() & 1) == 0) {
            throw ParserException.a(null, "framing bit expected to be set");
        }
        return new c9(27, strArr);
    }

    public static final void y(File file, File file2) throws IOException {
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("Can't rename " + file + " to " + file2);
    }

    public static void z(Drawable drawable, int i) {
        um4.g(drawable, i);
    }
}
