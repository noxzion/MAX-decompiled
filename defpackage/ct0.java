package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Space;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import org.apache.http.HttpStatus;
import org.apache.http.cookie.ClientCookie;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public abstract class ct0 {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, MultiFileUploader.MSG_TRY_UPLOAD_NEXT, 1000, 960, 800, 800, 480, HttpStatus.SC_BAD_REQUEST, HttpStatus.SC_BAD_REQUEST, 2048};
    public static final o36 b = new o36();
    public static final hk9 c = new hk9(16);

    public static ch7 A(ch7 ch7Var) {
        ch7Var.getClass();
        return ch7Var.isDone() ? ch7Var : hwf.f(new n36(ch7Var, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.x3 B(defpackage.wx1 r9) {
        /*
            r0 = 16
            int r1 = r9.i(r0)
            int r0 = r9.i(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r9.i(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r1 = 2
            int r2 = r9.i(r1)
            r4 = 3
            if (r2 != r4) goto L32
        L29:
            r9.i(r1)
            boolean r2 = r9.h()
            if (r2 != 0) goto L29
        L32:
            r2 = 10
            int r2 = r9.i(r2)
            boolean r5 = r9.h()
            if (r5 == 0) goto L47
            int r5 = r9.i(r4)
            if (r5 <= 0) goto L47
            r9.t(r1)
        L47:
            boolean r5 = r9.h()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r5 == 0) goto L55
            r5 = r7
            goto L56
        L55:
            r5 = r6
        L56:
            int r9 = r9.i(r3)
            int[] r8 = defpackage.ct0.a
            if (r5 != r6) goto L65
            r6 = 13
            if (r9 != r6) goto L65
            r9 = r8[r9]
            goto L93
        L65:
            if (r5 != r7) goto L92
            r6 = 14
            if (r9 >= r6) goto L92
            r6 = r8[r9]
            int r2 = r2 % 5
            r7 = 1
            r8 = 8
            if (r2 == r7) goto L8b
            r7 = 11
            if (r2 == r1) goto L86
            if (r2 == r4) goto L8b
            if (r2 == r3) goto L7d
            goto L90
        L7d:
            if (r9 == r4) goto L83
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
        L83:
            int r9 = r6 + 1
            goto L93
        L86:
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
            goto L83
        L8b:
            if (r9 == r4) goto L83
            if (r9 != r8) goto L90
            goto L83
        L90:
            r9 = r6
            goto L93
        L92:
            r9 = 0
        L93:
            x3 r1 = new x3
            r1.<init>(r5, r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct0.B(wx1):x3");
    }

    public static void C(ch7 ch7Var, sn1 sn1Var) {
        D(true, ch7Var, sn1Var, pa2.j());
    }

    public static void D(boolean z, ch7 ch7Var, sn1 sn1Var, mh4 mh4Var) {
        ch7Var.getClass();
        sn1Var.getClass();
        mh4Var.getClass();
        a(ch7Var, new b2b(sn1Var), mh4Var);
        if (z) {
            sn1Var.a(new re(27, ch7Var), pa2.j());
        }
    }

    public static int E(int i, ija ijaVar) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return ijaVar.u() + 1;
            case 7:
                return ijaVar.A() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case Protos.Attaches.Attach.PRESENT /* 12 */:
            case 13:
            case Protos.Attaches.Attach.LOCATION /* 14 */:
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String F(java.io.DataInputStream r10, defpackage.qe4 r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct0.F(java.io.DataInputStream, qe4):java.lang.String");
    }

    public static final Object G(Object obj) {
        return obj instanceof r73 ? new kcc(((r73) obj).a) : obj;
    }

    public static int H(int i, int i2, Context context) {
        TypedValue typedValueD = bm3.D(context, i);
        return (typedValueD == null || typedValueD.type != 16) ? i2 : typedValueD.data;
    }

    public static TimeInterpolator I(Context context, int i, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!z(strValueOf, "cubic-bezier") && !z(strValueOf, ClientCookie.PATH_ATTR)) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!z(strValueOf, "cubic-bezier")) {
            if (z(strValueOf, ClientCookie.PATH_ATTR)) {
                return dla.c(h2g.f(strValueOf.substring(5, strValueOf.length() - 1)));
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
        if (strArrSplit.length == 4) {
            return dla.b(p(0, strArrSplit), p(1, strArrSplit), p(2, strArrSplit), p(3, strArrSplit));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    public static final void J(xy2 xy2Var, Object obj, String str, Integer num) {
        try {
            Field declaredField = xy2Var.a().getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, num);
        } catch (Throwable unused) {
        }
    }

    public static og7 K(ArrayList arrayList) {
        return new og7(new ArrayList(arrayList), false, pa2.j());
    }

    public static final Object L(Object obj, u16 u16Var) {
        Throwable thA = mcc.a(obj);
        return thA == null ? u16Var != null ? new s73(obj, u16Var) : obj : new r73(thA, false);
    }

    public static String M(int i) {
        switch (i) {
            case 0:
                return "eof";
            case 34:
                return "string";
            case 39:
                return "name";
            case 44:
                return "`,`";
            case 49:
                return "number";
            case 58:
                return "`:`";
            case 91:
                return "`[`";
            case 93:
                return "`]`";
            case 98:
                return "boolean";
            case 110:
                return "null";
            case 123:
                return "`{`";
            case 125:
                return "`}`";
            default:
                throw new AssertionError();
        }
    }

    public static oy1 N(ch7 ch7Var, au auVar, Executor executor) {
        oy1 oy1Var = new oy1(auVar, ch7Var);
        ch7Var.c(oy1Var, executor);
        return oy1Var;
    }

    public static final void O(bve bveVar) {
        bveVar.c(z24.class, new y7b(28));
        bveVar.e(w76.class, new n5b(25));
        bveVar.e(sab.class, new n5b(26));
    }

    public static final void P(bve bveVar) {
        bveVar.c(z24.class, new w8d(6));
    }

    public static final void Q(DataOutputStream dataOutputStream, String str, dte dteVar) throws IOException {
        dataOutputStream.writeUTF(str);
        dataOutputStream.writeByte(dteVar.a);
    }

    public static final void R(DataOutputStream dataOutputStream, String str, dte dteVar, dte dteVar2, String str2, qe4 qe4Var) throws IOException {
        int i;
        if (str2.length() < 21845) {
            Q(dataOutputStream, str, dteVar);
            dataOutputStream.writeUTF(str2);
            return;
        }
        Q(dataOutputStream, str, dteVar2);
        int length = str2.length();
        char[] cArr = (char[]) qe4Var.b;
        int length2 = cArr.length;
        if (length2 < length) {
            do {
                length2 <<= 1;
            } while (length2 < length);
            cArr = new char[length2];
            qe4Var.b = cArr;
        }
        str2.getChars(0, length, cArr, 0);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = 3;
            if (i2 >= length) {
                break;
            }
            char c2 = cArr[i2];
            if (c2 <= 127) {
                i = 1;
            } else if (c2 <= 2047) {
                i = 2;
            }
            i3 += i;
            i2++;
        }
        int iA = dteVar2.a();
        byte[] bArr = (byte[]) qe4Var.c;
        if (i3 <= 127) {
            bArr[0] = (byte) (iA | 8);
            bArr[1] = (byte) i3;
            i = 2;
        } else if (i3 <= 32767) {
            bArr[0] = (byte) (iA | 9);
            bArr[1] = (byte) (i3 >> 8);
            bArr[2] = (byte) i3;
        } else {
            bArr[0] = (byte) (iA | 10);
            bArr[1] = (byte) (i3 >> 24);
            bArr[2] = (byte) ((i3 >> 16) & 255);
            bArr[3] = (byte) ((i3 >> 8) & 255);
            bArr[4] = (byte) i3;
            i = 5;
        }
        dataOutputStream.write(bArr, 0, i);
        byte[] bArr2 = (byte[]) qe4Var.c;
        int length3 = bArr2.length;
        if (length3 < i3) {
            do {
                length3 <<= 1;
            } while (length3 < i3);
            bArr2 = new byte[length3];
            qe4Var.c = bArr2;
        }
        if (length == i3) {
            for (int i4 = 0; i4 < length; i4++) {
                bArr2[i4] = (byte) cArr[i4];
            }
        } else {
            int i5 = 0;
            for (int i6 = 0; i6 < length; i6++) {
                char c3 = cArr[i6];
                if (c3 <= 127) {
                    bArr2[i5] = (byte) c3;
                    i5++;
                } else if (c3 <= 2047) {
                    int i7 = i5 + 1;
                    bArr2[i5] = (byte) ((c3 >> 6) | 192);
                    i5 += 2;
                    bArr2[i7] = (byte) ((c3 & '?') | 128);
                } else {
                    bArr2[i5] = (byte) ((c3 >> '\f') | 224);
                    int i8 = i5 + 2;
                    bArr2[i5 + 1] = (byte) (((c3 >> 6) & 63) | 128);
                    i5 += 3;
                    bArr2[i8] = (byte) ((c3 & '?') | 128);
                }
            }
        }
        dataOutputStream.write(bArr2, 0, i3);
    }

    public static void a(ch7 ch7Var, i36 i36Var, Executor executor) {
        i36Var.getClass();
        ch7Var.c(new q36(ch7Var, 0, i36Var), executor);
    }

    public static og7 b(Collection collection) {
        return new og7(new ArrayList(collection), true, pa2.j());
    }

    public static final boolean c(Uri uri, Uri uri2) {
        if (uri == null || uri2 == null) {
            return false;
        }
        return o23.c0(uri.getPathSegments(), "/", null, null, null, 62).equals(o23.c0(uri2.getPathSegments(), "/", null, null, null, 62));
    }

    public static int d(int i) {
        if (i < 3) {
            ete.l(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(i / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(defpackage.ija r20, defpackage.ti5 r21, int r22, defpackage.le4 r23) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct0.e(ija, ti5, int, le4):boolean");
    }

    public static boolean f(byte[] bArr, String str) {
        if (bArr.length != str.length()) {
            return false;
        }
        Iterable fz6Var = new fz6(0, bArr.length - 1, 1);
        if (!(fz6Var instanceof Collection) || !((Collection) fz6Var).isEmpty()) {
            Iterator it = fz6Var.iterator();
            while (((ez6) it).c) {
                int iA = ((ez6) it).a();
                if (((byte) str.charAt(iA)) != bArr[iA]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final x66 g(ge1 ge1Var, boolean z) {
        try {
            return x87.l(ge1Var, new JSONObject().put("sdk", new JSONObject().put("type", "bad-net").put("value", z)));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static final void h(sz5 sz5Var) {
        lg7 lg7VarC = hwf.c();
        Cursor cursorQ0 = sz5Var.q0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorQ0.moveToNext()) {
            try {
                lg7VarC.add(cursorQ0.getString(0));
            } finally {
            }
        }
        urd.l(cursorQ0, null);
        ListIterator listIterator = hwf.a(lg7VarC).listIterator(0);
        while (true) {
            jg7 jg7Var = (jg7) listIterator;
            if (!jg7Var.hasNext()) {
                return;
            }
            String str = (String) jg7Var.next();
            if (p0e.Q(str, "room_fts_content_sync_", false)) {
                sz5Var.U("DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final void i() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new wn1("Methods that affect the view hierarchy can can only be called from the main thread.");
        }
    }

    public static boolean j(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x04ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.xe6 k(defpackage.et1 r12) {
        /*
            Method dump skipped, instructions count: 1394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct0.k(et1):xe6");
    }

    public static void l(int i, yze yzeVar) {
        yzeVar.E(7);
        byte[] bArr = yzeVar.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    public static Object m(Future future) {
        e07.p("Future was expected to be done, " + future, future.isDone());
        return s(future);
    }

    public static final ObjectAnimator n(View view, boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        objectAnimatorOfFloat.addListener(new ag(view, z));
        return objectAnimatorOfFloat;
    }

    public static void o(InputStream inputStream) throws IOException {
        inputStream.read();
        inputStream.read();
        inputStream.read();
        inputStream.read();
    }

    public static float p(int i, String[] strArr) throws NumberFormatException {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    public static ValueAnimator q(Space space, ks3 ks3Var, ks3 ks3Var2, int i) {
        if ((i & 1) != 0) {
            ks3Var = null;
        }
        if ((i & 2) != 0) {
            ks3Var2 = null;
        }
        lg7 lg7VarC = hwf.c();
        if (ks3Var != null) {
            int i2 = ks3Var.b - ks3Var.f;
            ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i3 = ((ks3Var.a ? 1 : -1) * i2) + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
            ViewGroup.LayoutParams layoutParams2 = space.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            lg7VarC.add(PropertyValuesHolder.ofInt("top", marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0, i3));
        }
        if (ks3Var2 != null) {
            int i4 = ks3Var2.b - ks3Var2.f;
            ViewGroup.LayoutParams layoutParams3 = space.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int i5 = ((ks3Var2.a ? 1 : -1) * i4) + (marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
            ViewGroup.LayoutParams layoutParams4 = space.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            lg7VarC.add(PropertyValuesHolder.ofInt("bottom", marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0, i5));
        }
        PropertyValuesHolder[] propertyValuesHolderArr = (PropertyValuesHolder[]) hwf.a(lg7VarC).toArray(new PropertyValuesHolder[0]);
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder((PropertyValuesHolder[]) Arrays.copyOf(propertyValuesHolderArr, propertyValuesHolderArr.length));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new zf(space, 0));
        return valueAnimatorOfPropertyValuesHolder;
    }

    public static final ObjectAnimator r(View view, float f) {
        return ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getTranslationY(), view.getTranslationY() + f);
    }

    public static Object s(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static wia t(InputStream inputStream) throws IOException {
        inputStream.skip(7L);
        int i = inputStream.read() & 255;
        int i2 = inputStream.read() & 255;
        int i3 = inputStream.read() & 255;
        if (i != 157 || i2 != 1 || i3 != 42) {
            return null;
        }
        return new wia(Integer.valueOf((inputStream.read() & 255) | ((inputStream.read() & 255) << 8)), Integer.valueOf(((inputStream.read() & 255) << 8) | (inputStream.read() & 255)));
    }

    public static wia u(InputStream inputStream) throws IOException {
        o(inputStream);
        if ((inputStream.read() & 255) != 47) {
            return null;
        }
        int i = inputStream.read() & 255;
        int i2 = inputStream.read();
        return new wia(Integer.valueOf((i | ((i2 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & 255) << 2) | ((i2 & 192) >> 6)) + 1));
    }

    public static int v(int i) {
        return i <= 9 ? i + 48 : i + 87;
    }

    public static as6 w(Object obj) {
        return obj == null ? as6.c : new as6(0, obj);
    }

    public static boolean x(Throwable th) {
        return oze.a == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean y(Throwable th) {
        return oze.a == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }

    public static boolean z(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }
}
