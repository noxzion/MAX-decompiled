package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.MimeTypeMap;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.Symbol;
import org.json.JSONArray;
import ru.ok.messages.views.fragments.base.FrgBase;

/* loaded from: classes.dex */
public final class kjd implements ljd {
    public static dg9 b;
    public static final int[] c = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] d = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] e = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] f = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] g = {5, 8, 10, 12};
    public static final int[] h = {6, 9, 12, 15};
    public static final int[] i = {2, 4, 6, 8};
    public static final int[] j = {9, 11, 13, 16};
    public static final int[] k = {5, 8, 10, 12};
    public static final byte[] l = {0, 0, 0, 1};
    public static final float[] m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object n = new Object();
    public static int[] o = new int[10];
    public static final ib5 p;
    public static final ib5[] q;
    public final /* synthetic */ int a = 1;

    static {
        ib5 ib5Var = new ib5("CLIENT_TELEMETRY", 1L);
        p = ib5Var;
        q = new ib5[]{ib5Var};
    }

    public static void A(dg9 dg9Var) {
        boolean z;
        synchronized (kjd.class) {
            z = b != null;
        }
        if (z) {
            return;
        }
        synchronized (kjd.class) {
            try {
                if (b != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                b = dg9Var;
            } finally {
            }
        }
    }

    public static final void B(im imVar, boolean z) {
        if (z) {
            imVar.getWindow().addFlags(128);
        } else {
            imVar.getWindow().clearFlags(128);
        }
        imVar.setShowWhenLocked(z);
        imVar.setTurnScreenOn(z);
    }

    public static final Drawable C(int i2, int i3, Context context) {
        Drawable drawableB = gq3.b(context, i2);
        js.D(drawableB, i3);
        return drawableB;
    }

    public static boolean D(String str) {
        dg9 dg9Var;
        synchronized (kjd.class) {
            dg9Var = b;
            if (dg9Var == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return dg9Var.c(str);
    }

    public static int E(v0a v0aVar) {
        int iOrdinal = v0aVar.ordinal();
        if (iOrdinal == 0) {
            return a24.X(28 * dh4.c().getDisplayMetrics().density);
        }
        if (iOrdinal == 1) {
            return a24.X(40 * dh4.c().getDisplayMetrics().density);
        }
        if (iOrdinal == 2) {
            return a24.X(52 * dh4.c().getDisplayMetrics().density);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void F(yvc yvcVar, long j2, u16 u16Var) {
        vx9 vx9Var = new vx9(j2);
        ux9 ux9Var = ux9.a;
        ete.g(3, ux9Var);
        Symbol symbol = bwc.a;
        wvc wvcVar = new wvc(yvcVar, vx9Var, ux9Var, awc.a, bwc.e, (l5e) u16Var, null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = yvc.Y;
        yvcVar.f(wvcVar, false);
    }

    public static tf9 G(int i2, byte[] bArr, int i3) {
        wx1 wx1Var = new wx1(i2 + 2, i3, 3, bArr);
        int i4 = 4;
        wx1Var.t(4);
        int i5 = wx1Var.i(3);
        wx1Var.s();
        int i6 = wx1Var.i(2);
        boolean zH = wx1Var.h();
        int i7 = wx1Var.i(5);
        int i8 = 0;
        for (int i9 = 0; i9 < 32; i9++) {
            if (wx1Var.h()) {
                i8 |= 1 << i9;
            }
        }
        int i10 = 6;
        int[] iArr = new int[6];
        for (int i11 = 0; i11 < 6; i11++) {
            iArr[i11] = wx1Var.i(8);
        }
        int i12 = wx1Var.i(8);
        int i13 = 0;
        for (int i14 = 0; i14 < i5; i14++) {
            if (wx1Var.h()) {
                i13 += 89;
            }
            if (wx1Var.h()) {
                i13 += 8;
            }
        }
        wx1Var.t(i13);
        if (i5 > 0) {
            wx1Var.t((8 - i5) * 2);
        }
        wx1Var.m();
        int iM = wx1Var.m();
        if (iM == 3) {
            wx1Var.s();
        }
        int iM2 = wx1Var.m();
        int iM3 = wx1Var.m();
        if (wx1Var.h()) {
            int iM4 = wx1Var.m();
            int iM5 = wx1Var.m();
            int iM6 = wx1Var.m();
            int iM7 = wx1Var.m();
            iM2 -= (iM4 + iM5) * ((iM == 1 || iM == 2) ? 2 : 1);
            iM3 -= (iM6 + iM7) * (iM == 1 ? 2 : 1);
        }
        int i15 = iM3;
        int i16 = iM2;
        wx1Var.m();
        wx1Var.m();
        int iM8 = wx1Var.m();
        for (int i17 = wx1Var.h() ? 0 : i5; i17 <= i5; i17++) {
            wx1Var.m();
            wx1Var.m();
            wx1Var.m();
        }
        wx1Var.m();
        wx1Var.m();
        wx1Var.m();
        wx1Var.m();
        wx1Var.m();
        wx1Var.m();
        if (wx1Var.h() && wx1Var.h()) {
            int i18 = 0;
            while (i18 < i4) {
                int i19 = 0;
                while (i19 < i10) {
                    if (wx1Var.h()) {
                        int iMin = Math.min(64, 1 << ((i18 << 1) + 4));
                        if (i18 > 1) {
                            wx1Var.n();
                        }
                        for (int i20 = 0; i20 < iMin; i20++) {
                            wx1Var.n();
                        }
                    } else {
                        wx1Var.m();
                    }
                    i19 += i18 == 3 ? 3 : 1;
                    i10 = 6;
                }
                i18++;
                i4 = 4;
                i10 = 6;
            }
        }
        wx1Var.t(2);
        if (wx1Var.h()) {
            wx1Var.t(8);
            wx1Var.m();
            wx1Var.m();
            wx1Var.s();
        }
        int iM9 = wx1Var.m();
        boolean zH2 = false;
        int i21 = 0;
        for (int i22 = 0; i22 < iM9; i22++) {
            if (i22 != 0) {
                zH2 = wx1Var.h();
            }
            if (zH2) {
                wx1Var.s();
                wx1Var.m();
                for (int i23 = 0; i23 <= i21; i23++) {
                    if (!wx1Var.h()) {
                        wx1Var.s();
                    }
                }
            } else {
                int iM10 = wx1Var.m();
                int iM11 = wx1Var.m();
                int i24 = iM10 + iM11;
                for (int i25 = 0; i25 < iM10; i25++) {
                    wx1Var.m();
                    wx1Var.s();
                }
                for (int i26 = 0; i26 < iM11; i26++) {
                    wx1Var.m();
                    wx1Var.s();
                }
                i21 = i24;
            }
        }
        if (wx1Var.h()) {
            for (int i27 = 0; i27 < wx1Var.m(); i27++) {
                wx1Var.t(iM8 + 5);
            }
        }
        wx1Var.t(2);
        float f2 = 1.0f;
        if (wx1Var.h()) {
            if (wx1Var.h()) {
                int i28 = wx1Var.i(8);
                if (i28 == 255) {
                    int i29 = wx1Var.i(16);
                    int i30 = wx1Var.i(16);
                    if (i29 != 0 && i30 != 0) {
                        f2 = i29 / i30;
                    }
                } else if (i28 < 17) {
                    f2 = m[i28];
                }
            }
            if (wx1Var.h()) {
                wx1Var.s();
            }
            if (wx1Var.h()) {
                wx1Var.t(4);
                if (wx1Var.h()) {
                    wx1Var.t(24);
                }
            }
            if (wx1Var.h()) {
                wx1Var.m();
                wx1Var.m();
            }
            wx1Var.s();
            if (wx1Var.h()) {
                i15 *= 2;
            }
        }
        return new tf9(i6, zH, i7, i8, iArr, i12, i16, i15, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.xf9 H(int r22, byte[] r23, int r24) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjd.H(int, byte[], int):xf9");
    }

    public static int I(wx1 wx1Var, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && wx1Var.h(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return wx1Var.i(iArr[i2]) + i4;
    }

    public static final void J(View view, float f2) {
        view.setClipToOutline(true);
        view.setOutlineProvider(new tp0(f2));
    }

    public static final Uri K(Uri uri, l68 l68Var) {
        String strValueOf;
        Uri.Builder builderBuildUpon = uri.buildUpon();
        m68.a.getClass();
        Integer num = l68Var.d.H;
        if (num == null || (strValueOf = num.toString()) == null) {
            strValueOf = String.valueOf(0);
        }
        return builderBuildUpon.appendQueryParameter("MediaItemType", strValueOf).build();
    }

    public static int L(pda pdaVar, u0a u0aVar, s0a s0aVar, boolean z) {
        if (z) {
            int iOrdinal = u0aVar.ordinal();
            if (iOrdinal == 0) {
                int iOrdinal2 = s0aVar.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    pdaVar.getText();
                } else {
                    if (iOrdinal2 == 2) {
                        return pdaVar.getText().a;
                    }
                    if (iOrdinal2 != 3) {
                        if (iOrdinal2 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pdaVar.getText();
                        return -15987442;
                    }
                    pdaVar.getText();
                }
            } else {
                if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int iOrdinal3 = s0aVar.ordinal();
                if (iOrdinal3 == 0) {
                    pdaVar.getText();
                    return -16745729;
                }
                if (iOrdinal3 == 1) {
                    return pdaVar.getText().b;
                }
                if (iOrdinal3 == 2) {
                    return pdaVar.getText().e;
                }
                if (iOrdinal3 == 3) {
                    return pdaVar.getText().c;
                }
                if (iOrdinal3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                pdaVar.getText();
            }
        } else {
            int iOrdinal4 = u0aVar.ordinal();
            if (iOrdinal4 == 0) {
                int iOrdinal5 = s0aVar.ordinal();
                if (iOrdinal5 == 0 || iOrdinal5 == 1) {
                    return pdaVar.c().c.e;
                }
                if (iOrdinal5 == 2) {
                    return pdaVar.c().c.d;
                }
                if (iOrdinal5 == 3) {
                    return pdaVar.c().c.e;
                }
                if (iOrdinal5 == 4) {
                    return pdaVar.c().c.i;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (iOrdinal4 != 1 && iOrdinal4 != 2 && iOrdinal4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int iOrdinal6 = s0aVar.ordinal();
            if (iOrdinal6 == 0) {
                pdaVar.getText();
                return -16745729;
            }
            if (iOrdinal6 == 1) {
                return pdaVar.getText().b;
            }
            if (iOrdinal6 == 2) {
                return pdaVar.getText().e;
            }
            if (iOrdinal6 == 3) {
                return pdaVar.getText().c;
            }
            if (iOrdinal6 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            pdaVar.getText();
        }
        return -1;
    }

    public static final EnumSet M(String str) {
        Object kccVar;
        JSONArray jSONArray = new JSONArray(str);
        EnumSet enumSetNoneOf = EnumSet.noneOf(r72.class);
        Iterator it = gwf.S(0, jSONArray.length()).iterator();
        while (((ez6) it).c) {
            try {
                kccVar = r72.valueOf(jSONArray.getString(((ez6) it).a()));
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            if (kccVar instanceof kcc) {
                kccVar = null;
            }
            r72 r72Var = (r72) kccVar;
            if (r72Var != null) {
                enumSetNoneOf.add(r72Var);
            }
        }
        return enumSetNoneOf;
    }

    public static tk7 N(yk7 yk7Var) {
        int i2;
        int iT = hr1.t(yk7Var.A0);
        if (iT != 0) {
            i2 = 1;
            if (iT != 1 && iT != 2) {
                i2 = 3;
                if (iT != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            i2 = 0;
        }
        String string = yk7Var.b.toString();
        Integer num = yk7Var.Y;
        int iIntValue = num != null ? num.intValue() : 0;
        Long l2 = yk7Var.Z;
        return new tk7(i2, yk7Var.a, string, yk7Var.z0.toString(), iIntValue, l2 != null ? l2.longValue() : 0L, yk7Var.c, yk7Var.X, yk7Var.b);
    }

    public static final yk7 O(tk7 tk7Var) {
        Uri uri;
        String strF;
        int iF0;
        int i2;
        Uri uri2;
        String str = tk7Var.c;
        String str2 = tk7Var.o;
        if (str2 == null || (uri = Uri.parse(str2)) == null) {
            uri = Uri.parse(str);
        }
        Uri uri3 = uri;
        Uri uri4 = (str == null || (uri2 = Uri.parse(str)) == null) ? uri3 : uri2;
        String str3 = tk7Var.Z;
        if (str3 == null) {
            int i3 = 2;
            if (str != null && (iF0 = h0e.f0(".", str, 6)) != -1) {
                try {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(iF0, str.length()).toLowerCase(Locale.getDefault()));
                    if (mimeTypeFromExtension != null && mimeTypeFromExtension.length() != 0) {
                        int[] iArrW = hr1.w(11);
                        int length = iArrW.length;
                        int i4 = 0;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i2 = 0;
                                break;
                            }
                            i2 = iArrW[i5];
                            if (us8.f(i2).equalsIgnoreCase(mimeTypeFromExtension)) {
                                break;
                            }
                            i5++;
                        }
                        if (i2 == 0) {
                            i2 = 1;
                        }
                        String strF2 = us8.f(i2);
                        if ((strF2.length() != 0 && p0e.Q(strF2, "image/", true) && !h0e.R(strF2, "djvu", true)) || (strF2.length() != 0 && p0e.Q(strF2, "video/", true))) {
                            i4 = i2;
                        }
                        if (i4 != 0) {
                            i3 = i4;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            strF = us8.f(i3);
        } else {
            strF = str3;
        }
        return new yk7(tk7Var.b, uri4, strF, -1, tk7Var.w0, Integer.valueOf(tk7Var.X), Long.valueOf(tk7Var.Y), 0, 0, 0L, uri3);
    }

    public static String P(int i2) {
        return rf0.f(i2, "ProfileItemId(value=", ")");
    }

    public static boolean Q(to1 to1Var) {
        if (Looper.myLooper() == null) {
            r7e r7eVar = bf4.c;
            if (((ThreadLocal) r7eVar.getValue()) != null) {
                ThreadLocal threadLocal = (ThreadLocal) r7eVar.getValue();
                bf4 bf4Var = new bf4(threadLocal);
                Looper looper = bf4Var.b;
                try {
                    to1Var.invoke(bf4Var);
                    if (!hhd.f(looper.getThread(), Thread.currentThread())) {
                        throw new IllegalStateException("Illegal thread".toString());
                    }
                    threadLocal.remove();
                    return true;
                } catch (Throwable th) {
                    if (!hhd.f(looper.getThread(), Thread.currentThread())) {
                        throw new IllegalStateException("Illegal thread".toString());
                    }
                    bf4Var.a.remove();
                    throw th;
                }
            }
        }
        return false;
    }

    public static int R(int i2, byte[] bArr) {
        int i3;
        synchronized (n) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                while (true) {
                    if (i4 >= i2 - 2) {
                        i4 = i2;
                        break;
                    }
                    try {
                        if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                            break;
                        }
                        i4++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i4 < i2) {
                    int[] iArr = o;
                    if (iArr.length <= i5) {
                        o = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    o[i5] = i4;
                    i4 += 3;
                    i5++;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = o[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i3 - i6);
        }
        return i3;
    }

    public static final void S(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if ((marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) == i2) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams2.bottomMargin = i2;
        view.setLayoutParams(marginLayoutParams2);
    }

    public static final void T(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if ((marginLayoutParams != null ? marginLayoutParams.topMargin : 0) == i2) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams2.topMargin = i2;
        view.setLayoutParams(marginLayoutParams2);
    }

    public static final void U(ViewGroup viewGroup, boolean z) {
        int i2 = z ? 0 : 4;
        if (viewGroup.getVisibility() != i2) {
            viewGroup.setVisibility(i2);
        }
    }

    public static final void V(bve bveVar) {
        bveVar.e(zpe.class, new vrd(7));
        bveVar.e(ewe.class, new vrd(8));
        bveVar.e(aqe.class, new vrd(9));
        bveVar.e(h6e.class, new vrd(10));
        bveVar.e(n6e.class, new vrd(11));
        bveVar.e(gm6.class, new vrd(12));
        bveVar.e(cm6.class, new vrd(13));
        bveVar.e(j5e.class, new vrd(14));
        bveVar.e(xr0.class, new vrd(15));
        bveVar.e(ile.class, new w8d(11));
        bveVar.c(pf4.class, new w8d(10));
    }

    public static void W(int i2) {
        boolean z = true;
        if (i2 != 100 && i2 != 102 && i2 != 104) {
            if (i2 == 105) {
                i2 = 105;
            } else {
                z = false;
            }
        }
        a24.i(z, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i2));
    }

    public static String X(int i2) {
        if (i2 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i2 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i2 == 104) {
            return "LOW_POWER";
        }
        if (i2 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }

    public static void c(vx5 vx5Var, int i2, FrgBase frgBase, String str) {
        vx5Var.getClass();
        hd0 hd0Var = new hd0(vx5Var);
        hd0Var.f(i2, frgBase, str, 1);
        hd0Var.d(false);
    }

    public static final bs d(Object... objArr) {
        bs bsVar = new bs(objArr.length);
        for (Object obj : objArr) {
            bsVar.add(obj);
        }
        return bsVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Serializable, java.lang.Integer[]] */
    public static final Bundle e(Collection collection) {
        Bundle bundle = new Bundle((collection.size() * 5) + 1);
        bundle.putInt("size", collection.size());
        int[] iArr = new int[collection.size()];
        ?? r2 = new Integer[collection.size()];
        ?? r3 = new Integer[collection.size()];
        ?? r4 = new Integer[collection.size()];
        int i2 = 0;
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                p23.G();
                throw null;
            }
            pq3 pq3Var = (pq3) obj;
            iArr[i2] = pq3Var.a;
            bundle.putParcelable(wn6.h(i2, "text_"), pq3Var.b);
            r2[i2] = pq3Var.c;
            r3[i2] = pq3Var.d;
            r4[i2] = pq3Var.e;
            i2 = i3;
        }
        bundle.putIntArray("ids", iArr);
        bundle.putSerializable("textColors", r2);
        bundle.putSerializable("icons", r3);
        bundle.putSerializable("iconColors", r4);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kcc] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    public static final List f(Bundle bundle) {
        ?? kccVar;
        int i2;
        int[] intArray;
        try {
            i2 = bundle.getInt("size");
            intArray = bundle.getIntArray("ids");
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (intArray == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Integer[] numArr = (Integer[]) bundle.getSerializable("textColors");
        Integer[] numArr2 = (Integer[]) bundle.getSerializable("icons");
        Integer[] numArr3 = (Integer[]) bundle.getSerializable("iconColors");
        fz6 fz6VarS = gwf.S(0, i2);
        kccVar = new ArrayList(q23.H(fz6VarS, 10));
        Iterator it = fz6VarS.iterator();
        while (((ez6) it).c) {
            int iA = ((ez6) it).a();
            int i3 = intArray[iA];
            Parcelable parcelable = bundle.getParcelable("text_" + iA);
            if (parcelable == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            kccVar.add(new pq3(i3, (mge) parcelable, numArr[iA], numArr2[iA], numArr3[iA]));
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            thA.printStackTrace();
        }
        boolean z = kccVar instanceof kcc;
        List list = kccVar;
        if (z) {
            list = null;
        }
        List list2 = list;
        return list2 == null ? hw4.a : list2;
    }

    public static au0 g(pda pdaVar, u0a u0aVar, s0a s0aVar, boolean z) {
        if (!z) {
            int iOrdinal = u0aVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    return new au0(pdaVar.c().a.l, Integer.valueOf(pdaVar.c().a.l));
                }
                if (iOrdinal == 2 || iOrdinal == 3) {
                    return new au0(pdaVar.c().a.f, null);
                }
                throw new NoWhenBranchMatchedException();
            }
            int iOrdinal2 = s0aVar.ordinal();
            if (iOrdinal2 == 0) {
                return new au0(pdaVar.c().a.r, Integer.valueOf(pdaVar.c().a.r));
            }
            if (iOrdinal2 == 1) {
                return new au0(pdaVar.c().a.j, Integer.valueOf(pdaVar.c().a.j));
            }
            if (iOrdinal2 == 2) {
                return new au0(pdaVar.c().a.k, Integer.valueOf(pdaVar.c().a.k));
            }
            if (iOrdinal2 == 3) {
                return new au0(pdaVar.c().a.n, Integer.valueOf(pdaVar.c().a.n));
            }
            if (iOrdinal2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return new au0(pdaVar.c().a.i, Integer.valueOf(pdaVar.c().a.i));
        }
        int iOrdinal3 = u0aVar.ordinal();
        if (iOrdinal3 != 0) {
            if (iOrdinal3 == 1) {
                return new au0(pdaVar.c().a.c, Integer.valueOf(pdaVar.b().a.g));
            }
            if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                return new au0(pdaVar.c().a.f, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        int iOrdinal4 = s0aVar.ordinal();
        if (iOrdinal4 == 0) {
            pdaVar.b().a.getClass();
            pdaVar.c().a.getClass();
            return new au0(-16751924, -16745729);
        }
        if (iOrdinal4 == 1) {
            return new au0(pdaVar.c().a.a, Integer.valueOf(pdaVar.b().a.e));
        }
        if (iOrdinal4 == 2) {
            return new au0(pdaVar.c().a.b, Integer.valueOf(pdaVar.b().a.f));
        }
        if (iOrdinal4 == 3) {
            return new au0(pdaVar.c().a.d, Integer.valueOf(pdaVar.b().a.j));
        }
        if (iOrdinal4 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        pdaVar.b().a.getClass();
        pdaVar.c().a.getClass();
        return new au0(-1907998, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.CharSequence h(java.lang.CharSequence r9, android.widget.TextView r10, int r11) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjd.h(java.lang.CharSequence, android.widget.TextView, int):java.lang.CharSequence");
    }

    public static float i(v0a v0aVar) {
        float f2;
        float f3;
        int iOrdinal = v0aVar.ordinal();
        if (iOrdinal == 0) {
            f2 = dh4.c().getDisplayMetrics().density;
            f3 = 10.0f;
        } else if (iOrdinal == 1) {
            f2 = dh4.c().getDisplayMetrics().density;
            f3 = 12.0f;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f2 = dh4.c().getDisplayMetrics().density;
            f3 = 16.0f;
        }
        return f2 * f3;
    }

    public static final void j(View view, Rect rect, float f2) {
        view.setClipToOutline(true);
        view.setOutlineProvider(new ogc(rect, f2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(Activity activity, boolean z) {
        osf osfVar;
        View decorView = activity.getWindow().getDecorView();
        boolean z2 = km4.y0.n(activity).g().g() == c33.b;
        activity.getWindow().setNavigationBarColor(z ? -15263716 : 0);
        Window window = activity.getWindow();
        mod modVar = new mod(decorView);
        if (Build.VERSION.SDK_INT >= 30) {
            psf psfVar = new psf(window.getInsetsController(), modVar);
            psfVar.l = window;
            osfVar = psfVar;
        } else {
            osfVar = new osf(window, modVar);
        }
        osfVar.G((z || z2) ? false : true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(Activity activity, boolean z) {
        osf osfVar;
        View decorView = activity.getWindow().getDecorView();
        boolean z2 = km4.y0.n(activity).g().g() == c33.b;
        Window window = activity.getWindow();
        mod modVar = new mod(decorView);
        if (Build.VERSION.SDK_INT >= 30) {
            psf psfVar = new psf(window.getInsetsController(), modVar);
            psfVar.l = window;
            osfVar = psfVar;
        } else {
            osfVar = new osf(window, modVar);
        }
        osfVar.H((z || z2) ? false : true);
    }

    public static int m(int i2, int i3) {
        long j2 = i2 + i3;
        int i4 = (int) j2;
        if (j2 == ((long) i4)) {
            return i4;
        }
        throw new ArithmeticException(rf0.g("overflow: checkedAdd(", i2, ", ", i3, ")"));
    }

    public static void n(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static tkc o(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new tkc();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                map.put(str, bundle2.get(str));
            }
            return new tkc(map);
        }
        bundle.setClassLoader(tkc.class.getClassLoader());
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            linkedHashMap.put((String) parcelableArrayList.get(i2), parcelableArrayList2.get(i2));
        }
        return new tkc(linkedHashMap);
    }

    public static final boolean p(int i2, int i3) {
        return i2 == i3;
    }

    public static int q(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        swb.h(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            n(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            n(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            n(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    n(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    public static final ju3 r(Executor executor) {
        ju3 ju3Var;
        ni4 ni4Var = executor instanceof ni4 ? (ni4) executor : null;
        return (ni4Var == null || (ju3Var = ni4Var.a) == null) ? new s15(executor) : ju3Var;
    }

    public static final String s(Collection collection) {
        ArrayList arrayList = new ArrayList(q23.H(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((r72) it.next()).name());
        }
        return new JSONArray((Collection<?>) arrayList).toString();
    }

    public static final Map t(byte[] bArr) throws InvalidProtocolBufferNanoException {
        if (bArr == null) {
            return iw4.a;
        }
        gt5 gt5Var = new gt5(0);
        gr8.mergeFrom(gt5Var, bArr);
        EnumMap enumMap = new EnumMap(r72.class);
        long[] jArr = (long[]) gt5Var.b;
        if (!(!(jArr.length == 0))) {
            return enumMap;
        }
        enumMap.put((EnumMap) r72.E0, (r72) jArr);
        return enumMap;
    }

    public static final Set u(byte[] bArr) throws InvalidProtocolBufferNanoException {
        if (bArr == null) {
            return qw4.a;
        }
        gt5 gt5Var = new gt5(1);
        gr8.mergeFrom(gt5Var, bArr);
        return z3d.r(gt5Var);
    }

    public static final List v(byte[] bArr) throws InvalidProtocolBufferNanoException {
        if (bArr == null) {
            return hw4.a;
        }
        gt5 gt5Var = new gt5(2);
        gr8.mergeFrom(gt5Var, bArr);
        return z3d.s(gt5Var);
    }

    public static final HashSet w(String str) {
        HashSet hashSet = new HashSet();
        try {
            Iterator it = h0e.q0(str, new String[]{","}, false, 6).iterator();
            while (it.hasNext()) {
                hashSet.add((String) it.next());
            }
        } catch (Throwable th) {
            udd.s("WorkersQueue/TagsTypeConverter", "fail to convert string to tags", th);
        }
        return hashSet;
    }

    public static wx1 x(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 == Byte.MAX_VALUE || b2 == 100 || b2 == 64 || b2 == 113) {
            return new wx1(bArr, bArr.length, 2, (byte) 0);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = bArrCopyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b4 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b4;
            }
        }
        wx1 wx1Var = new wx1(bArrCopyOf, bArrCopyOf.length, 2, (byte) 0);
        if (bArrCopyOf[0] == 31) {
            wx1 wx1Var2 = new wx1(bArrCopyOf, bArrCopyOf.length, 2, (byte) 0);
            while (wx1Var2.b() >= 16) {
                wx1Var2.t(2);
                int i4 = wx1Var2.i(14) & 16383;
                int iMin = Math.min(8 - wx1Var.d, 14);
                int i5 = wx1Var.d;
                int i6 = (8 - i5) - iMin;
                byte[] bArr2 = wx1Var.b;
                int i7 = wx1Var.c;
                byte b5 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr2[i7]);
                bArr2[i7] = b5;
                int i8 = 14 - iMin;
                bArr2[i7] = (byte) (b5 | ((i4 >>> i8) << i6));
                int i9 = i7 + 1;
                while (i8 > 8) {
                    wx1Var.b[i9] = (byte) (i4 >>> (i8 - 8));
                    i8 -= 8;
                    i9++;
                }
                int i10 = 8 - i8;
                byte[] bArr3 = wx1Var.b;
                byte b6 = (byte) (bArr3[i9] & ((1 << i10) - 1));
                bArr3[i9] = b6;
                bArr3[i9] = (byte) (((i4 & ((1 << i8) - 1)) << i10) | b6);
                wx1Var.t(14);
                wx1Var.a();
            }
        }
        wx1Var.o(bArrCopyOf.length, bArrCopyOf);
        return wx1Var;
    }

    public static final PointF y(Context context) {
        int iX = udd.C(context).b - a24.X(118 * dh4.c().getDisplayMetrics().density);
        float f2 = 16;
        return new PointF(me4.p(f2, dh4.c().getDisplayMetrics().density, iX), me4.p(f2, dh4.c().getDisplayMetrics().density, r4.a - a24.X(174 * dh4.c().getDisplayMetrics().density)) - r4.d);
    }

    public static final int z(bs bsVar, Object obj, int i2) {
        int i3 = bsVar.c;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iH = e07.h(i3, i2, bsVar.a);
            if (iH < 0 || hhd.f(obj, bsVar.b[iH])) {
                return iH;
            }
            int i4 = iH + 1;
            while (i4 < i3 && bsVar.a[i4] == i2) {
                if (hhd.f(obj, bsVar.b[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iH - 1; i5 >= 0 && bsVar.a[i5] == i2; i5--) {
                if (hhd.f(obj, bsVar.b[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // defpackage.ljd
    public float a(View view, ViewGroup viewGroup) {
        return view.getTranslationX();
    }

    @Override // defpackage.ljd
    public final float b(View view, ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                return view.getTranslationY() - viewGroup.getHeight();
            default:
                return view.getTranslationY() + viewGroup.getHeight();
        }
    }
}
