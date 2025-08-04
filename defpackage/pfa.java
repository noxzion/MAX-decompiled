package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.io.CharConversionException;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import one.me.android.OneMeApplication;

/* loaded from: classes.dex */
public abstract class pfa {
    public static final String[] a = {"standard", "accelerate", "decelerate", "linear"};
    public static final byte[] b = {0, 0, 0, 1};
    public static final float[] c = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object d = new Object();
    public static int[] e = new int[10];
    public static final Object f = new Object();
    public static boolean g;
    public static int h;
    public static Context i;
    public static b3g j;

    /* JADX WARN: Removed duplicated region for block: B:139:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.yf9 A(int r30, byte[] r31, int r32) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pfa.A(int, byte[], int):yf9");
    }

    public static void B(String str) throws CharConversionException {
        throw new CharConversionException(wn6.i("Unsupported UCS-4 endianness (", str, ") detected"));
    }

    public static boolean C(xu5 xu5Var, j93 j93Var, int i2, iqe iqeVar, l13 l13Var, ad9 ad9Var) {
        a39 a39Var;
        if (j93Var.a.size() <= 1) {
            ws6 ws6Var = j93Var.a;
            if (((hs4) ws6Var.get(i2)).a.size() <= 1) {
                if (l13Var.j()) {
                    return true;
                }
                String str = iqeVar.b;
                if (str != null && !str.equals(xu5Var.n)) {
                    return true;
                }
                if (iqeVar.b == null && !ad9Var.h(xu5Var.n)) {
                    return true;
                }
                gs4 gs4Var = (gs4) ((hs4) ws6Var.get(i2)).a.get(0);
                if (gs4Var.d && (a39Var = xu5Var.k) != null) {
                    int i3 = 0;
                    while (true) {
                        x29[] x29VarArr = a39Var.a;
                        if (i3 >= x29VarArr.length) {
                            break;
                        }
                        if (x29VarArr[i3] instanceof ckd) {
                            return true;
                        }
                        i3++;
                    }
                }
                return (gs4Var.g.a.isEmpty() && j93Var.c.a.isEmpty()) ? false : true;
            }
        }
        return !j93Var.e;
    }

    public static boolean D(xu5 xu5Var, j93 j93Var, int i2, iqe iqeVar, l13 l13Var, ad9 ad9Var) {
        if (j93Var.a.size() <= 1) {
            ws6 ws6Var = j93Var.a;
            if (((hs4) ws6Var.get(i2)).a.size() <= 1) {
                gs4 gs4Var = (gs4) ((hs4) ws6Var.get(i2)).a.get(0);
                if (l13Var.d() || iqeVar.d != 0) {
                    return true;
                }
                String str = iqeVar.c;
                if (str != null && !str.equals(xu5Var.n)) {
                    return true;
                }
                if ((str == null && !ad9Var.h(xu5Var.n)) || xu5Var.x != 1.0f) {
                    return true;
                }
                ws6 ws6Var2 = gs4Var.g.b;
                return !ws6Var2.isEmpty() && u(ws6Var2, xu5Var) == -1.0f;
            }
        }
        return !j93Var.f;
    }

    public static void E(wx1 wx1Var) {
        int iM = wx1Var.m() + 1;
        wx1Var.t(8);
        for (int i2 = 0; i2 < iM; i2++) {
            wx1Var.m();
            wx1Var.m();
            wx1Var.s();
        }
        wx1Var.t(20);
    }

    public static int F(int i2, byte[] bArr) {
        int i3;
        synchronized (d) {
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
                    int[] iArr = e;
                    if (iArr.length <= i5) {
                        e = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    e[i5] = i4;
                    i4 += 3;
                    i5++;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = e[i8] - i7;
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

    public static final Iterator G(Iterator it, int i2, int i3, boolean z) {
        return !it.hasNext() ? gw4.a : r1g.r(new xjd(i2, i3, it, z, null));
    }

    public static b3g H(Context context) throws GooglePlayServicesNotAvailableException, ClassNotFoundException {
        a24.o(context);
        "preferredRenderer: ".concat("null");
        b3g b3gVar = j;
        if (b3gVar != null) {
            return b3gVar;
        }
        int i2 = xa6.e;
        int iA = xa6.a(context, 13400000);
        if (iA != 0) {
            throw new GooglePlayServicesNotAvailableException(iA);
        }
        b3g b3gVarJ = J(context, 0);
        j = b3gVarJ;
        try {
            Parcel parcelR = b3gVarJ.R(b3gVarJ.G0(), 9);
            int i3 = parcelR.readInt();
            parcelR.recycle();
            String packageName = context.getPackageName();
            if (i3 == 2 && !packageName.equals("com.google.android.apps.photos")) {
                try {
                    b3g b3gVar2 = j;
                    ks9 ks9Var = new ks9(I(context, 0));
                    Parcel parcelG0 = b3gVar2.G0();
                    u1g.c(parcelG0, ks9Var);
                    b3gVar2.H0(parcelG0, 11);
                } catch (RemoteException e2) {
                    throw new RuntimeRemoteException(e2);
                } catch (UnsatisfiedLinkError unused) {
                    i = null;
                    j = J(context, 1);
                }
            }
            try {
                b3g b3gVar3 = j;
                ks9 ks9Var2 = new ks9(I(context, 0).getResources());
                Parcel parcelG02 = b3gVar3.G0();
                u1g.c(parcelG02, ks9Var2);
                parcelG02.writeInt(19020000);
                b3gVar3.H0(parcelG02, 6);
                return j;
            } catch (RemoteException e3) {
                throw new RuntimeRemoteException(e3);
            }
        } catch (RemoteException e4) {
            throw new RuntimeRemoteException(e4);
        }
    }

    public static Context I(Context context, int i2) throws PackageManager.NameNotFoundException {
        Context contextCreatePackageContext;
        Context context2 = i;
        if (context2 != null) {
            return context2;
        }
        String str = i2 == 1 ? "com.google.android.gms.maps_legacy_dynamite" : "com.google.android.gms.maps_core_dynamite";
        try {
            contextCreatePackageContext = gr4.b(context, gr4.b, str).a;
        } catch (Exception unused) {
            try {
                if (str.equals("com.google.android.gms.maps_dynamite")) {
                    int i3 = xa6.e;
                    contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        contextCreatePackageContext = gr4.b(context, gr4.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception unused2) {
                        int i4 = xa6.e;
                        contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                contextCreatePackageContext = null;
            }
        }
        i = contextCreatePackageContext;
        if (contextCreatePackageContext != null) {
            return contextCreatePackageContext;
        }
        throw new RuntimeException("Unable to load maps module, maps container context is null");
    }

    public static b3g J(Context context, int i2) throws ClassNotFoundException {
        ClassLoader classLoader = I(context, i2).getClassLoader();
        try {
            a24.o(classLoader);
            Class<?> clsLoadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) clsLoadClass.newInstance();
                    if (iBinder == null) {
                        throw new RuntimeException("Unable to load maps module, IBinder for com.google.android.gms.maps.internal.CreatorImpl is null");
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                    return iInterfaceQueryLocalInterface instanceof b3g ? (b3g) iInterfaceQueryLocalInterface : new b3g(iBinder, "com.google.android.gms.maps.internal.ICreator", 3);
                } catch (InstantiationException e2) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(clsLoadClass.getName()), e2);
                }
            } catch (IllegalAccessException e3) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(clsLoadClass.getName()), e3);
            }
        } catch (ClassNotFoundException e4) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e4);
        }
    }

    public static final mq3 a(int i2) {
        int i3 = uq3.$EnumSwitchMapping$0[hr1.t(i2)];
        if (i3 == 1) {
            return new wq3();
        }
        if (i3 == 2) {
            return new sq3();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return sb.toString();
    }

    public static final void c(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException((i2 != i3 ? rf0.g("Both size ", i2, " and step ", i3, " must be greater than zero.") : rf0.f(i2, "size ", " must be greater than zero.")).toString());
        }
    }

    public static void d(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void e(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static int f(long j2, long j3) {
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] g(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            jArr[i2] = iArr[i2];
        }
        return jArr;
    }

    public static void h(q25 q25Var, OutputStream outputStream, int i2) throws IOException {
        byte[] bArr = new byte[8192];
        while (i2 > 0) {
            int iMin = Math.min(i2, 8192);
            int i3 = q25Var.read(bArr, 0, iMin);
            if (i3 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i2 -= i3;
            outputStream.write(bArr, 0, i3);
        }
    }

    public static void i(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i2);
            }
        }
    }

    public static final void j(int i2, int i3) {
        if (i2 > i3) {
            throw new IndexOutOfBoundsException(rf0.g("toIndex (", i2, ") is greater than size (", i3, ")."));
        }
    }

    public static pcb k(Collection collection, mge mgeVar, mge mgeVar2) {
        return new pcb(mgeVar, mgeVar2, p23.B(new kc3(j8a.z0, new hge(l8a.d2), 1, false), new kc3(j8a.B0, new hge(l8a.e2), 2, false)), jjd.j(new wia("profile:memberslist:ids_to_delete", o23.t0(collection))));
    }

    public static pcb l(Collection collection, mge mgeVar, mge mgeVar2) {
        return new pcb(mgeVar, mgeVar2, p23.B(new kc3(j8a.A0, new hge(l8a.d2), 1, false), new kc3(j8a.C0, new hge(l8a.f2), 1, false), new kc3(j8a.B0, new hge(l8a.e2), 2, false)), jjd.j(new wia("profile:memberslist:ids_to_delete", o23.t0(collection))));
    }

    public static int m(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        oyb.k(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            d(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            d(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            d(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    d(zArr);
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

    public static long n(long j2, o62 o62Var) {
        long j3;
        Long lB;
        Long l;
        j4a j4aVar = o62Var.f0;
        if (j4aVar == null) {
            j3 = 0;
        } else {
            j3 = o62Var.g0;
            if (j3 == 0 && (j4aVar.b() == null || ((lB = j4aVar.b()) != null && lB.longValue() == 0))) {
                j3 = o62Var.h0;
            }
        }
        Long[] lArr = {Long.valueOf(o62Var.P), Long.valueOf(j2), Long.valueOf(j3)};
        if (lArr.length == 0) {
            l = null;
        } else {
            Long l2 = lArr[0];
            int i2 = 1;
            int length = lArr.length - 1;
            if (1 <= length) {
                while (true) {
                    Long l3 = lArr[i2];
                    if (l2.compareTo(l3) < 0) {
                        l2 = l3;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            l = l2;
        }
        long jLongValue = (l != null ? l : 0L).longValue();
        return jLongValue == 0 ? o62Var.k : jLongValue;
    }

    public static final es o(View view) {
        return new es(6, new naf(view, null));
    }

    public static int p(Context context) throws Resources.NotFoundException {
        float fraction;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        boolean z = displayMetrics.widthPixels < displayMetrics.heightPixels;
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(z ? tmb.mr_dialog_fixed_width_minor : tmb.mr_dialog_fixed_width_major, typedValue, true);
        int i2 = typedValue.type;
        if (i2 == 5) {
            fraction = typedValue.getDimension(displayMetrics);
        } else {
            if (i2 != 6) {
                return -2;
            }
            int i3 = displayMetrics.widthPixels;
            fraction = typedValue.getFraction(i3, i3);
        }
        return (int) fraction;
    }

    public static int q(int i2) {
        return i2 >= a24.X(((float) 200) * dh4.c().getDisplayMetrics().density) ? a24.X(90 * dh4.c().getDisplayMetrics().density) : i2 >= a24.X(((float) 72) * dh4.c().getDisplayMetrics().density) ? a24.X(36 * dh4.c().getDisplayMetrics().density) : i2 >= a24.X(((float) 64) * dh4.c().getDisplayMetrics().density) ? a24.X(32 * dh4.c().getDisplayMetrics().density) : i2 >= a24.X(((float) 48) * dh4.c().getDisplayMetrics().density) ? a24.X(28 * dh4.c().getDisplayMetrics().density) : i2 >= a24.X(((float) 36) * dh4.c().getDisplayMetrics().density) ? a24.X(24 * dh4.c().getDisplayMetrics().density) : i2 >= a24.X(((float) 32) * dh4.c().getDisplayMetrics().density) ? a24.X(20 * dh4.c().getDisplayMetrics().density) : i2 >= 28 ? a24.X(16 * dh4.c().getDisplayMetrics().density) : a24.X(12 * dh4.c().getDisplayMetrics().density);
    }

    public static int r(String str) {
        int iG = c49.g(str);
        if (iG == 4) {
            return 2;
        }
        return iG;
    }

    public static Matrix s(ms msVar, ms msVar2, int i2) {
        int iT = hr1.t(i2);
        int i3 = msVar.c;
        int i4 = msVar.b;
        int i5 = msVar2.c;
        int i6 = msVar2.b;
        if (iT == 0) {
            Matrix matrix = new Matrix();
            matrix.setScale(i4 / i6, i3 / i5, 0.0f, 0.0f);
            return matrix;
        }
        if (iT == 1) {
            float f2 = i6 / i4;
            float f3 = i5;
            float f4 = f3 / i3;
            float fMin = Math.min(f2, f4);
            Matrix matrix2 = new Matrix();
            matrix2.setScale(fMin / f2, fMin / f4, i6 / 2.0f, f3 / 2.0f);
            return matrix2;
        }
        if (iT != 2) {
            throw new IllegalArgumentException("Unknown scale type = ".concat(i2 != 1 ? i2 != 2 ? i2 != 3 ? "null" : "CENTER_CROP" : "FIT_CENTER" : "NONE"));
        }
        float f5 = i6 / i4;
        float f6 = i5;
        float f7 = f6 / i3;
        float fMax = Math.max(f5, f7);
        Matrix matrix3 = new Matrix();
        matrix3.setScale(fMax / f5, fMax / f7, i6 / 2.0f, f6 / 2.0f);
        return matrix3;
    }

    public static final ArrayList t(pwc pwcVar) {
        ugd ugdVar;
        pwcVar.getClass();
        ArrayList arrayList = new ArrayList(pwcVar.a);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((rwc) next).f) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            rwc rwcVar = (rwc) it2.next();
            yk7 yk7VarO = kjd.O(rwcVar.a);
            String strF = pwcVar.f(rwcVar);
            tk7 tk7Var = rwcVar.a;
            if (strF == null) {
                ugdVar = pwcVar.l(rwcVar);
            } else {
                int i2 = tk7Var.a;
                if (pwcVar.l == 2) {
                    i2 = 7;
                }
                ugdVar = new ugd(i2, strF);
            }
            Uri uriA = kpa.b(rwcVar.c, tk7Var) ? kpa.a(rwcVar.c, tk7Var) : yk7VarO.z0;
            boolean z = tk7Var.a == 7;
            Uri uri = Uri.parse(ugdVar.b);
            kpa kpaVar = rwcVar.c;
            arrayList3.add(new qwc(yk7VarO, z, uri, uriA, null, null, null, kpaVar != null ? kpaVar.X : null));
        }
        return arrayList3;
    }

    public static float u(ws6 ws6Var, xu5 xu5Var) {
        int i2 = xu5Var.w;
        int i3 = i2 % 180;
        int i4 = xu5Var.u;
        int i5 = xu5Var.t;
        int i6 = i3 == 0 ? i5 : i4;
        int i7 = i2 % 180 == 0 ? i4 : i5;
        float f2 = 0.0f;
        for (int i8 = 0; i8 < ws6Var.size(); i8++) {
            uw7 uw7Var = (uw7) ws6Var.get(i8);
            if (!(uw7Var instanceof uw7)) {
                return -1.0f;
            }
            if (uw7Var instanceof flc) {
                flc flcVar = (flc) uw7Var;
                flcVar.getClass();
                float f3 = flcVar.a;
                if (f3 % 90.0f != 0.0f) {
                    return -1.0f;
                }
                f2 += f3;
                float f4 = f2 % 180.0f;
                i6 = f4 == 0.0f ? i5 : i4;
                i7 = f4 == 0.0f ? i4 : i5;
            } else if (!uw7Var.c(i6, i7)) {
                return -1.0f;
            }
        }
        float f5 = f2 % 360.0f;
        if (f5 % 90.0f == 0.0f) {
            return f5;
        }
        return -1.0f;
    }

    public static void v(ad9 ad9Var, ws6 ws6Var, xu5 xu5Var) {
        float fU = u(ws6Var, xu5Var);
        if (fU == 90.0f || fU == 180.0f || fU == 270.0f) {
            int iRound = 360 - Math.round(fU);
            oyb.j("The additional rotation cannot be changed after adding track formats.", ad9Var.e.size() == 0 || ad9Var.v == iRound);
            ad9Var.v = iRound;
        }
    }

    public static final int w(Context context) {
        return Math.min(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels);
    }

    public static final nqc x(Context context) {
        ((OneMeApplication) ((jae) context.getApplicationContext())).getClass();
        return nqc.a;
    }

    public static uf9 y(int i2, byte[] bArr, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        wx1 wx1Var = new wx1(i2 + 2, i3, 4, bArr);
        int i14 = 4;
        wx1Var.t(4);
        int i15 = wx1Var.i(3);
        wx1Var.s();
        int i16 = wx1Var.i(2);
        boolean zH = wx1Var.h();
        int i17 = wx1Var.i(5);
        int i18 = 0;
        for (int i19 = 0; i19 < 32; i19++) {
            if (wx1Var.h()) {
                i18 |= 1 << i19;
            }
        }
        int[] iArr2 = new int[6];
        for (int i20 = 0; i20 < 6; i20++) {
            iArr2[i20] = wx1Var.i(8);
        }
        int i21 = wx1Var.i(8);
        int i22 = 0;
        for (int i23 = 0; i23 < i15; i23++) {
            if (wx1Var.h()) {
                i22 += 89;
            }
            if (wx1Var.h()) {
                i22 += 8;
            }
        }
        wx1Var.t(i22);
        if (i15 > 0) {
            wx1Var.t((8 - i15) * 2);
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
        int i24 = iM3;
        int i25 = iM2;
        int iM8 = wx1Var.m();
        int iM9 = wx1Var.m();
        int iM10 = wx1Var.m();
        int iH = -1;
        int iMax = -1;
        for (int i26 = wx1Var.h() ? 0 : i15; i26 <= i15; i26++) {
            wx1Var.m();
            iMax = Math.max(wx1Var.m(), iMax);
            wx1Var.m();
        }
        wx1Var.m();
        wx1Var.m();
        wx1Var.m();
        wx1Var.m();
        wx1Var.m();
        wx1Var.m();
        if (wx1Var.h() && wx1Var.h()) {
            int i27 = 0;
            while (i27 < i14) {
                int i28 = 0;
                while (i28 < 6) {
                    if (wx1Var.h()) {
                        int iMin = Math.min(64, 1 << ((i27 << 1) + i14));
                        if (i27 > 1) {
                            wx1Var.n();
                        }
                        for (int i29 = 0; i29 < iMin; i29++) {
                            wx1Var.n();
                        }
                    } else {
                        wx1Var.m();
                    }
                    i28 += i27 == 3 ? 3 : 1;
                    i14 = 4;
                }
                i27++;
                i14 = 4;
            }
        }
        wx1Var.t(2);
        if (wx1Var.h()) {
            wx1Var.t(8);
            wx1Var.m();
            wx1Var.m();
            wx1Var.s();
        }
        int iM11 = wx1Var.m();
        int[] iArr3 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i30 = 0;
        int i31 = -1;
        int i32 = -1;
        while (i30 < iM11) {
            if (i30 == 0 || !wx1Var.h()) {
                i8 = iM11;
                i9 = i17;
                i10 = i18;
                iArr = iArr2;
                i11 = i21;
                i12 = iMax;
                int iM12 = wx1Var.m();
                int iM13 = wx1Var.m();
                iArr3 = new int[iM12];
                int i33 = 0;
                while (i33 < iM12) {
                    iArr3[i33] = (i33 > 0 ? iArr3[i33 - 1] : 0) - (wx1Var.m() + 1);
                    wx1Var.s();
                    i33++;
                }
                iArrCopyOf = new int[iM13];
                int i34 = 0;
                while (i34 < iM13) {
                    iArrCopyOf[i34] = wx1Var.m() + 1 + (i34 > 0 ? iArrCopyOf[i34 - 1] : 0);
                    wx1Var.s();
                    i34++;
                }
                i31 = iM12;
                i13 = iM13;
            } else {
                i8 = iM11;
                int i35 = i31 + i32;
                int iM14 = (1 - ((wx1Var.h() ? 1 : 0) * 2)) * (wx1Var.m() + 1);
                i12 = iMax;
                int i36 = i35 + 1;
                i11 = i21;
                boolean[] zArr = new boolean[i36];
                iArr = iArr2;
                for (int i37 = 0; i37 <= i35; i37++) {
                    if (wx1Var.h()) {
                        zArr[i37] = true;
                    } else {
                        zArr[i37] = wx1Var.h();
                    }
                }
                int[] iArr4 = new int[i36];
                int[] iArr5 = new int[i36];
                int i38 = 0;
                for (int i39 = i32 - 1; i39 >= 0; i39--) {
                    int i40 = iArrCopyOf[i39] + iM14;
                    if (i40 < 0 && zArr[i31 + i39]) {
                        iArr4[i38] = i40;
                        i38++;
                    }
                }
                if (iM14 < 0 && zArr[i35]) {
                    iArr4[i38] = iM14;
                    i38++;
                }
                i10 = i18;
                int i41 = i38;
                i9 = i17;
                for (int i42 = 0; i42 < i31; i42++) {
                    int i43 = iArr3[i42] + iM14;
                    if (i43 < 0 && zArr[i42]) {
                        iArr4[i41] = i43;
                        i41++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i41);
                int i44 = 0;
                for (int i45 = i31 - 1; i45 >= 0; i45--) {
                    int i46 = iArr3[i45] + iM14;
                    if (i46 > 0 && zArr[i45]) {
                        iArr5[i44] = i46;
                        i44++;
                    }
                }
                if (iM14 > 0 && zArr[i35]) {
                    iArr5[i44] = iM14;
                    i44++;
                }
                i13 = i44;
                for (int i47 = 0; i47 < i32; i47++) {
                    int i48 = iArrCopyOf[i47] + iM14;
                    if (i48 > 0 && zArr[i31 + i47]) {
                        iArr5[i13] = i48;
                        i13++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i13);
                iArr3 = iArrCopyOf2;
                i31 = i41;
            }
            i30++;
            i32 = i13;
            iM11 = i8;
            iMax = i12;
            i21 = i11;
            iArr2 = iArr;
            i18 = i10;
            i17 = i9;
        }
        int i49 = i17;
        int i50 = i18;
        int[] iArr6 = iArr2;
        int i51 = i21;
        int i52 = iMax;
        if (wx1Var.h()) {
            int iM15 = wx1Var.m();
            for (int i53 = 0; i53 < iM15; i53++) {
                wx1Var.t(iM10 + 5);
            }
        }
        wx1Var.t(2);
        float f2 = 1.0f;
        if (wx1Var.h()) {
            if (wx1Var.h()) {
                int i54 = wx1Var.i(8);
                if (i54 == 255) {
                    int i55 = wx1Var.i(16);
                    int i56 = wx1Var.i(16);
                    if (i55 != 0 && i56 != 0) {
                        f2 = i55 / i56;
                    }
                } else if (i54 < 17) {
                    f2 = c[i54];
                } else {
                    us8.l(i54, "Unexpected aspect_ratio_idc value: ");
                }
            }
            if (wx1Var.h()) {
                wx1Var.s();
            }
            if (wx1Var.h()) {
                wx1Var.t(3);
                i7 = wx1Var.h() ? 1 : 2;
                if (wx1Var.h()) {
                    int i57 = wx1Var.i(8);
                    int i58 = wx1Var.i(8);
                    wx1Var.t(8);
                    iH = z23.h(i57);
                    i5 = z23.i(i58);
                } else {
                    i5 = -1;
                }
            } else {
                i7 = -1;
                i5 = -1;
            }
            if (wx1Var.h()) {
                wx1Var.m();
                wx1Var.m();
            }
            wx1Var.s();
            if (wx1Var.h()) {
                i24 *= 2;
            }
            i6 = i7;
            i4 = i24;
        } else {
            i4 = i24;
            i5 = -1;
            i6 = -1;
        }
        return new uf9(i16, zH, i49, i50, iM8, iM9, iArr6, i51, i25, i4, f2, i52, iH, i6, i5);
    }

    public static Set z(String str) {
        Character ch;
        if (str.length() == 0) {
            return qw4.a;
        }
        String strSubstring = str.substring(h0e.Z(str, '(', 0, false, 6) + 1, h0e.e0(str, ')', 0, 6));
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < strSubstring.length()) {
            char cCharAt = strSubstring.charAt(i3);
            int i5 = i4 + 1;
            if (cCharAt == '\'' || cCharAt == '\"' || cCharAt == '`') {
                if (arrayDeque.isEmpty()) {
                    arrayDeque.push(Character.valueOf(cCharAt));
                } else {
                    Character ch2 = (Character) arrayDeque.peek();
                    if (ch2 != null && ch2.charValue() == cCharAt) {
                        arrayDeque.pop();
                    }
                }
            } else if (cCharAt == '[') {
                if (arrayDeque.isEmpty()) {
                    arrayDeque.push(Character.valueOf(cCharAt));
                }
            } else if (cCharAt == ']') {
                if (!arrayDeque.isEmpty() && (ch = (Character) arrayDeque.peek()) != null && ch.charValue() == '[') {
                    arrayDeque.pop();
                }
            } else if (cCharAt == ',' && arrayDeque.isEmpty()) {
                String strSubstring2 = strSubstring.substring(i2 + 1, i4);
                int length = strSubstring2.length() - 1;
                int i6 = 0;
                boolean z = false;
                while (i6 <= length) {
                    boolean z2 = hhd.o(strSubstring2.charAt(!z ? i6 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i6++;
                    } else {
                        z = true;
                    }
                }
                arrayList.add(strSubstring2.subSequence(i6, length + 1).toString());
                i2 = i4;
            }
            i3++;
            i4 = i5;
        }
        arrayList.add(h0e.B0(strSubstring.substring(i2 + 1)).toString());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str2 = (String) next;
            String[] strArr = p16.d;
            int i7 = 0;
            while (true) {
                if (i7 >= 9) {
                    break;
                }
                if (p0e.Q(str2, strArr[i7], false)) {
                    arrayList2.add(next);
                    break;
                }
                i7++;
            }
        }
        return o23.w0(arrayList2);
    }
}
