package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.recyclerview.widget.RecyclerView;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class hwf {
    public static final x3a a = new x3a(28, "DISK_USAGE");
    public static final s59 b = new s59();
    public static int c = 3;

    public static lg7 a(List list) {
        lg7 lg7Var = (lg7) list;
        lg7Var.e();
        lg7Var.c = true;
        return lg7Var.b > 0 ? lg7Var : lg7.o;
    }

    public static final int b(RecyclerView recyclerView, int i, int i2) {
        int width = (recyclerView.getWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
        if (width <= 0) {
            width = (recyclerView.getContext().getResources().getDisplayMetrics().widthPixels - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
        }
        int i3 = width - (i * i2);
        int i4 = i2 - 1;
        return i3 / (i4 >= 1 ? i4 : 1);
    }

    public static lg7 c() {
        return new lg7(10);
    }

    public static void d(Bitmap bitmap, int i) {
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = new int[12544];
        int i3 = 25;
        int i4 = 1;
        for (int i5 = 1; i5 < 256; i5++) {
            for (int i6 = 0; i6 < 49; i6++) {
                iArr2[i3] = i5;
                i3++;
            }
        }
        int[] iArr3 = new int[Math.max(width, height)];
        int i7 = 0;
        while (i7 < i) {
            int i8 = 0;
            while (true) {
                i2 = 24;
                if (i8 >= height) {
                    break;
                }
                int i9 = width * i8;
                i8++;
                int i10 = (i8 * width) - i4;
                int i11 = width + 24;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                for (int i16 = -24; i16 < i11; i16++) {
                    int i17 = i9 + i16;
                    if (i17 < i9) {
                        i17 = i9;
                    } else if (i17 > i10) {
                        i17 = i10;
                    }
                    int i18 = iArr[i17];
                    i12 += (i18 >> 16) & 255;
                    i13 += (i18 >> 8) & 255;
                    i14 += i18 & 255;
                    i15 += i18 >>> 24;
                    if (i16 >= 24) {
                        iArr3[i16 - 24] = (iArr2[i15] << 24) | (iArr2[i12] << 16) | (iArr2[i13] << 8) | iArr2[i14];
                        int i19 = (i16 - 48) + i9;
                        if (i19 < i9) {
                            i19 = i9;
                        } else if (i19 > i10) {
                            i19 = i10;
                        }
                        int i20 = iArr[i19];
                        i12 -= (i20 >> 16) & 255;
                        i13 -= (i20 >> 8) & 255;
                        i14 -= i20 & 255;
                        i15 -= i20 >>> 24;
                    }
                }
                System.arraycopy(iArr3, 0, iArr, i9, width);
                i4 = 1;
            }
            int i21 = 0;
            int i22 = 0;
            while (i22 < width) {
                int i23 = ((height - 1) * width) + i22;
                int i24 = i2 * width;
                int i25 = 48 * width;
                int i26 = i22 - i24;
                int i27 = i21;
                int i28 = i27;
                int i29 = i28;
                int i30 = i29;
                int i31 = i30;
                while (i26 <= i23 + i24) {
                    int i32 = iArr[i26 < i22 ? i22 : i26 > i23 ? i23 : i26];
                    i27 += (i32 >> 16) & 255;
                    i28 += (i32 >> 8) & 255;
                    i29 += i32 & 255;
                    i2 = 24;
                    i30 += i32 >>> 24;
                    if (i26 - i24 >= i22) {
                        iArr3[i31] = (iArr2[i30] << 24) | (iArr2[i27] << 16) | (iArr2[i28] << 8) | iArr2[i29];
                        i31++;
                        int i33 = i26 - i25;
                        if (i33 < i22) {
                            i33 = i22;
                        } else if (i33 > i23) {
                            i33 = i23;
                        }
                        int i34 = iArr[i33];
                        i27 -= (i34 >> 16) & 255;
                        i28 -= (i34 >> 8) & 255;
                        i29 -= i34 & 255;
                        i2 = 24;
                        i30 -= i34 >>> 24;
                    }
                    i26 += width;
                }
                int i35 = i22;
                for (int i36 = 0; i36 < height; i36++) {
                    iArr[i35] = iArr3[i36];
                    i35 += width;
                }
                i22++;
                i21 = 0;
            }
            i7++;
            i4 = 1;
        }
        bitmap.setPixels(iArr, 0, width, 0, 0, width, height);
    }

    public static int e(int i, int i2, Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    public static vn1 f(tn1 tn1Var) {
        sn1 sn1Var = new sn1();
        sn1Var.c = new lbc();
        vn1 vn1Var = new vn1(sn1Var);
        sn1Var.b = vn1Var;
        sn1Var.a = tn1Var.getClass();
        try {
            String strZ = tn1Var.z(sn1Var);
            if (strZ != null) {
                sn1Var.a = strZ;
            }
        } catch (Exception e) {
            vn1Var.b.j(e);
        }
        return vn1Var;
    }

    public static jn g(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        jn jnVarM;
        if (i(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new jn((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                jnVarM = jn.m(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            } catch (Exception unused) {
                jnVarM = null;
            }
            if (jnVarM != null) {
                return jnVarM;
            }
        }
        return new jn((Shader) null, (ColorStateList) null, 0);
    }

    public static String h(TypedArray typedArray, int i, int i2) {
        String string = typedArray.getString(i);
        return string == null ? typedArray.getString(i2) : string;
    }

    public static boolean i(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int j(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hwf.j(java.lang.String):int");
    }

    public static int k(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : -1;
    }

    public static boolean l(int i, String str) {
        return c <= i || Log.isLoggable(str, i);
    }

    public static tr8 m(ws8 ws8Var) {
        int iK;
        String strM;
        String strM2;
        try {
            iK = jjd.K(ws8Var);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
            iK = 0;
        }
        rr8 rr8Var = null;
        long jLongValue = 0;
        for (int i = 0; i < iK; i++) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th2) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
                Iterator it2 = uzc.a.iterator();
                while (it2.hasNext()) {
                    ((ny9) it2.next()).getClass();
                    ny9.a(th2);
                }
                int iT2 = hr1.t(m4b.a);
                if (iT2 != 0) {
                    if (iT2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th2;
                }
                strM = null;
            }
            if (hhd.f(strM, "userId")) {
                Long lValueOf = 0L;
                try {
                    lValueOf = Long.valueOf(jjd.J(ws8Var, 0L));
                } catch (Throwable th3) {
                    udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                    Iterator it3 = uzc.a.iterator();
                    while (it3.hasNext()) {
                        ((ny9) it3.next()).getClass();
                        ny9.a(th3);
                    }
                    int iT3 = hr1.t(m4b.a);
                    if (iT3 != 0) {
                        if (iT3 != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw th3;
                    }
                }
                jLongValue = lValueOf.longValue();
            } else if (hhd.f(strM, "reaction")) {
                wr8 wr8Var = wr8.c;
                try {
                    strM2 = jjd.M(ws8Var);
                } catch (Throwable th4) {
                    udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th4);
                    Iterator it4 = uzc.a.iterator();
                    while (it4.hasNext()) {
                        ((ny9) it4.next()).getClass();
                        ny9.a(th4);
                    }
                    int iT4 = hr1.t(m4b.a);
                    if (iT4 != 0) {
                        if (iT4 != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw th4;
                    }
                }
                if (strM2 == null) {
                    strM2 = "";
                }
                rr8Var = new rr8(wr8Var, strM2);
            } else {
                try {
                    ws8Var.z();
                } catch (Throwable th5) {
                    udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th5);
                    Iterator it5 = uzc.a.iterator();
                    while (it5.hasNext()) {
                        ((ny9) it5.next()).getClass();
                        ny9.a(th5);
                    }
                    int iT5 = hr1.t(m4b.a);
                    if (iT5 != 0) {
                        if (iT5 != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw th5;
                    }
                }
            }
        }
        if (rr8Var != null) {
            return new tr8(jLongValue, rr8Var);
        }
        throw new IllegalArgumentException("reaction is null");
    }

    public static void n(PackageInfo packageInfo, File file) throws IOException {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static TypedArray o(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static void r(t67 t67Var, Object obj) {
        if (obj == null || (obj instanceof String)) {
            String str = (String) obj;
            t1 t1Var = (t1) t67Var;
            if (str != null) {
                t1Var.i(str);
                return;
            } else {
                t1Var.c0();
                return;
            }
        }
        if (obj == JSONObject.NULL) {
            t67Var.c0();
            return;
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            t1 t1Var2 = (t1) t67Var;
            t1Var2.getClass();
            t1Var2.a(String.valueOf(zBooleanValue));
            return;
        }
        if ((obj instanceof Double) || (obj instanceof Float)) {
            ((t1) t67Var).d(((Number) obj).doubleValue());
            return;
        }
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof Byte)) {
            long jLongValue = ((Number) obj).longValue();
            t1 t1Var3 = (t1) t67Var;
            t1Var3.getClass();
            t1Var3.a(Long.toString(jLongValue));
            return;
        }
        if (obj instanceof JSONObject) {
            s(t67Var, (JSONObject) obj);
            return;
        }
        if (!(obj instanceof JSONArray)) {
            throw new IllegalArgumentException("Don't know how to write " + obj);
        }
        JSONArray jSONArray = (JSONArray) obj;
        t67Var.u();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            r(t67Var, jSONArray.opt(i));
        }
        t67Var.t();
    }

    public static void s(t67 t67Var, JSONObject jSONObject) {
        t67Var.s();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            t67Var.g0(next);
            r(t67Var, jSONObject.opt(next));
        }
        t67Var.q();
    }

    public static final e3 t() {
        e3 e3Var = new e3();
        e3Var.a = new AtomicReference(null);
        return e3Var;
    }

    public static final nf1 u(uxb uxbVar, boolean z) {
        int iOrdinal = uxbVar.ordinal();
        switch (uxbVar.ordinal()) {
            case 0:
                return new nf1(iOrdinal, new hge(r1a.t0));
            case 1:
                return new nf1(iOrdinal, new hge(r1a.r0));
            case 2:
                return new nf1(iOrdinal, new hge(r1a.C0));
            case 3:
                return new nf1(iOrdinal, new hge(r1a.u0));
            case 4:
                return new nf1(iOrdinal, new hge(r1a.s0));
            case 5:
                return new nf1(iOrdinal, new hge(r1a.z0));
            case 6:
                return new nf1(iOrdinal, new hge(r1a.A0));
            case 7:
                return new nf1(iOrdinal, new hge(r1a.B0));
            case 8:
                return new nf1(iOrdinal, new hge(r1a.y0));
            case 9:
                return new nf1(iOrdinal, new hge(r1a.x0));
            case 10:
                return new nf1(iOrdinal, z ? new hge(r1a.w0) : new hge(r1a.v0));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final void w(bve bveVar) {
        bveVar.e(v40.class, new cl(6));
    }

    public static final void x(bve bveVar) {
        bveVar.e(i5a.class, new y7b(27));
    }

    public static final void y(bve bveVar) {
        bveVar.c(z24.class, new w8d(5));
        bveVar.e(yv3.class, new n5b(27));
        bveVar.e(mqa.class, new n5b(28));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a2 A[FALL_THROUGH, PHI: r11
  0x01a2: PHI (r11v2 ur3) = (r11v1 ur3), (r11v1 ur3), (r11v1 ur3), (r11v1 ur3), (r11v3 ur3) binds: [B:87:0x013f, B:89:0x0145, B:91:0x0148, B:123:0x019f, B:124:0x01a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x028f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0141  */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void z(android.content.Context r17, java.util.concurrent.Executor r18, defpackage.tab r19, boolean r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hwf.z(android.content.Context, java.util.concurrent.Executor, tab, boolean):void");
    }

    public abstract void p(int i);

    public abstract void q(Typeface typeface, boolean z);

    public abstract void v();
}
