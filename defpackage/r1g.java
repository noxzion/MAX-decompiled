package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Parcel;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public abstract class r1g {
    public static ClassLoader a;
    public static Thread b;
    public static final x3a c = new x3a(28, "PERFORMANCE_METRICS");
    public static final byte[] d = {48, 49, 53, 0};
    public static final byte[] e = {48, 49, 48, 0};
    public static final byte[] f = {48, 48, 57, 0};
    public static final byte[] g = {48, 48, 53, 0};
    public static final byte[] h = {48, 48, 49, 0};
    public static final byte[] i = {48, 48, 49, 0};
    public static final byte[] j = {48, 48, 50, 0};

    public static boolean A(Parcel parcel) {
        return parcel.readByte() == 1;
    }

    public static String B(Parcel parcel) {
        if (parcel.readByte() == 1) {
            return parcel.readString();
        }
        return null;
    }

    public static fte C(yze yzeVar, boolean z, boolean z2) throws ParserException {
        if (z) {
            F(3, yzeVar, false);
        }
        yzeVar.t((int) yzeVar.m(), f22.c);
        long jM = yzeVar.m();
        String[] strArr = new String[(int) jM];
        for (int i2 = 0; i2 < jM; i2++) {
            strArr[i2] = yzeVar.t((int) yzeVar.m(), f22.c);
        }
        if (z2 && (yzeVar.v() & 1) == 0) {
            throw ParserException.a(null, "framing bit expected to be set");
        }
        return new fte(strArr);
    }

    public static long D(int i2, long j2) {
        long j3 = i2;
        e07.j("bytesPerFrame must be greater than 0.", j3 > 0);
        return j2 / j3;
    }

    public static boolean E(int i2, int i3, int i4, int i5) {
        return (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2)) || (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2));
    }

    public static boolean F(int i2, yze yzeVar, boolean z) throws ParserException {
        if (yzeVar.c() < 7) {
            if (z) {
                return false;
            }
            int iC = yzeVar.c();
            StringBuilder sb = new StringBuilder(29);
            sb.append("too short header: ");
            sb.append(iC);
            throw ParserException.a(null, sb.toString());
        }
        if (yzeVar.v() != i2) {
            if (z) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i2));
            throw ParserException.a(null, strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "));
        }
        if (yzeVar.v() == 118 && yzeVar.v() == 111 && yzeVar.v() == 114 && yzeVar.v() == 98 && yzeVar.v() == 105 && yzeVar.v() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.a(null, "expected characters 'vorbis'");
    }

    public static final int G(int i2, float f2) {
        return Color.argb(a24.X(f2 * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    public static void H(Parcel parcel, String str) {
        byte b2 = str != null ? (byte) 1 : (byte) 0;
        parcel.writeByte(b2);
        if (b2 != 0) {
            parcel.writeString(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0093 A[Catch: all -> 0x008f, PHI: r1
  0x0093: PHI (r1v4 java.lang.Thread) = (r1v3 java.lang.Thread), (r1v14 java.lang.Thread) binds: [B:7:0x000a, B:47:0x008c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000c, B:46:0x008a, B:61:0x00a2, B:12:0x001f, B:52:0x0092, B:53:0x0093, B:64:0x00a6, B:65:0x00a7, B:54:0x0094, B:60:0x00a1, B:59:0x009e, B:13:0x0020, B:15:0x002d, B:25:0x0046, B:26:0x004d, B:28:0x0058, B:34:0x006d, B:35:0x0074, B:43:0x0085, B:44:0x0088, B:18:0x003c), top: B:80:0x0003, inners: #2, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized java.lang.ClassLoader I() {
        /*
            java.lang.Class<r1g> r0 = defpackage.r1g.class
            monitor-enter(r0)
            java.lang.ClassLoader r1 = defpackage.r1g.a     // Catch: java.lang.Throwable -> L8f
            if (r1 != 0) goto La7
            java.lang.Thread r1 = defpackage.r1g.b     // Catch: java.lang.Throwable -> L8f
            r2 = 0
            if (r1 != 0) goto L93
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L8f
            java.lang.Thread r1 = r1.getThread()     // Catch: java.lang.Throwable -> L8f
            java.lang.ThreadGroup r1 = r1.getThreadGroup()     // Catch: java.lang.Throwable -> L8f
            if (r1 != 0) goto L1d
            r1 = r2
            goto L8a
        L1d:
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L8f
            int r4 = r1.activeGroupCount()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            java.lang.ThreadGroup[] r5 = new java.lang.ThreadGroup[r4]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            r1.enumerate(r5)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            r6 = 0
            r7 = r6
        L2b:
            if (r7 >= r4) goto L43
            r8 = r5[r7]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            java.lang.String r9 = "dynamiteLoader"
            java.lang.String r10 = r8.getName()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            boolean r9 = r9.equals(r10)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            if (r9 == 0) goto L3c
            goto L44
        L3c:
            int r7 = r7 + 1
            goto L2b
        L3f:
            r1 = move-exception
            goto L91
        L41:
            r1 = move-exception
            goto L83
        L43:
            r8 = r2
        L44:
            if (r8 != 0) goto L4d
            java.lang.ThreadGroup r8 = new java.lang.ThreadGroup     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            java.lang.String r4 = "dynamiteLoader"
            r8.<init>(r1, r4)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
        L4d:
            int r1 = r8.activeCount()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            java.lang.Thread[] r4 = new java.lang.Thread[r1]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            r8.enumerate(r4)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
        L56:
            if (r6 >= r1) goto L6a
            r5 = r4[r6]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            java.lang.String r7 = "GmsDynamite"
            java.lang.String r9 = r5.getName()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            boolean r7 = r7.equals(r9)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L41
            if (r7 == 0) goto L67
            goto L6b
        L67:
            int r6 = r6 + 1
            goto L56
        L6a:
            r5 = r2
        L6b:
            if (r5 != 0) goto L88
            xw r1 = new xw     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L81
            java.lang.String r4 = "GmsDynamite"
            r1.<init>(r8, r4)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L81
            r1.setContextClassLoader(r2)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L7c
            r1.start()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L7c
            r5 = r1
            goto L88
        L7c:
            r4 = move-exception
            r5 = r1
            goto L85
        L7f:
            r4 = r1
            goto L85
        L81:
            r1 = move-exception
            goto L7f
        L83:
            r4 = r1
            r5 = r2
        L85:
            r4.getMessage()     // Catch: java.lang.Throwable -> L3f
        L88:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            r1 = r5
        L8a:
            defpackage.r1g.b = r1     // Catch: java.lang.Throwable -> L8f
            if (r1 != 0) goto L93
            goto La2
        L8f:
            r1 = move-exception
            goto Lab
        L91:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            throw r1     // Catch: java.lang.Throwable -> L8f
        L93:
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L8f
            java.lang.Thread r3 = defpackage.r1g.b     // Catch: java.lang.Throwable -> L9b java.lang.SecurityException -> L9d
            java.lang.ClassLoader r2 = r3.getContextClassLoader()     // Catch: java.lang.Throwable -> L9b java.lang.SecurityException -> L9d
            goto La1
        L9b:
            r2 = move-exception
            goto La5
        L9d:
            r3 = move-exception
            r3.getMessage()     // Catch: java.lang.Throwable -> L9b
        La1:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9b
        La2:
            defpackage.r1g.a = r2     // Catch: java.lang.Throwable -> L8f
            goto La7
        La5:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9b
            throw r2     // Catch: java.lang.Throwable -> L8f
        La7:
            java.lang.ClassLoader r1 = defpackage.r1g.a     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r0)
            return r1
        Lab:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8f
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1g.I():java.lang.ClassLoader");
    }

    public static void a(CaptureRequest.Builder builder, ia3 ia3Var) {
        mv4 mv4VarP = lv1.q(ia3Var).p();
        for (z80 z80Var : mv4VarP.f()) {
            CaptureRequest.Key key = (CaptureRequest.Key) z80Var.c;
            try {
                builder.set(key, mv4VarP.h(z80Var));
            } catch (IllegalArgumentException unused) {
                Objects.toString(key);
            }
        }
    }

    public static void b(CaptureRequest.Builder builder, int i2, kp0 kp0Var) {
        Map mapEmptyMap;
        if (i2 == 3 && kp0Var.a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            mapEmptyMap = Collections.unmodifiableMap(map);
        } else {
            if (i2 != 4) {
                kp0Var.getClass();
            } else if (kp0Var.b) {
                HashMap map2 = new HashMap();
                map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
                mapEmptyMap = Collections.unmodifiableMap(map2);
            }
            mapEmptyMap = Collections.emptyMap();
        }
        for (Map.Entry entry : mapEmptyMap.entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    public static boolean c(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence != null ? charSequence.equals(charSequence2) : charSequence2 == null;
    }

    public static CaptureRequest d(pw1 pw1Var, CameraDevice cameraDevice, Map map, boolean z, kp0 kp0Var) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        ws1 ws1Var;
        if (cameraDevice == null) {
            return null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(pw1Var.a);
        ArrayList arrayList = new ArrayList();
        Iterator it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((xc4) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int i2 = pw1Var.c;
        if (i2 == 5 && (ws1Var = pw1Var.h) != null && (ws1Var.o() instanceof TotalCaptureResult)) {
            builderCreateCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) ws1Var.o());
        } else if (i2 == 5) {
            builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z ? 1 : 2);
        } else {
            builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i2);
        }
        b(builderCreateCaptureRequest, i2, kp0Var);
        z80 z80Var = pw1.k;
        Range range = va0.f;
        ia3 ia3Var = pw1Var.b;
        Range range2 = (Range) ia3Var.d(z80Var, range);
        Objects.requireNonNull(range2);
        if (!range2.equals(range)) {
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
            Range range3 = (Range) ia3Var.d(z80Var, range);
            Objects.requireNonNull(range3);
            builderCreateCaptureRequest.set(key, range3);
        }
        if (pw1Var.b() == 1 || pw1Var.c() == 1) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (pw1Var.b() == 2) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        } else if (pw1Var.c() == 2) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
        z80 z80Var2 = pw1.i;
        if (ia3Var.l(z80Var2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) ia3Var.h(z80Var2));
        }
        z80 z80Var3 = pw1.j;
        if (ia3Var.l(z80Var3)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) ia3Var.h(z80Var3)).byteValue()));
        }
        a(builderCreateCaptureRequest, ia3Var);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builderCreateCaptureRequest.addTarget((Surface) it2.next());
        }
        builderCreateCaptureRequest.setTag(pw1Var.g);
        return builderCreateCaptureRequest.build();
    }

    public static void e(Context context, g2b g2bVar) {
        context.getResources();
        int i2 = mzb.a;
        j2b j2bVar = (j2b) g2bVar;
        yzc yzcVar = j2bVar.b;
        yzcVar.getClass();
        mzb.a = (int) yzcVar.o(PmsKey.f96reactionsmax, 8);
        mzb.b = new Size(160, 160);
        j2bVar.b.getClass();
        Set setEmptySet = Collections.emptySet();
        if (!setEmptySet.isEmpty()) {
            Iterator it = setEmptySet.iterator();
            while (it.hasNext() && !p0e.K("REACTION_BADGE", (CharSequence) it.next())) {
            }
        }
        int i3 = mzb.a;
        Set setEmptySet2 = Collections.emptySet();
        if (!setEmptySet2.isEmpty()) {
            Iterator it2 = setEmptySet2.iterator();
            while (it2.hasNext() && !p0e.K("REACTION_SELECT_PANEL", (CharSequence) it2.next())) {
            }
        }
        int i4 = mzb.a;
    }

    public static final Object g(aec aecVar, CancellationSignal cancellationSignal, Callable callable, Continuation continuation) {
        hu3 hu3VarL;
        if (aecVar.n() && aecVar.k()) {
            return callable.call();
        }
        ype ypeVar = (ype) continuation.getContext().get(ype.c);
        if (ypeVar == null || (hu3VarL = ypeVar.a) == null) {
            hu3VarL = h2g.l(aecVar);
        }
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        zv1Var.d(new av3(cancellationSignal, 0, xs7.E(ha6.a, hu3VarL, null, new bv3(callable, zv1Var, null), 2)));
        return zv1Var.m();
    }

    public static final Object h(aec aecVar, Callable callable, Continuation continuation) {
        hu3 hu3VarM;
        if (aecVar.n() && aecVar.k()) {
            return callable.call();
        }
        ype ypeVar = (ype) continuation.getContext().get(ype.c);
        if (ypeVar == null || (hu3VarM = ypeVar.a) == null) {
            hu3VarM = h2g.m(aecVar);
        }
        return xs7.U(hu3VarM, new zu3(callable, null), continuation);
    }

    public static krf i(ff3 ff3Var, int i2, ArrayList arrayList, krf krfVar) {
        int i3;
        int i4 = i2 == 0 ? ff3Var.n0 : ff3Var.o0;
        if (i4 != -1 && (krfVar == null || i4 != krfVar.b)) {
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                krf krfVar2 = (krf) arrayList.get(i5);
                if (krfVar2.b == i4) {
                    if (krfVar != null) {
                        krfVar.c(i2, krfVar2);
                        arrayList.remove(krfVar);
                    }
                    krfVar = krfVar2;
                } else {
                    i5++;
                }
            }
        } else if (i4 != -1) {
            return krfVar;
        }
        if (krfVar == null) {
            if (ff3Var instanceof qf6) {
                qf6 qf6Var = (qf6) ff3Var;
                int i6 = 0;
                while (true) {
                    if (i6 >= qf6Var.r0) {
                        i3 = -1;
                        break;
                    }
                    ff3 ff3Var2 = qf6Var.q0[i6];
                    if ((i2 == 0 && (i3 = ff3Var2.n0) != -1) || (i2 == 1 && (i3 = ff3Var2.o0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= arrayList.size()) {
                            break;
                        }
                        krf krfVar3 = (krf) arrayList.get(i7);
                        if (krfVar3.b == i3) {
                            krfVar = krfVar3;
                            break;
                        }
                        i7++;
                    }
                }
            }
            if (krfVar == null) {
                krfVar = new krf();
                krfVar.a = new ArrayList();
                krfVar.d = null;
                krfVar.e = -1;
                int i8 = krf.f;
                krf.f = i8 + 1;
                krfVar.b = i8;
                krfVar.c = i2;
            }
            arrayList.add(krfVar);
        }
        ArrayList arrayList2 = krfVar.a;
        if (!arrayList2.contains(ff3Var)) {
            arrayList2.add(ff3Var);
            if (ff3Var instanceof bd6) {
                bd6 bd6Var = (bd6) ff3Var;
                bd6Var.t0.c(bd6Var.u0 == 0 ? 1 : 0, krfVar, arrayList);
            }
            int i9 = krfVar.b;
            if (i2 == 0) {
                ff3Var.n0 = i9;
                ff3Var.I.c(i2, krfVar, arrayList);
                ff3Var.K.c(i2, krfVar, arrayList);
            } else {
                ff3Var.o0 = i9;
                ff3Var.J.c(i2, krfVar, arrayList);
                ff3Var.M.c(i2, krfVar, arrayList);
                ff3Var.L.c(i2, krfVar, arrayList);
            }
            ff3Var.P.c(i2, krfVar, arrayList);
        }
        return krfVar;
    }

    public static long j(int i2, long j2) {
        long j3 = i2;
        e07.j("sampleRate must be greater than 0.", j3 > 0);
        return (TimeUnit.SECONDS.toNanos(1L) * j2) / j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[PHI: r8
  0x002e: PHI (r8v3 android.database.Cursor) = (r8v2 android.database.Cursor), (r8v4 android.database.Cursor) binds: [B:21:0x003c, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String k(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r7 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L32 java.lang.IllegalArgumentException -> L34
            r6 = 0
            r2 = r9
            r4 = r10
            r5 = r11
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L32 java.lang.IllegalArgumentException -> L34
            if (r8 == 0) goto L2c
            boolean r9 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L27 java.lang.IllegalArgumentException -> L2a
            if (r9 == 0) goto L2c
            int r9 = r8.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L27 java.lang.IllegalArgumentException -> L2a
            java.lang.String r9 = r8.getString(r9)     // Catch: java.lang.Throwable -> L27 java.lang.IllegalArgumentException -> L2a
            r8.close()
            return r9
        L27:
            r9 = move-exception
            r7 = r8
            goto L40
        L2a:
            r9 = move-exception
            goto L36
        L2c:
            if (r8 == 0) goto L3f
        L2e:
            r8.close()
            goto L3f
        L32:
            r9 = move-exception
            goto L40
        L34:
            r9 = move-exception
            r8 = r7
        L36:
            java.util.Locale.getDefault()     // Catch: java.lang.Throwable -> L27
            r9.getMessage()     // Catch: java.lang.Throwable -> L27
            if (r8 == 0) goto L3f
            goto L2e
        L3f:
            return r7
        L40:
            if (r7 == 0) goto L45
            r7.close()
        L45:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1g.k(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.so7 l(defpackage.uae r4) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1g.l(uae):so7");
    }

    public static int n(int i2) {
        int i3 = 0;
        while (i2 > 0) {
            i3++;
            i2 >>>= 1;
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.em4 o(defpackage.ws8 r17) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1g.o(ws8):em4");
    }

    public static boolean p(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean q(CharSequence charSequence) {
        return !p(charSequence);
    }

    public static gyc r(i26 i26Var) {
        gyc gycVar = new gyc();
        gycVar.o = urd.p(i26Var, gycVar, gycVar);
        return gycVar;
    }

    public static String s(Collection collection) {
        if (collection == null) {
            return null;
        }
        Iterator it = collection.iterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public static StaticLayout t(CharSequence charSequence, int i2, int i3, TextPaint textPaint, int i4, Layout.Alignment alignment, boolean z, TextUtils.TruncateAt truncateAt, int i5, int i6, efe efeVar) {
        StaticLayout.Builder indents = StaticLayout.Builder.obtain(charSequence, i2, i3, textPaint, i4).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z).setEllipsize(truncateAt).setEllipsizedWidth(i5).setMaxLines(i6).setTextDirection(h2g.k(efeVar)).setBreakStrategy(0).setHyphenationFrequency(0).setIndents(null, null);
        indents.setJustificationMode(0);
        indents.setUseLineSpacingFromFallbacks(false);
        return indents.build();
    }

    public static ys8 u(at8 at8Var) {
        dr8 dr8Var;
        xs8 xs8Var = new xs8();
        ir1 ir1Var = at8Var.a;
        f3f f3fVarA = null;
        if (ir1Var == null) {
            dr8Var = null;
        } else {
            dr8Var = new dr8(ir1Var.a, (String) ir1Var.c, ir1Var.b);
        }
        xs8Var.a = dr8Var;
        xs8Var.c = at8Var.c;
        xs8Var.b = at8Var.b;
        xs8Var.d = at8Var.d;
        l10 l10Var = at8Var.e;
        if (l10Var != null) {
            l10 l10Var2 = new l10(1);
            l10Var2.a = l10Var.a;
            l10Var2.c = l10Var.c;
            l10Var2.b = l10Var.b;
            l10Var2.d = l10Var.d;
            f3fVarA = l10Var2.a();
        }
        xs8Var.e = f3fVarA;
        return new ys8(xs8Var);
    }

    public static String v(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (charSequence.length() == 0) {
            return "";
        }
        int length = charSequence.length() / 4;
        if (length == 0) {
            length = 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < length; i2++) {
            sb.append("*");
        }
        sb.append(charSequence.subSequence(length, charSequence.length()));
        return sb.toString();
    }

    public static Typeface w(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, xy6.j(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    public static final String x(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return jSONObject.optString(str);
        }
        return null;
    }

    public static y29 z(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = mze.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                if (str.length() != 0) {
                    "Failed to parse Vorbis comment: ".concat(str);
                }
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(nua.a(new yze(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e2) {
                    oyb.b("Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new xdf(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new y29(arrayList);
    }

    public abstract Intent f(Object obj);

    public gvf m(Context context, Object obj) {
        return null;
    }

    public abstract Object y(Intent intent, int i2);
}
