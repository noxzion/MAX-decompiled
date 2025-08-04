package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.RejectedExecutionException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;
import one.me.rlottie.ImageReceiver;
import one.me.rlottie.RLottieDrawable;

/* loaded from: classes.dex */
public abstract class a24 {
    public static volatile a24 d;
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {"", "A", "B", "C"};
    public static final Object c = new Object();
    public static final float[] e = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    public static final float[] f = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
    public static final float[] g = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    public static final float[] h = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static jle A(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return jle.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return jle.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return jle.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return jle.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return jle.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public static a24 B() {
        a24 a24Var;
        synchronized (c) {
            try {
                if (d == null) {
                    d = new do7(3);
                }
                a24Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a24Var;
    }

    public static Integer D(int i, xy2 xy2Var) {
        if (xy2Var.equals(m7c.a(cb7.class))) {
            return Integer.valueOf(rhc.p0);
        }
        if (xy2Var.equals(m7c.a(yc.class))) {
            return Integer.valueOf(rhc.o0);
        }
        if (xy2Var.equals(m7c.a(fk9.class))) {
            return Integer.valueOf(rhc.q0);
        }
        if (!xy2Var.equals(m7c.a(ew4.class))) {
            throw new IllegalStateException("Such validation rule (" + m7c.a(xy2.class) + " is not implemented");
        }
        int iT = hr1.t(i);
        if (iT == 0) {
            return Integer.valueOf(rhc.m0);
        }
        if (iT == 1) {
            return null;
        }
        if (iT == 2) {
            return Integer.valueOf(rhc.n0);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String F(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static Intent K(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strM = M(activity, activity.getComponentName());
            if (strM == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(activity, strM);
            try {
                return M(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static Intent L(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strM = M(context, componentName);
        if (strM == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM);
        return M(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String M(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final boolean R(int i) {
        return (8400 <= i && i < 8448) || (8596 <= i && i < 8601) || ((9100 <= i && i < 9301) || ((9723 <= i && i < 9727) || ((9728 <= i && i < 9984) || ((9984 <= i && i < 10176) || ((65024 <= i && i < 65040) || ((127462 <= i && i < 127488) || ((127744 <= i && i < 128512) || ((128512 <= i && i < 128592) || ((128640 <= i && i < 128768) || ((128992 <= i && i < 129004) || ((129648 <= i && i < 129661) || ((129664 <= i && i < 129734) || ((129742 <= i && i < 129756) || ((129760 <= i && i < 129769) || ((129776 <= i && i < 129785) || ((129280 <= i && i < 129536) || ((127000 <= i && i < 127601) || ((917536 <= i && i < 917632) || i == 126980 || i == 129008 || i == 8252 || i == 8265 || i == 8482 || i == 8505 || i == 8601 || i == 8617 || i == 8618 || i == 8986 || i == 8987 || i == 9000 || i == 9410 || i == 9642 || i == 9643 || i == 9654 || i == 9664 || i == 10548 || i == 10549 || i == 11013 || i == 11014 || i == 11015 || i == 11035 || i == 11036 || i == 11088 || i == 11093 || i == 12336 || i == 12349 || i == 12951 || i == 12953 || i == 169 || i == 174))))))))))))))))));
    }

    public static String V(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static int W(double d2) {
        if (Double.isNaN(d2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static int X(float f2) {
        if (Float.isNaN(f2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f2);
    }

    public static long Y(double d2) {
        if (Double.isNaN(d2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d2);
    }

    public static final void Z(View view, long j, View.OnClickListener onClickListener) {
        if (onClickListener != null) {
            view.setOnClickListener(new c14(j, onClickListener));
        } else {
            view.setOnClickListener(null);
        }
    }

    public static jc3 a(mge mgeVar, Bundle bundle, int i) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        return new jc3(mgeVar, bundle, null);
    }

    public static Object b(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static void c(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static final void c0(View view, Layout layout, ImageReceiver imageReceiver) {
        CharSequence text = layout.getText();
        int length = text.length();
        Object[] spans = null;
        try {
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned != null) {
                spans = spanned.getSpans(0, length, ak.class);
            }
        } catch (Throwable unused) {
        }
        if (spans == null) {
            spans = new ak[0];
        }
        for (Object obj : spans) {
            ak akVar = (ak) obj;
            zj zjVar = akVar.w0;
            Drawable drawableB = zjVar.b();
            RLottieDrawable rLottieDrawable = zjVar.B0;
            if (drawableB == rLottieDrawable && rLottieDrawable != null) {
                rLottieDrawable.addParentView(imageReceiver);
            }
            zj zjVar2 = akVar.w0;
            zjVar2.setCallback(view);
            zjVar2.start();
        }
    }

    public static final yq4 d(int i) {
        if (i == 0) {
            return yq4.a;
        }
        if (i == 1) {
            return yq4.b;
        }
        if (i == 2) {
            return yq4.c;
        }
        if (i == 3) {
            return yq4.o;
        }
        if (i == 4) {
            return yq4.X;
        }
        yq4 yq4Var = yq4.Y;
        if (i == 5) {
            return yq4Var;
        }
        udd.s("OneMeDynamicFont", wn6.h(i, "unknown font size mode "), new IllegalStateException(wn6.h(i, "unknown font size mode ")));
        return yq4Var;
    }

    public static final void d0(Layout layout, ImageReceiver imageReceiver) {
        Spanned spanned;
        CharSequence text = layout.getText();
        int length = text.length();
        try {
            spanned = text instanceof Spanned ? (Spanned) text : null;
        } catch (Throwable unused) {
        }
        Object[] spans = spanned != null ? spanned.getSpans(0, length, ak.class) : null;
        if (spans == null) {
            spans = new ak[0];
        }
        for (Object obj : spans) {
            ak akVar = (ak) obj;
            akVar.w0.setCallback(null);
            zj zjVar = akVar.w0;
            RLottieDrawable rLottieDrawable = zjVar.B0;
            if (rLottieDrawable != null) {
                rLottieDrawable.removeParentView(imageReceiver);
            }
            RLottieDrawable rLottieDrawable2 = zjVar.B0;
            if (rLottieDrawable2 == null || !rLottieDrawable2.hasParentViews()) {
                zjVar.stop();
            }
        }
    }

    public static String e(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        Object[] objArr = {b[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)};
        int i5 = oze.a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i6 = 0; i6 < length; i6++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i6])));
        }
        return sb.toString();
    }

    public static String e0(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public static final String f0(Continuation continuation) {
        Object kccVar;
        if (continuation instanceof DispatchedContinuation) {
            return ((DispatchedContinuation) continuation).toString();
        }
        try {
            kccVar = continuation + '@' + F(continuation);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (mcc.a(kccVar) != null) {
            kccVar = continuation.getClass().getName() + '@' + F(continuation);
        }
        return (String) kccVar;
    }

    public static void h(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void i(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static final void i0(bve bveVar) {
        bveVar.e(r6f.class, new yud(4));
        bveVar.e(j5f.class, new yud(5));
        bveVar.e(n50.class, new yud(6));
    }

    public static void j(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            throw new IllegalStateException(c3d.i("Must be called on ", handler.getLooper().getThread().getName(), " thread, but got ", looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper", "."));
        }
    }

    public static void k(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
    }

    public static void l(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void m() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            String name = looperMyLooper.getThread().getName();
            if (name == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler"))) {
                throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
            }
        }
    }

    public static final Object m0(aec aecVar, u16 u16Var, Continuation continuation) {
        dec decVar = new dec(aecVar, u16Var, null);
        ype ypeVar = (ype) continuation.getContext().get(ype.c);
        fr3 fr3Var = ypeVar != null ? ypeVar.a : null;
        if (fr3Var != null) {
            return xs7.U(fr3Var, decVar, continuation);
        }
        hu3 context = continuation.getContext();
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        try {
            qm qmVar = aecVar.c;
            if (qmVar == null) {
                qmVar = null;
            }
            qmVar.execute(new kuf(5, context, zv1Var, aecVar, decVar, false));
        } catch (RejectedExecutionException e2) {
            zv1Var.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e2));
        }
        return zv1Var.m();
    }

    public static void n(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException(str);
        }
    }

    public static void o(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    public static void p(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void q(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void r(long j, yze yzeVar, ape[] apeVarArr) {
        int i;
        while (true) {
            if (yzeVar.c() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (yzeVar.c() == 0) {
                    i = -1;
                    break;
                }
                int iV = yzeVar.v();
                i2 += iV;
                if (iV != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (yzeVar.c() == 0) {
                    i3 = -1;
                    break;
                }
                int iV2 = yzeVar.v();
                i3 += iV2;
                if (iV2 != 255) {
                    break;
                }
            }
            int i4 = yzeVar.b + i3;
            if (i3 == -1 || i3 > yzeVar.c()) {
                i4 = yzeVar.c;
            } else if (i == 4 && i3 >= 8) {
                int iV3 = yzeVar.v();
                int iA = yzeVar.A();
                int iH = iA == 49 ? yzeVar.h() : 0;
                int iV4 = yzeVar.v();
                if (iA == 47) {
                    yzeVar.I(1);
                }
                boolean z = iV3 == 181 && (iA == 49 || iA == 47) && iV4 == 3;
                if (iA == 49) {
                    z &= iH == 1195456820;
                }
                if (z) {
                    s(j, yzeVar, apeVarArr);
                }
            }
            yzeVar.H(i4);
        }
    }

    public static void s(long j, yze yzeVar, ape[] apeVarArr) {
        int iV = yzeVar.v();
        if ((iV & 64) != 0) {
            yzeVar.I(1);
            int i = (iV & 31) * 3;
            int i2 = yzeVar.b;
            for (ape apeVar : apeVarArr) {
                yzeVar.H(i2);
                apeVar.c(i, yzeVar);
                if (j != -9223372036854775807L) {
                    apeVar.b(j, 1, i, 0, null);
                }
            }
        }
    }

    public static boolean v(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = v(file2) && z;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0056, B:29:0x006b, B:31:0x0073, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object w(defpackage.rj5 r7, defpackage.n1c r8, boolean r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.vk5
            if (r0 == 0) goto L13
            r0 = r10
            vk5 r0 = (defpackage.vk5) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            vk5 r0 = new vk5
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.Z
            os0 r7 = r0.Y
            n1c r8 = r0.X
            rj5 r2 = r0.o
            defpackage.wx3.H(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L56
        L35:
            r7 = move-exception
            goto L90
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.Z
            os0 r7 = r0.Y
            n1c r8 = r0.X
            rj5 r2 = r0.o
            defpackage.wx3.H(r10)     // Catch: java.lang.Throwable -> L35
            goto L6b
        L4b:
            defpackage.wx3.H(r10)
            boolean r10 = r7 instanceof defpackage.sie
            if (r10 != 0) goto Lab
            os0 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L56:
            r0.o = r7     // Catch: java.lang.Throwable -> L35
            r0.X = r8     // Catch: java.lang.Throwable -> L35
            r0.Y = r10     // Catch: java.lang.Throwable -> L35
            r0.Z = r9     // Catch: java.lang.Throwable -> L35
            r0.x0 = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L67
            return r1
        L67:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L88
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.o = r2     // Catch: java.lang.Throwable -> L35
            r0.X = r8     // Catch: java.lang.Throwable -> L35
            r0.Y = r7     // Catch: java.lang.Throwable -> L35
            r0.Z = r9     // Catch: java.lang.Throwable -> L35
            r0.x0 = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L88:
            if (r9 == 0) goto L8d
            r8.cancel(r3)
        L8d:
            jue r7 = defpackage.jue.a
            return r7
        L90:
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r10 = move-exception
            if (r9 == 0) goto Laa
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9b
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9b:
            if (r3 != 0) goto La7
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La7:
            r8.cancel(r3)
        Laa:
            throw r10
        Lab:
            sie r7 = (defpackage.sie) r7
            java.lang.Throwable r7 = r7.a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a24.w(rj5, n1c, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static float z(float f2) {
        return f2 == 0.0f ? 1.0f : 0.0f;
    }

    public abstract int C(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int E();

    public abstract int G();

    public abstract int H();

    public abstract int I();

    public abstract int J(View view);

    public abstract int N(CoordinatorLayout coordinatorLayout);

    public abstract int O();

    public abstract void P(String str, String str2);

    public abstract void Q(String str, CancellationException cancellationException);

    public abstract boolean S(float f2);

    public abstract boolean T(View view);

    public abstract boolean U(float f2, float f3);

    public abstract boolean b0(View view, float f2);

    public abstract int f(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float g(int i);

    public abstract void g0(ViewGroup.MarginLayoutParams marginLayoutParams, int i);

    public abstract void h0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);

    public abstract void j0();

    public abstract void k0(String str, String str2);

    public abstract void l0(String str, String str2, RuntimeException runtimeException);

    public abstract void t(String str, String str2);

    public abstract void u(String str, String str2, Throwable th);

    public abstract void x(String str, String str2);

    public abstract void y(String str, String str2, Throwable th);
}
