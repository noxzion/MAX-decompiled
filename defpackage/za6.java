package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.View;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.facebook.animated.gif.GifImage;
import com.google.android.gms.common.internal.a;
import com.jakewharton.processphoenix.ProcessPhoenix;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.Serializable;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import one.me.android.OneMeApplication;
import org.json.JSONException;
import org.msgpack.core.buffer.OutputStreamBufferOutput;
import org.webrtc.Loggable;
import org.webrtc.Logging;
import ru.ok.android.webrtc.protocol.exceptions.RtcCommandSerializeException;

/* loaded from: classes.dex */
public final class za6 implements gg, pu, mh0, tl8, vv1, uw9, cj7, tn1, gl8, of3, Loggable, tab, ghc, wy3 {
    public static int X;
    public static za6 b;
    public static final Object c = new Object();
    public static za6 o;
    public Object a;

    public /* synthetic */ za6(Object obj) {
        this.a = obj;
    }

    public static og0 K(long j, ahc ahcVar) {
        if (ahcVar == null) {
            throw new IllegalArgumentException("Illegal 'command' value: null");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            jr8 jr8Var = lr8.b;
            mr8 mr8Var = new mr8(new OutputStreamBufferOutput(byteArrayOutputStream, jr8Var.c), jr8Var);
            try {
                O(mr8Var, j, ahcVar);
                urd.l(mr8Var, null);
                return new og0(2, byteArrayOutputStream.toByteArray());
            } finally {
            }
        } catch (JSONException e) {
            throw new IllegalArgumentException("Unable to serialize command: " + ahcVar.getClass(), e);
        }
    }

    public static void O(mr8 mr8Var, long j, ahc ahcVar) {
        if (ahcVar instanceof dac) {
            dac dacVar = (dac) ahcVar;
            mr8Var.m(1);
            mr8Var.m(0);
            mr8Var.n(j);
            mr8Var.n(dacVar.b);
            mr8Var.n(dacVar.a);
            return;
        }
        if (!(ahcVar instanceof gve)) {
            if (ahcVar instanceof mac) {
                mr8Var.m(3);
                mr8Var.m(0);
                mr8Var.n(j);
                mr8Var.m0(((mac) ahcVar).a ? (byte) -61 : (byte) -62);
                return;
            }
            if (!(ahcVar instanceof bac)) {
                throw new IllegalArgumentException("No serializer for command: " + j + " " + ahcVar.getClass());
            }
            bac bacVar = (bac) ahcVar;
            mr8Var.m(4);
            mr8Var.m(0);
            mr8Var.n(j);
            mr8Var.n(bacVar.a);
            mr8Var.n(bacVar.b);
            return;
        }
        gve gveVar = (gve) ahcVar;
        mr8Var.m(0);
        mr8Var.m(0);
        mr8Var.n(j);
        mr8Var.m0(gveVar.b ? (byte) -61 : (byte) -62);
        List<mzc> list = gveVar.a;
        int size = list.size();
        if (size == 0) {
            mr8Var.m0((byte) -64);
        } else {
            mr8Var.g(size * 2);
            for (mzc mzcVar : list) {
                mr8Var.U(x87.S(mzcVar));
                lzc lzcVar = mzcVar.b;
                if (lzcVar.a) {
                    mr8Var.m(1);
                } else {
                    mr8Var.m(0);
                    mr8Var.m0((byte) -64);
                    mr8Var.m(lzcVar.b);
                    mr8Var.m(lzcVar.c);
                    mr8Var.m(hr1.t(lzcVar.d));
                }
            }
        }
        mr8Var.m0((byte) -64);
    }

    public static za6 Q(Context context) {
        a24.o(context);
        synchronized (za6.class) {
            if (b == null) {
                p3g p3gVar = g5g.a;
                synchronized (g5g.class) {
                    try {
                        if (g5g.c == null) {
                            g5g.c = context.getApplicationContext();
                        }
                    } finally {
                    }
                }
                za6 za6Var = new za6();
                za6Var.a = context.getApplicationContext();
                b = za6Var;
            }
        }
        return b;
    }

