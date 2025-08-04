package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.b;
import com.bluelinelabs.conductor.internal.AndroidXLifecycleHandlerImpl;
import java.io.File;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.internal.JsonException;

/* loaded from: classes2.dex */
public abstract class bm3 implements tyd {
    public static boolean Y;
    public static long Z;
    public static ExecutorService b;
    public static final /* synthetic */ int w0 = 0;
    public static final Object a = new Object();
    public static final j06 c = new j06();
    public static final Object o = new Object();
    public static final Object X = new Object();

    public static long A(int i, byte[] bArr) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & 128) == 128) {
            i2 = (i2 & 127) + 128;
        }
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
    }

    public static long B(int i, byte[] bArr) {
        long jA = A(i, bArr);
        long jA2 = A(i + 4, bArr);
        if (jA == 0 && jA2 == 0) {
            return 0L;
        }
        return ((jA2 * 1000) / 4294967296L) + ((jA - 2208988800L) * 1000);
    }

    public static final ebc C(s16 s16Var) {
        ebc ebcVar = new ebc();
        ebcVar.a = s16Var;
        ebcVar.b = smc.Y;
        return ebcVar;
    }

    public static TypedValue D(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean E(int i, Context context, boolean z) {
        TypedValue typedValueD = D(context, i);
        return (typedValueD == null || typedValueD.type != 18) ? z : typedValueD.data != 0;
    }

    public static TypedValue F(int i, Context context, String str) {
        TypedValue typedValueD = D(context, i);
        if (typedValueD != null) {
            return typedValueD;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    public static void H(View view) {
        if (view != null) {
            view.requestFocus();
            view.post(new zo5(view, 10, view));
        }
    }

    public static final void I(int i, int i2, syc sycVar) {
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(sycVar.g(i4));
            }
            i3 >>>= 1;
        }
        String strA = sycVar.a();
        throw new MissingFieldException(arrayList, arrayList.size() == 1 ? "Field '" + ((String) arrayList.get(0)) + "' is required for type with serial name '" + strA + "', but it was missing" : "Fields " + arrayList + " are required for type with serial name '" + strA + "', but they were missing", null);
    }

    public static final String J(String str) {
        int i = 0;
        int i2 = -1;
        if (!h0e.R(str, ":", false)) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = lowerCase.charAt(i3);
                    if (hhd.o(cCharAt, 31) <= 0 || hhd.o(cCharAt, 127) >= 0 || h0e.Z(" #%/:?@[\\]", cCharAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressH = (p0e.Q(str, "[", false) && str.endsWith("]")) ? h(1, str.length() - 1, str) : h(0, str.length(), str);
        if (inetAddressH == null) {
            return null;
        }
        byte[] address = inetAddressH.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressH.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        wr0 wr0Var = new wr0();
        while (i < address.length) {
            if (i == i2) {
                wr0Var.u0(58);
                i += i5;
                if (i == 16) {
                    wr0Var.u0(58);
                }
            } else {
                if (i > 0) {
                    wr0Var.u0(58);
                }
                byte b2 = address[i];
                byte[] bArr = nze.a;
                wr0Var.w0(((b2 & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return wr0Var.p0();
    }

    public static final void K(bve bveVar) {
        bveVar.c(z24.class, new w8d(2));
    }

    public static long a() throws Throwable {
        DatagramSocket datagramSocket;
        long j;
        synchronized (X) {
        }
        InetAddress byName = InetAddress.getByName("time.android.com");
        DatagramSocket datagramSocket2 = new DatagramSocket();
        try {
            datagramSocket2.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jCurrentTimeMillis == 0) {
                Arrays.fill(bArr, 40, 48, (byte) 0);
                j = jCurrentTimeMillis;
                datagramSocket = datagramSocket2;
            } else {
                long j2 = jCurrentTimeMillis / 1000;
                long j3 = jCurrentTimeMillis - (j2 * 1000);
                long j4 = j2 + 2208988800L;
                j = jCurrentTimeMillis;
                bArr[40] = (byte) (j4 >> 24);
                bArr[41] = (byte) (j4 >> 16);
                datagramSocket = datagramSocket2;
                try {
                    bArr[42] = (byte) (j4 >> 8);
                    bArr[43] = (byte) j4;
                    long j5 = (j3 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j5 >> 24);
                    bArr[45] = (byte) (j5 >> 16);
                    bArr[46] = (byte) (j5 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        datagramSocket.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j6 = (jElapsedRealtime2 - jElapsedRealtime) + j;
            byte b2 = bArr[0];
            int i = bArr[1] & 255;
            long jB = B(24, bArr);
            long jB2 = B(32, bArr);
            long jB3 = B(40, bArr);
            e((byte) ((b2 >> 6) & 3), (byte) (b2 & 7), i, jB3);
            long j7 = (j6 + (((jB3 - j6) + (jB2 - jB)) / 2)) - jElapsedRealtime2;
            datagramSocket.close();
            return j7;
        } catch (Throwable th4) {
            th = th4;
            datagramSocket = datagramSocket2;
        }
    }

    public static void b(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt != '\"') {
                sb.append(cCharAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
    }

    public static sgc c(Activity activity, ViewGroup viewGroup, Bundle bundle) {
        ct0.i();
        fc7 fc7VarA = ic7.a(activity, true);
        fc7 fc7Var = fc7VarA;
        if (fc7VarA == null) {
            if (activity instanceof b) {
                AndroidXLifecycleHandlerImpl androidXLifecycleHandlerImpl = new AndroidXLifecycleHandlerImpl();
                vx5 vx5VarP = ((b) activity).P();
                vx5VarP.getClass();
                hd0 hd0Var = new hd0(vx5VarP);
                hd0Var.f(0, androidXLifecycleHandlerImpl, "LifecycleHandler", 1);
                hd0Var.d(false);
                fc7Var = androidXLifecycleHandlerImpl;
            } else {
                qxa qxaVar = new qxa();
                activity.getFragmentManager().beginTransaction().add(qxaVar, "LifecycleHandler").commit();
                fc7Var = qxaVar;
            }
        }
        fc7Var.I(activity);
        f8 f8VarW = fc7Var.w(viewGroup, bundle);
        f8VarW.I();
        f8VarW.e = 1;
        return f8VarW;
    }

    public static final void d(LinkedHashMap linkedHashMap, syc sycVar, String str, int i) {
        String str2 = hhd.f(sycVar.e(), xyc.g) ? "enum value" : "property";
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, Integer.valueOf(i));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + sycVar.g(i) + " is already one of the names for " + str2 + ' ' + sycVar.g(((Number) ju7.Q(linkedHashMap, str)).intValue()) + " in " + sycVar);
    }

    public static void e(byte b2, byte b3, int i, long j) throws IOException {
        if (b2 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b3 != 4 && b3 != 5) {
            throw new IOException(m4b.h(26, b3, "SNTP: Untrusted mode: "));
        }
        if (i == 0 || i > 15) {
            throw new IOException(m4b.h(36, i, "SNTP: Untrusted stratum: "));
        }
        if (j == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }

    public static void f(oz3 oz3Var) {
        if (oz3Var != null) {
            try {
                oz3Var.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d2, code lost:
    
        if (r7 == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d4, code lost:
    
        if (r8 != (-1)) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d6, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00d7, code lost:
    
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00ea, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c A[LOOP:2: B:25:0x004b->B:50:0x008c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x009f A[EDGE_INSN: B:86:0x009f->B:54:0x009f BREAK  A[LOOP:2: B:25:0x004b->B:50:0x008c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.net.InetAddress h(int r17, int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.h(int, int, java.lang.String):java.net.InetAddress");
    }

    public static final tg j(View view) {
        return ((o2a) ((k93) ((vl) ((ug) view.getContext().getApplicationContext())).c.getValue())).c();
    }

    public static final int l(syc sycVar, r57 r57Var, String str) {
        Object objInvoke;
        boolean z = r57Var.a.m;
        j06 j06Var = c;
        u5g u5gVar = r57Var.c;
        if (z && hhd.f(sycVar.e(), xyc.g)) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            zu4 zu4Var = new zu4(sycVar, 12, r57Var);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) u5gVar.b;
            Map map = (Map) concurrentHashMap.get(sycVar);
            Object obj = map != null ? map.get(j06Var) : null;
            objInvoke = obj != null ? obj : null;
            if (objInvoke == null) {
                objInvoke = zu4Var.invoke();
                Object concurrentHashMap2 = concurrentHashMap.get(sycVar);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(sycVar, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(j06Var, objInvoke);
            }
            Integer num = (Integer) ((Map) objInvoke).get(lowerCase);
            if (num != null) {
                return num.intValue();
            }
            return -3;
        }
        x(r57Var, sycVar);
        int iD = sycVar.d(str);
        if (iD != -3 || !r57Var.a.l) {
            return iD;
        }
        zu4 zu4Var2 = new zu4(sycVar, 12, r57Var);
        ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) u5gVar.b;
        Map map2 = (Map) concurrentHashMap3.get(sycVar);
        Object obj2 = map2 != null ? map2.get(j06Var) : null;
        objInvoke = obj2 != null ? obj2 : null;
        if (objInvoke == null) {
            objInvoke = zu4Var2.invoke();
            Object concurrentHashMap4 = concurrentHashMap3.get(sycVar);
            if (concurrentHashMap4 == null) {
                concurrentHashMap4 = new ConcurrentHashMap(2);
                concurrentHashMap3.put(sycVar, concurrentHashMap4);
            }
            ((Map) concurrentHashMap4).put(j06Var, objInvoke);
        }
        Integer num2 = (Integer) ((Map) objInvoke).get(str);
        if (num2 != null) {
            return num2.intValue();
        }
        return -3;
    }

    public static final int m(syc sycVar, r57 r57Var, String str, String str2) {
        int iL = l(sycVar, r57Var, str);
        if (iL != -3) {
            return iL;
        }
        throw new SerializationException(sycVar.a() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static final zv1 n(Continuation continuation) {
        if (!(continuation instanceof DispatchedContinuation)) {
            return new zv1(1, continuation);
        }
        zv1 zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core = ((DispatchedContinuation) continuation).claimReusableCancellableContinuation$kotlinx_coroutines_core();
        if (zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zv1.o;
            Object obj = atomicReferenceFieldUpdater.get(zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core);
            if (!(obj instanceof p73) || ((p73) obj).d == null) {
                zv1.c.set(zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core, 536870911);
                atomicReferenceFieldUpdater.set(zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core, s7.a);
            } else {
                zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core.h();
                zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core = null;
            }
            if (zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core != null) {
                return zv1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core;
            }
        }
        return new zv1(2, continuation);
    }

    public static final void p(rr3 rr3Var) {
        Activity activity = rr3Var.getActivity();
        if (activity != null) {
            q(activity);
        }
    }

    public static final void q(Activity activity) {
        View currentFocus;
        if (activity == null || (currentFocus = activity.getWindow().getCurrentFocus()) == null) {
            return;
        }
        currentFocus.clearFocus();
        try {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        } catch (Throwable unused) {
        }
    }

    public static final void r(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        view.clearFocus();
        try {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        } catch (Throwable unused) {
        }
    }

    public static final void s(yv1 yv1Var, pv1 pv1Var) {
        if (!(yv1Var instanceof zv1)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((zv1) yv1Var).p(pv1Var);
    }

    public static boolean t(EditText editText) {
        return editText.getInputType() != 0;
    }

    public static final boolean u(String str) {
        return p0e.Q(str, "mailto:", false);
    }

    public static final boolean v(String str) {
        return p0e.Q(str, "tel:", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.Map] */
    public static final void w(Context context) {
        LinkedHashMap linkedHashMapSingletonMap;
        if (context.getDatabasePath("androidx.work.workdb").exists()) {
            a24.B().t(ysf.a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath = context.getDatabasePath("androidx.work.workdb");
            File file = new File(qk.a.a(context), "androidx.work.workdb");
            String[] strArr = ysf.b;
            int iS = ju7.S(strArr.length);
            if (iS < 16) {
                iS = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
            for (String str : strArr) {
                linkedHashMap.put(new File(databasePath.getPath() + str), new File(file.getPath() + str));
            }
            if (linkedHashMap.isEmpty()) {
                linkedHashMapSingletonMap = Collections.singletonMap(databasePath, file);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(databasePath, file);
                linkedHashMapSingletonMap = linkedHashMap2;
            }
            for (Map.Entry entry : linkedHashMapSingletonMap.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        a24.B().k0(ysf.a, "Over-writing contents of " + file3);
                    }
                    a24.B().t(ysf.a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    public static final void x(r57 r57Var, syc sycVar) {
        if (hhd.f(sycVar.e(), t0e.f)) {
            r57Var.a.getClass();
        }
    }

    public static void z(Throwable th) {
        if (Error.class.isInstance(th)) {
            throw ((Throwable) Error.class.cast(th));
        }
        if (!RuntimeException.class.isInstance(th)) {
            throw new RuntimeException(th);
        }
        throw ((Throwable) RuntimeException.class.cast(th));
    }

    public abstract void G(Object obj, float f);

    public abstract zb5 g(ah0 ah0Var, z4b z4bVar);

    public abstract void i(zb5 zb5Var, afc afcVar);

    public abstract HashMap k(zb5 zb5Var, int i);

    public abstract float o(Object obj);

    public abstract void y(zb5 zb5Var);
}
