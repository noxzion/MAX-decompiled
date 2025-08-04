package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class iu7 {
    public static boolean a = false;
    public static int b = 1;
    public static final zo4 c = new zo4(24);
    public static final String[] d = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] e = {44100, 48000, 32000};
    public static final int[] f = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] g = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] h = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] i = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] j = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final int[] k = new int[0];
    public static final long[] l = new long[0];
    public static final float[] m = new float[0];
    public static final String[] n = new String[0];
    public static final byte[] o = new byte[0];
    public static final /* synthetic */ int p = 0;
    public static volatile lg7 q;

    public static String A(Context context, String str) {
        String packageName = context.getPackageName();
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str, "string", packageName);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public static synchronized int D(Context context) {
        try {
            a24.p(context, "Context is null");
            "preferredRenderer: ".concat("null");
            if (!a) {
                try {
                    b3g b3gVarH = pfa.H(context);
                    try {
                        m1g m1gVarI0 = b3gVarH.I0();
                        a24.o(m1gVarI0);
                        mt0.i = m1gVarI0;
                        r4g r4gVarK0 = b3gVarH.K0();
                        if (n06.e == null) {
                            a24.p(r4gVarK0, "delegate must not be null");
                            n06.e = r4gVarK0;
                        }
                        a = true;
                        try {
                            Parcel parcelR = b3gVarH.R(b3gVarH.G0(), 9);
                            int i2 = parcelR.readInt();
                            parcelR.recycle();
                            if (i2 == 2) {
                                b = 2;
                            }
                            ks9 ks9Var = new ks9(context);
                            Parcel parcelG0 = b3gVarH.G0();
                            u1g.c(parcelG0, ks9Var);
                            parcelG0.writeInt(0);
                            b3gVarH.H0(parcelG0, 10);
                        } catch (RemoteException unused) {
                        }
                        int i3 = b;
                        "loadedRenderer: ".concat(i3 != 1 ? i3 != 2 ? "null" : "LATEST" : "LEGACY");
                    } catch (RemoteException e2) {
                        throw new RuntimeRemoteException(e2);
                    }
                } catch (GooglePlayServicesNotAvailableException e3) {
                    return e3.a;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return 0;
    }

    public static aj4 E(long j2, Runnable runnable, hu3 hu3Var) {
        return p74.a.invokeOnTimeout(j2, runnable, hu3Var);
    }

    public static boolean F(String str) {
        return "service.unavailable".equals(str) || "io.exception".equals(str) || "service.timeout".equals(str);
    }

    public static boolean G(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static void H(MediaFormat mediaFormat, z23 z23Var) {
        if (z23Var != null) {
            I(mediaFormat, "color-transfer", z23Var.c);
            I(mediaFormat, "color-standard", z23Var.a);
            I(mediaFormat, "color-range", z23Var.b);
            byte[] bArr = z23Var.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
    }

    public static void I(MediaFormat mediaFormat, String str, int i2) {
        if (i2 != -1) {
            mediaFormat.setInteger(str, i2);
        }
    }

    public static int N(int i2) {
        int i3;
        int i4;
        if (!((i2 & (-2097152)) == -2097152) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0) {
            return -1;
        }
        int i5 = (i2 >>> 12) & 15;
        int i6 = (i2 >>> 10) & 3;
        if (i5 == 0 || i5 == 15 || i6 == 3) {
            return -1;
        }
        if (i4 == 1) {
            return i3 == 3 ? 1152 : 576;
        }
        if (i4 == 2) {
            return 1152;
        }
        if (i4 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    public static boolean O(Parcel parcel, int i2) {
        g0(parcel, i2, 4);
        return parcel.readInt() != 0;
    }

    public static byte P(Parcel parcel, int i2) {
        g0(parcel, i2, 4);
        return (byte) parcel.readInt();
    }

    public static float Q(Parcel parcel, int i2) {
        g0(parcel, i2, 4);
        return parcel.readFloat();
    }

    public static Float R(Parcel parcel, int i2) {
        int iV = V(parcel, i2);
        if (iV == 0) {
            return null;
        }
        f0(parcel, iV);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder S(Parcel parcel, int i2) {
        int iV = V(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iV);
        return strongBinder;
    }

    public static int T(Parcel parcel, int i2) {
        g0(parcel, i2, 4);
        return parcel.readInt();
    }

    public static long U(Parcel parcel, int i2) {
        g0(parcel, i2, 8);
        return parcel.readLong();
    }

    public static int V(Parcel parcel, int i2) {
        return (i2 & (-65536)) != -65536 ? (char) (i2 >> 16) : parcel.readInt();
    }

    public static final void W(int i2, int i3, Object[] objArr) {
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static void X(MediaFormat mediaFormat, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mediaFormat.setByteBuffer(wn6.h(i2, "csd-"), ByteBuffer.wrap((byte[]) list.get(i2)));
        }
    }

    public static void Y(Parcel parcel, int i2) {
        parcel.setDataPosition(parcel.dataPosition() + V(parcel, i2));
    }

    public static e9e Z(int i2, pda pdaVar) {
        int iT = hr1.t(i2);
        if (iT == 0) {
            yn6 icon = pdaVar.getIcon();
            cfe text = pdaVar.getText();
            pdaVar.b().a.getClass();
            return new e9e(icon.f, text.e, -16745729, true);
        }
        if (iT != 1) {
            if (iT == 2) {
                return new e9e(pdaVar.c().b.f, pdaVar.c().c.h, pdaVar.c().c.h, false);
            }
            throw new NoWhenBranchMatchedException();
        }
        yn6 icon2 = pdaVar.getIcon();
        cfe text2 = pdaVar.getText();
        return new e9e(icon2.i, text2.f, pdaVar.b().a.g, true);
    }

    public static final int a(int i2, int i3, int i4) {
        int i5 = i2 - (i2 % 16);
        int i6 = i5 / i3;
        if (i6 == 9) {
            return i5;
        }
        int i7 = i3 * 9;
        int i8 = i7 % 16;
        if (i8 == 0) {
            return i7;
        }
        int i9 = i7 - i8;
        int i10 = 9 - i6;
        int i11 = i4 - i9;
        return (i10 <= 0 || i11 <= 0) ? i9 : i9 + (Math.min(i10, i11 / 16) * 16);
    }

    public static void a0(ms9 ms9Var, of3 of3Var, of3 of3Var2, j6 j6Var) throws InterruptedException {
        c97 c97Var = new c97(of3Var, of3Var2, j6Var);
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        x63 x63Var = new x63(1, linkedBlockingQueue);
        c97Var.d(x63Var);
        ms9Var.a(x63Var);
        while (!x63Var.h()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e2) {
                    x63Var.f();
                    c97Var.onError(e2);
                    return;
                }
            }
            if (x63Var.h() || objPoll == x63.c || ap9.b(c97Var, objPoll)) {
                return;
            }
        }
    }

    public static final boolean b(Object[] objArr, int i2, int i3, List list) {
        if (i3 != list.size()) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!hhd.f(objArr[i2 + i4], list.get(i4))) {
                return false;
            }
        }
        return true;
    }

    public static int b0(Context context, int i2) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i2});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final String c(Object[] objArr, int i2, int i3, Collection collection) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void d(e4e e4eVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i2 = 0;
        while (i2 < length) {
            Object obj = objArr[i2];
            i2++;
            if (obj == null) {
                e4eVar.W(i2);
            } else if (obj instanceof byte[]) {
                e4eVar.k(i2, (byte[]) obj);
            } else if (obj instanceof Float) {
                e4eVar.h(i2, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                e4eVar.h(i2, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                e4eVar.j(i2, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                e4eVar.j(i2, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                e4eVar.j(i2, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                e4eVar.j(i2, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                e4eVar.f(i2, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i2 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                e4eVar.j(i2, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static final void d0(bve bveVar) {
        bveVar.c(z24.class, new lq9(21));
        bveVar.e(r43.class, new ho7(28));
        bveVar.c(pf4.class, new lq9(22));
        bveVar.e(pab.class, new ho7(29));
        bveVar.e(o5b.class, new n5b(0));
        bveVar.e(qb.class, new n5b(1));
        bveVar.e(p5b.class, new n5b(2));
        bveVar.c(pf4.class, new lq9(23));
        bveVar.c(pf4.class, new lq9(24));
    }

    public static ug4 e(hhd hhdVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        wg4 wg4Var;
        xg4 xg4Var;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i2;
        wg4 wg4Var2;
        wg4 wg4Var3;
        int i3;
        int i4;
        xg4 xg4Var2;
        xg4 xg4Var3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iC = hhdVar.C();
        int iB = hhdVar.B();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        wg4 wg4Var4 = new wg4();
        int i11 = 0;
        wg4Var4.a = 0;
        wg4Var4.b = iC;
        wg4Var4.c = 0;
        wg4Var4.d = iB;
        arrayList6.add(wg4Var4);
        int i12 = iC + iB;
        int i13 = 1;
        int i14 = (((i12 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i14];
        int i15 = i14 / 2;
        int[] iArr2 = new int[i14];
        ArrayList arrayList7 = new ArrayList();
        while (!arrayList6.isEmpty()) {
            wg4 wg4Var5 = (wg4) arrayList6.remove(arrayList6.size() - i13);
            if (wg4Var5.b() < i13 || wg4Var5.a() < i13) {
                arrayList = arrayList6;
                arrayList2 = arrayList7;
                wg4Var = wg4Var5;
                xg4Var = null;
            } else {
                int iA = ((wg4Var5.a() + wg4Var5.b()) + i13) / 2;
                int i16 = i13 + i15;
                iArr[i16] = wg4Var5.a;
                iArr2[i16] = wg4Var5.b;
                int i17 = i11;
                while (i17 < iA) {
                    int i18 = Math.abs(wg4Var5.b() - wg4Var5.a()) % 2 == i13 ? i13 : i11;
                    int iB2 = wg4Var5.b() - wg4Var5.a();
                    int i19 = -i17;
                    int i20 = i19;
                    while (true) {
                        if (i20 > i17) {
                            arrayList = arrayList6;
                            i3 = i11;
                            arrayList2 = arrayList7;
                            i4 = iA;
                            xg4Var2 = null;
                            break;
                        }
                        if (i20 == i19 || (i20 != i17 && iArr[i20 + 1 + i15] > iArr[(i20 - 1) + i15])) {
                            i8 = iArr[i20 + 1 + i15];
                            i9 = i8;
                        } else {
                            i8 = iArr[(i20 - 1) + i15];
                            i9 = i8 + 1;
                        }
                        i4 = iA;
                        arrayList = arrayList6;
                        int i21 = ((i9 - wg4Var5.a) + wg4Var5.c) - i20;
                        int i22 = (i17 == 0 || i9 != i8) ? i21 : i21 - 1;
                        arrayList2 = arrayList7;
                        while (i9 < wg4Var5.b && i21 < wg4Var5.d && hhdVar.g(i9, i21)) {
                            i9++;
                            i21++;
                        }
                        iArr[i20 + i15] = i9;
                        if (i18 != 0) {
                            int i23 = iB2 - i20;
                            i10 = i18;
                            if (i23 >= i19 + 1 && i23 <= i17 - 1 && iArr2[i23 + i15] <= i9) {
                                xg4Var2 = new xg4();
                                xg4Var2.a = i8;
                                xg4Var2.b = i22;
                                xg4Var2.c = i9;
                                xg4Var2.d = i21;
                                i3 = 0;
                                xg4Var2.e = false;
                                break;
                            }
                        } else {
                            i10 = i18;
                        }
                        i20 += 2;
                        i11 = 0;
                        iA = i4;
                        arrayList6 = arrayList;
                        arrayList7 = arrayList2;
                        i18 = i10;
                    }
                    if (xg4Var2 != null) {
                        xg4Var = xg4Var2;
                        wg4Var = wg4Var5;
                        break;
                    }
                    int i24 = (wg4Var5.b() - wg4Var5.a()) % 2 == 0 ? 1 : i3;
                    int iB3 = wg4Var5.b() - wg4Var5.a();
                    int i25 = i19;
                    while (true) {
                        if (i25 > i17) {
                            wg4Var = wg4Var5;
                            xg4Var3 = null;
                            break;
                        }
                        if (i25 == i19 || (i25 != i17 && iArr2[i25 + 1 + i15] < iArr2[(i25 - 1) + i15])) {
                            i5 = iArr2[i25 + 1 + i15];
                            i6 = i5;
                        } else {
                            i5 = iArr2[(i25 - 1) + i15];
                            i6 = i5 - 1;
                        }
                        int i26 = wg4Var5.d - ((wg4Var5.b - i6) - i25);
                        int i27 = (i17 == 0 || i6 != i5) ? i26 : i26 + 1;
                        while (i6 > wg4Var5.a && i26 > wg4Var5.c) {
                            wg4Var = wg4Var5;
                            if (!hhdVar.g(i6 - 1, i26 - 1)) {
                                break;
                            }
                            i6--;
                            i26--;
                            wg4Var5 = wg4Var;
                        }
                        wg4Var = wg4Var5;
                        iArr2[i25 + i15] = i6;
                        if (i24 != 0 && (i7 = iB3 - i25) >= i19 && i7 <= i17 && iArr[i7 + i15] >= i6) {
                            xg4Var3 = new xg4();
                            xg4Var3.a = i6;
                            xg4Var3.b = i26;
                            xg4Var3.c = i5;
                            xg4Var3.d = i27;
                            xg4Var3.e = true;
                            break;
                        }
                        i25 += 2;
                        wg4Var5 = wg4Var;
                    }
                    if (xg4Var3 != null) {
                        xg4Var = xg4Var3;
                        break;
                    }
                    i17++;
                    iA = i4;
                    arrayList6 = arrayList;
                    arrayList7 = arrayList2;
                    wg4Var5 = wg4Var;
                    i13 = 1;
                    i11 = 0;
                }
                arrayList = arrayList6;
                arrayList2 = arrayList7;
                wg4Var = wg4Var5;
                xg4Var = null;
            }
            if (xg4Var != null) {
                if (xg4Var.a() > 0) {
                    int i28 = xg4Var.d;
                    int i29 = xg4Var.b;
                    int i30 = i28 - i29;
                    int i31 = xg4Var.c;
                    int i32 = xg4Var.a;
                    int i33 = i31 - i32;
                    arrayList5.add(i30 != i33 ? xg4Var.e ? new tg4(i32, i29, xg4Var.a()) : i30 > i33 ? new tg4(i32, i29 + 1, xg4Var.a()) : new tg4(i32 + 1, i29, xg4Var.a()) : new tg4(i32, i29, i33));
                }
                if (arrayList2.isEmpty()) {
                    wg4Var2 = new wg4();
                    arrayList4 = arrayList2;
                    wg4Var3 = wg4Var;
                    i2 = 1;
                } else {
                    i2 = 1;
                    arrayList4 = arrayList2;
                    wg4Var2 = (wg4) arrayList4.remove(arrayList2.size() - 1);
                    wg4Var3 = wg4Var;
                }
                wg4Var2.a = wg4Var3.a;
                wg4Var2.c = wg4Var3.c;
                wg4Var2.b = xg4Var.a;
                wg4Var2.d = xg4Var.b;
                arrayList3 = arrayList;
                arrayList3.add(wg4Var2);
                wg4Var3.b = wg4Var3.b;
                wg4Var3.d = wg4Var3.d;
                wg4Var3.a = xg4Var.c;
                wg4Var3.c = xg4Var.d;
                arrayList3.add(wg4Var3);
            } else {
                arrayList3 = arrayList;
                arrayList4 = arrayList2;
                i2 = 1;
                arrayList4.add(wg4Var);
            }
            i13 = i2;
            arrayList6 = arrayList3;
            arrayList7 = arrayList4;
            i11 = 0;
        }
        Collections.sort(arrayList5, c);
        return new ug4(hhdVar, arrayList5, iArr, iArr2);
    }

    public static int e0(Parcel parcel) {
        int i2 = parcel.readInt();
        int iV = V(parcel, i2);
        char c2 = (char) i2;
        int iDataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new SafeParcelReader$ParseException(parcel, "Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i2))));
        }
        int i3 = iV + iDataPosition;
        if (i3 < iDataPosition || i3 > parcel.dataSize()) {
            throw new SafeParcelReader$ParseException(parcel, me4.g("Size read is invalid start=", iDataPosition, i3, " end="));
        }
        return i3;
    }

    public static void f(int i2) {
        if (2 > i2 || i2 >= 37) {
            StringBuilder sbM = me4.m(i2, "radix ", " was not in valid range ");
            sbM.append(new fz6(2, 36, 1));
            throw new IllegalArgumentException(sbM.toString());
        }
    }

    public static void f0(Parcel parcel, int i2) {
        if (i2 == 4) {
            return;
        }
        throw new SafeParcelReader$ParseException(parcel, "Expected size 4 got " + i2 + " (0x" + Integer.toHexString(i2) + ")");
    }

    public static void g0(Parcel parcel, int i2, int i3) {
        int iV = V(parcel, i2);
        if (iV == i3) {
            return;
        }
        throw new SafeParcelReader$ParseException(parcel, wn6.l(rf0.i("Expected size ", i3, " got ", iV, " (0x"), Integer.toHexString(iV), ")"));
    }

    public static d10 i(RectF rectF) {
        if (rectF == null) {
            return null;
        }
        return new d10(rectF.left, rectF.top, rectF.right, rectF.bottom, 2);
    }

    public static Bundle j(Parcel parcel, int i2) {
        int iV = V(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iV);
        return bundle;
    }

    public static xu5 k(MediaFormat mediaFormat) {
        float integer;
        byte[] bArr;
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l(mediaFormat.getString("mime"));
        uu5Var.d = mediaFormat.getString("language");
        uu5Var.h = w(mediaFormat, "max-bitrate", -1);
        uu5Var.g = w(mediaFormat, "bitrate", -1);
        uu5Var.i = mediaFormat.getString("codecs-string");
        if (mediaFormat.containsKey("frame-rate")) {
            try {
                integer = mediaFormat.getFloat("frame-rate");
            } catch (ClassCastException unused) {
                integer = mediaFormat.getInteger("frame-rate");
            }
        } else {
            integer = -1.0f;
        }
        uu5Var.u = integer;
        uu5Var.s = w(mediaFormat, "width", -1);
        uu5Var.t = w(mediaFormat, "height", -1);
        uu5Var.w = (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) ? mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height") : 1.0f;
        uu5Var.n = w(mediaFormat, "max-input-size", -1);
        int i2 = 0;
        uu5Var.v = w(mediaFormat, "rotation-degrees", 0);
        z23 z23Var = null;
        if (oze.a >= 24) {
            int iW = w(mediaFormat, "color-standard", -1);
            int iW2 = w(mediaFormat, "color-range", -1);
            int iW3 = w(mediaFormat, "color-transfer", -1);
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            if (byteBuffer != null) {
                byte[] bArr2 = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr2);
                bArr = bArr2;
            } else {
                bArr = null;
            }
            if (iW != -1 || iW2 != -1 || iW3 != -1 || bArr != null) {
                z23Var = new z23(iW, iW2, iW3, -1, -1, bArr);
            }
        }
        uu5Var.z = z23Var;
        uu5Var.B = w(mediaFormat, "sample-rate", -1);
        uu5Var.A = w(mediaFormat, "channel-count", -1);
        uu5Var.C = w(mediaFormat, "pcm-encoding", -1);
        ete.l(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i3 = 0;
        while (true) {
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-" + i2);
            if (byteBuffer2 == null) {
                uu5Var.p = ws6.h(i3, objArrCopyOf);
                return new xu5(uu5Var);
            }
            byte[] bArr3 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr3);
            byteBuffer2.rewind();
            int i4 = i3 + 1;
            if (objArrCopyOf.length < i4) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, ms6.h(objArrCopyOf.length, i4));
            }
            objArrCopyOf[i3] = bArr3;
            i2++;
            i3 = i4;
        }
    }

    public static MediaFormat l(xu5 xu5Var) {
        int i2;
        MediaFormat mediaFormat = new MediaFormat();
        I(mediaFormat, "bitrate", xu5Var.i);
        I(mediaFormat, "max-bitrate", xu5Var.h);
        I(mediaFormat, "channel-count", xu5Var.B);
        H(mediaFormat, xu5Var.A);
        String str = xu5Var.n;
        if (str != null) {
            mediaFormat.setString("mime", str);
        }
        String str2 = xu5Var.j;
        if (str2 != null) {
            mediaFormat.setString("codecs-string", str2);
        }
        float f2 = xu5Var.v;
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        I(mediaFormat, "width", xu5Var.t);
        I(mediaFormat, "height", xu5Var.u);
        X(mediaFormat, xu5Var.q);
        int i3 = xu5Var.D;
        if (i3 != -1) {
            I(mediaFormat, "exo-pcm-encoding-int", i3);
            if (i3 == 0) {
                i2 = 0;
            } else if (i3 != 2) {
                i2 = 3;
                if (i3 != 3) {
                    i2 = 4;
                    if (i3 != 4) {
                        i2 = 21;
                        if (i3 != 21) {
                            i2 = 22;
                            if (i3 == 22) {
                            }
                        }
                    }
                }
            } else {
                i2 = 2;
            }
            mediaFormat.setInteger("pcm-encoding", i2);
        }
        String str3 = xu5Var.d;
        if (str3 != null) {
            mediaFormat.setString("language", str3);
        }
        I(mediaFormat, "max-input-size", xu5Var.o);
        I(mediaFormat, "sample-rate", xu5Var.C);
        I(mediaFormat, "caption-service-number", xu5Var.G);
        mediaFormat.setInteger("rotation-degrees", xu5Var.w);
        int i4 = xu5Var.e;
        int i5 = 1;
        mediaFormat.setInteger("is-autoselect", (i4 & 4) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-default", (i4 & 1) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-forced-subtitle", (i4 & 2) != 0 ? 1 : 0);
        mediaFormat.setInteger("encoder-delay", xu5Var.E);
        mediaFormat.setInteger("encoder-padding", xu5Var.F);
        float f3 = xu5Var.x;
        mediaFormat.setFloat("exo-pixel-width-height-ratio-float", f3);
        int i6 = 1073741824;
        if (f3 < 1.0f) {
            i5 = (int) (f3 * 1073741824);
        } else if (f3 > 1.0f) {
            i5 = 1073741824;
            i6 = (int) (1073741824 / f3);
        } else {
            i6 = 1;
        }
        mediaFormat.setInteger("sar-width", i5);
        mediaFormat.setInteger("sar-height", i6);
        return mediaFormat;
    }

    public static Parcelable m(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iV = V(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iV);
        return parcelable;
    }

    public static String n(Parcel parcel, int i2) {
        int iV = V(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iV);
        return string;
    }

    public static Object[] o(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iV = V(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iV);
        return objArrCreateTypedArray;
    }

    public static ArrayList p(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iV = V(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iV);
        return arrayListCreateTypedArrayList;
    }

    public static Object q(hd4 hd4Var, long j2, Continuation continuation) {
        jue jueVar = jue.a;
        if (j2 <= 0) {
            return jueVar;
        }
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        hd4Var.mo17scheduleResumeAfterDelay(j2, zv1Var);
        Object objM = zv1Var.m();
        return objM == pu3.a ? objM : jueVar;
    }

    public static void r(Parcel parcel, int i2) {
        if (parcel.dataPosition() != i2) {
            throw new SafeParcelReader$ParseException(parcel, wn6.h(i2, "Overread allowed size end="));
        }
    }

    public static final boolean s(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final coe t(String str) {
        lg7 lg7VarA = q;
        if (lg7VarA == null) {
            lg7 lg7VarC = hwf.c();
            try {
                Iterator it = Arrays.asList(new pne()).iterator();
                while (it.hasNext()) {
                    lg7VarC.add(it.next());
                }
                q = lg7VarC;
                lg7VarA = hwf.a(lg7VarC);
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
        if (lg7VarA.getSize() > 1) {
            throw new IllegalStateException("More then one manifest found: ".concat(o23.c0(lg7VarA, null, null, null, x51.C0, 31)).toString());
        }
        if (lg7VarA.getSize() != 1) {
            return null;
        }
        coe coeVar = (coe) lg7VarA.get(0);
        if (hhd.f(coeVar.a(), str)) {
            return coeVar;
        }
        throw new IllegalStateException(("Unexpected " + coeVar.getClass().getName() + ".applicationId()").toString());
    }

    public static final w67 u(syc sycVar) {
        if (sycVar instanceof tyc) {
            return u(((tyc) sycVar).a);
        }
        return null;
    }

    public static int v(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (!((i2 & (-2097152)) == -2097152) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = e[i6];
        if (i3 == 2) {
            i7 /= 2;
        } else if (i3 == 0) {
            i7 /= 4;
        }
        int i8 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? f[i5 - 1] : g[i5 - 1]) * 12) / i7) + i8) * 4;
        }
        int i9 = i3 == 3 ? i4 == 2 ? h[i5 - 1] : i[i5 - 1] : j[i5 - 1];
        if (i3 == 3) {
            return ((i9 * 144) / i7) + i8;
        }
        return (((i4 == 1 ? 72 : 144) * i9) / i7) + i8;
    }

    public static int w(MediaFormat mediaFormat, String str, int i2) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i2;
    }

    public static final l77 x() {
        d0e d0eVar = d0e.a;
        d0e d0eVar2 = d0e.a;
        return new xr9();
    }

    public static final int z(n13 n13Var, int i2) {
        int iC = n13Var.c();
        n13Var.u(i2);
        int i3 = 1;
        while (n13Var.s() == i2) {
            n13Var.u(i2);
            i3++;
        }
        n13Var.t(iC);
        return i3;
    }

    public int B(View view) {
        return 0;
    }

    public int C(View view) {
        return 0;
    }

    public void J(View view, int i2) {
    }

    public void K(int i2) {
    }

    public abstract void L(View view, int i2, int i3);

    public abstract void M(View view, float f2, float f3);

    public abstract boolean c0(View view, int i2);

    public int g(View view, int i2) {
        return 0;
    }

    public int h(View view, int i2) {
        return 0;
    }

    public int y(int i2) {
        return i2;
    }
}