    public static za6 S() {
        synchronized (c) {
            try {
                za6 za6Var = o;
                if (za6Var == null) {
                    return new za6();
                }
                o = (za6) za6Var.a;
                za6Var.a = null;
                X--;
                return za6Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final j4g W(PackageInfo packageInfo, j4g... j4gVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        o4g o4gVar = new o4g(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < j4gVarArr.length; i++) {
            if (j4gVarArr[i].equals(o4gVar)) {
                return j4gVarArr[i];
            }
        }
        return null;
    }

    public static final boolean X(PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        if (!z) {
            packageInfo2 = packageInfo;
        } else if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z ? W(packageInfo2, b5g.a) : W(packageInfo2, b5g.a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wy3
    public boolean A() {
        return true;
    }

    @Override // defpackage.wy3
    public long C() {
        return 0L;
    }

    @Override // defpackage.wy3
    public long D(long j) {
        return 1L;
    }

    @Override // defpackage.wy3
    public long E(long j, long j2) {
        return 1L;
    }

    @Override // defpackage.gg
    public int I() {
        return ((GifImage) ((ue) this.a).e).i();
    }

    @Override // defpackage.pu
    public jue J(long j, List list) {
        ((a73) ((z63) this.a)).makeCompleting$kotlinx_coroutines_core(list);
        return jue.a;
    }

    public xw2 L(int i, byte[] bArr) {
        if (i == 0) {
            throw new IllegalArgumentException("Illegal 'format' value: null");
        }
        if (i != 2) {
            throw new UnsupportedOperationException("Only binary format is supported");
        }
        try {
            ws8 ws8VarA = lr8.a(bArr);
            try {
                int iV0 = ws8VarA.v0();
                int iV02 = ws8VarA.v0();
                int iV03 = ws8VarA.v0();
                if (iV02 != 0) {
                    throw new UnsupportedOperationException("Unsupported version: " + iV02 + " for command " + iV0);
                }
                if (iV03 == 0) {
                    xw2 xw2Var = iV0 != 0 ? iV0 != 1 ? null : new xw2(ws8VarA.w0(), new eac(Integer.valueOf(ws8VarA.v0())), 8) : N(ws8VarA);
                    urd.l(ws8VarA, null);
                    return xw2Var;
                }
                throw new IllegalArgumentException("Error code " + iV03 + " for command " + iV0);
            } finally {
            }
        } catch (Throwable th) {
            throw new IllegalArgumentException("Unable to decode command body: ".concat(tf6.a(bArr)), th);
        }
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.a;
        if (!Objects.equals(coordinatorLayout.E0, nsfVar)) {
            coordinatorLayout.E0 = nsfVar;
            boolean z = nsfVar.d() > 0;
            coordinatorLayout.F0 = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            lsf lsfVar = nsfVar.a;
            if (!lsfVar.m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    WeakHashMap weakHashMap = eaf.a;
                    if (childAt.getFitsSystemWindows() && ((nt3) childAt.getLayoutParams()).a != null && lsfVar.m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return nsfVar;
    }

    public xw2 N(ws8 ws8Var) {
        xm1 xm1VarW0;
        long jW0 = ws8Var.w0();
        HashMap map = new HashMap();
        int iX0 = ws8Var.x0();
        for (int i = 0; i < iX0; i++) {
            if (ws8Var.n().a() == 5) {
                String strZ0 = ws8Var.z0();
                xm1VarW0 = x87.w0(strZ0);
                if (xm1VarW0 == null) {
                    throw new IllegalArgumentException("Not found video track participant key for ".concat(strZ0));
                }
            } else {
                int iV0 = ws8Var.v0();
                xm1VarW0 = (xm1) ((ConcurrentHashMap) ((gvf) this.a).b).get(Integer.valueOf(iV0));
                if (xm1VarW0 == null) {
                    throw new IllegalArgumentException(wn6.h(iV0, "Not found video track participant key for "));
                }
            }
            map.put(xm1VarW0, ws8Var.v0() == -1 ? hve.b : hve.a);
        }
        return new xw2(jW0, new ive(map), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.text.StaticLayout P(java.lang.CharSequence r19, android.text.TextPaint r20, int r21, android.text.Layout.Alignment r22, boolean r23, android.text.TextUtils.TruncateAt r24, int r25) {
        /*
            r18 = this;
            r1 = r19
            r0 = r18
            java.lang.Object r0 = r0.a
            r2 = r0
            g15 r2 = (defpackage.g15) r2
            java.lang.String r3 = "za6"
            r4 = 0
            r15 = r1
            r16 = r4
        Lf:
            int r0 = r15.length()     // Catch: java.lang.IllegalArgumentException -> L1f java.lang.IndexOutOfBoundsException -> L46
            if (r16 == 0) goto L18
            r6 = r0
            r7 = r4
            goto L1a
        L18:
            r7 = r0
            r6 = r4
        L1a:
            if (r16 == 0) goto L27
            efe r0 = defpackage.gfe.e     // Catch: java.lang.IllegalArgumentException -> L1f java.lang.IndexOutOfBoundsException -> L23
            goto L29
        L1f:
            r0 = move-exception
            r17 = r15
            goto L4a
        L23:
            r0 = move-exception
            r5 = r15
            goto L9a
        L27:
            efe r0 = defpackage.gfe.c     // Catch: java.lang.IllegalArgumentException -> L1f java.lang.IndexOutOfBoundsException -> L46
        L29:
            r5 = r15
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            r12 = r24
            r13 = r21
            r14 = r25
            r17 = r15
            r15 = r0
            android.text.StaticLayout r0 = defpackage.r1g.t(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.IllegalArgumentException -> L40 java.lang.IndexOutOfBoundsException -> L42
            return r0
        L40:
            r0 = move-exception
            goto L4a
        L42:
            r0 = move-exception
        L43:
            r5 = r17
            goto L9a
        L46:
            r0 = move-exception
            r17 = r15
            goto L43
        L4a:
            java.lang.String r5 = "seems we work with RTL text"
            defpackage.udd.s(r3, r5, r0)
            java.lang.String r5 = r0.getMessage()
            if (r5 != 0) goto L57
            java.lang.String r5 = ""
        L57:
            if (r16 != 0) goto L86
            java.lang.String r6 = "fromIndex"
            boolean r6 = defpackage.h0e.R(r5, r6, r4)
            if (r6 == 0) goto L86
            java.lang.String r6 = "toIndex"
            boolean r5 = defpackage.h0e.R(r5, r6, r4)
            if (r5 == 0) goto L86
            if (r2 == 0) goto L81
            ru.ok.tamtam.messages.rendering.StaticLayoutFactory$StaticLayoutCreateException r5 = new ru.ok.tamtam.messages.rendering.StaticLayoutFactory$StaticLayoutCreateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "check range exception: "
            r6.<init>(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6, r0)
            defpackage.g15.b(r2, r5)
        L81:
            r16 = 1
            r15 = r17
            goto Lf
        L86:
            ru.ok.tamtam.messages.rendering.StaticLayoutFactory$StaticLayoutCreateException r2 = new ru.ok.tamtam.messages.rendering.StaticLayoutFactory$StaticLayoutCreateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "unknown: "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1, r0)
            throw r2
        L9a:
            boolean r6 = r5 instanceof java.lang.String
            if (r6 != 0) goto Lbf
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Hit bug #35412, retrying with Spannables removed: "
            r6.<init>(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            defpackage.udd.s(r3, r6, r0)
            if (r2 == 0) goto Lb9
            ru.ok.tamtam.messages.rendering.StaticLayoutFactory$StaticLayoutCreateException r7 = new ru.ok.tamtam.messages.rendering.StaticLayoutFactory$StaticLayoutCreateException
            r7.<init>(r6, r0)
            defpackage.g15.b(r2, r7)
        Lb9:
            java.lang.String r15 = r5.toString()
            goto Lf
        Lbf:
            ru.ok.tamtam.messages.rendering.StaticLayoutFactory$StaticLayoutCreateException r2 = new ru.ok.tamtam.messages.rendering.StaticLayoutFactory$StaticLayoutCreateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "strange: "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1, r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za6.P(java.lang.CharSequence, android.text.TextPaint, int, android.text.Layout$Alignment, boolean, android.text.TextUtils$TruncateAt, int):android.text.StaticLayout");
    }

    public int R() {
        return ((GifImage) ((ue) this.a).e).h();
    }

    public a39 T(r74 r74Var, to6 to6Var) throws EOFException, InterruptedIOException {
        ija ijaVar = (ija) this.a;
        a39 a39VarZ = null;
        int i = 0;
        while (true) {
            try {
                r74Var.r(ijaVar.a, 0, 10, false);
                ijaVar.G(0);
                if (ijaVar.x() != 4801587) {
                    break;
                }
                ijaVar.H(3);
                int iT = ijaVar.t();
                int i2 = iT + 10;
                if (a39VarZ == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(ijaVar.a, 0, bArr, 0, 10);
                    r74Var.r(bArr, 10, iT, false);
                    a39VarZ = new wo6(to6Var).Z(i2, bArr);
                } else {
                    r74Var.b(iT, false);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        r74Var.Y = 0;
        r74Var.b(i, false);
        return a39VarZ;
    }

    public void U() {
        synchronized (c) {
            try {
                int i = X;
                if (i < 5) {
                    X = i + 1;
                    za6 za6Var = o;
                    if (za6Var != null) {
                        this.a = za6Var;
                    }
                    o = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int V() {
        return ((GifImage) ((ue) this.a).e).k();
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Throwable th = (Throwable) obj;
        if ((th instanceof OnErrorNotImplementedException) || (th instanceof UndeliverableException)) {
            udd.s("RxJavaErrorHandler", "rxjava undeliverable error", th);
            ((rf4) y0f.a.getAccessor().c(rf4.class)).e();
        } else {
            if (th instanceof SQLiteDatabaseCorruptException) {
                ProcessPhoenix.b((OneMeApplication) this.a);
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(threadCurrentThread, th);
            }
        }
    }

    @Override // defpackage.wy3
    public long b(long j) {
        return 0L;
    }

    @Override // defpackage.gg
    public int c() {
        return ((GifImage) ((ue) this.a).e).e();
    }

    @Override // defpackage.tab
    public void d(int i, Serializable serializable) {
        if (i == 6 || i == 7 || i == 8) {
        }
        ((ProfileInstallReceiver) this.a).setResultCode(i);
    }

    @Override // defpackage.tl8
    public void e(pl8 pl8Var, ul8 ul8Var) {
        ((dx1) this.a).Z.removeCallbacksAndMessages(pl8Var);
    }

    @Override // defpackage.ghc
    public xw2 f(int i, byte[] bArr) throws RtcCommandSerializeException {
        try {
            return L(i, bArr);
        } catch (Throwable th) {
            throw new RtcCommandSerializeException(null, false, th);
        }
    }

    @Override // defpackage.cj7
    public void g(fj7 fj7Var, long j, long j2, boolean z) {
        ((ty3) this.a).r((mja) fj7Var, j, j2);
    }

    @Override // defpackage.gg
    public int i() {
        return ((ue) this.a).a;
    }

    @Override // defpackage.wy3
    public long j(long j, long j2) {
        return j2;
    }

    @Override // defpackage.gl8
    public void k(Object obj) {
        ((kk9) this.a).getClass();
    }

    @Override // defpackage.wy3
    public long l(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.gl8
    public void m(Object obj) {
        ((kk9) this.a).getClass();
    }

    @Override // defpackage.wy3
    public long n(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // defpackage.gg
    public int o(int i) {
        return ((int[]) ((ue) this.a).g)[i];
    }

    @Override // org.webrtc.Loggable
    public void onLogMessage(String str, Logging.Severity severity, String str2) {
        xwb xwbVar;
        WeakReference weakReference = (WeakReference) this.a;
        if (weakReference == null || str == null || str2 == null || (xwbVar = (xwb) weakReference.get()) == null) {
            return;
        }
        xwbVar.log(str2, str);
    }

    @Override // defpackage.wy3
    /* renamed from: p */
    public nxb mo131p(long j) {
        return (nxb) this.a;
    }

    @Override // defpackage.cj7
    public void q(fj7 fj7Var, long j, long j2) {
        mja mjaVar = (mja) fj7Var;
        ty3 ty3Var = (ty3) this.a;
        ty3Var.getClass();
        long j3 = mjaVar.a;
        xz3 xz3Var = mjaVar.b;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, xz3Var, esdVar.c, esdVar.o, j, j2, esdVar.b);
        ty3Var.n.getClass();
        ty3Var.q.f(xi7Var, mjaVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        ty3Var.L = ((Long) mjaVar.Y).longValue() - j;
        ty3Var.s(true);
    }

    @Override // defpackage.vv1
    public void r(Typeface typeface) {
        j23 j23Var = (j23) this.a;
        if (j23Var.o(typeface)) {
            j23Var.i(false);
        }
    }

    @Override // defpackage.ghc
    public og0 t(long j, ahc ahcVar) throws RtcCommandSerializeException {
        try {
            return K(j, ahcVar);
        } catch (Throwable th) {
            throw new RtcCommandSerializeException(Long.valueOf(j), false, th);
        }
    }

    @Override // defpackage.gl8
    public void u(Object obj) {
        ((kk9) this.a).getClass();
    }

    @Override // defpackage.wy3
    public long v(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.mh0
    public void w(nd3 nd3Var) {
        boolean z = nd3Var.b == 0;
        a aVar = (a) this.a;
        if (z) {
            aVar.k(null, aVar.L0);
            return;
        }
        k2e k2eVar = aVar.D0;
        if (k2eVar != null) {
            ((pa6) k2eVar.a).k(nd3Var);
        }
    }

    @Override // defpackage.tl8
    public void x(pl8 pl8Var, ul8 ul8Var) {
        dx1 dx1Var = (dx1) this.a;
        dx1Var.Z.removeCallbacksAndMessages(null);
        ArrayList arrayList = dx1Var.x0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (pl8Var == ((cx1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        dx1Var.Z.postAtTime(new kuf(this, i2 < arrayList.size() ? (cx1) arrayList.get(i2) : null, ul8Var, pl8Var, 1), pl8Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.cj7
    public sz0 y(fj7 fj7Var, long j, long j2, IOException iOException, int i) {
        mja mjaVar = (mja) fj7Var;
        ty3 ty3Var = (ty3) this.a;
        ty3Var.getClass();
        long j3 = mjaVar.a;
        esd esdVar = mjaVar.o;
        ty3Var.q.i(new xi7(j3, mjaVar.b, esdVar.c, esdVar.o, j, j2, esdVar.b), mjaVar.c, iOException, true);
        ty3Var.n.getClass();
        oyb.b("Failed to resolve time offset.", iOException);
        ty3Var.s(true);
        return jj7.X;
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        j36 j36Var = (j36) this.a;
        e07.p("The result can only set once!", j36Var.b == null);
        j36Var.b = sn1Var;
        return "FutureChain[" + j36Var + "]";
    }

    public za6(int i) {
        switch (i) {
            case 19:
                this.a = (ExtraCroppingQuirk) zf4.a.j(ExtraCroppingQuirk.class);
                break;
            default:
                this.a = new ija(10);
                break;
        }
    }
}
