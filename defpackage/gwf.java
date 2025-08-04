package defpackage;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.media.AudioRecord;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.CoroutineExceptionHandlerImpl_commonKt;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import org.apache.http.HttpStatus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SdpObserver;
import org.webrtc.SessionDescription;
import ru.ok.android.api.json.JsonStateException;
import ru.ok.android.api.json.JsonTypeMismatchException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public abstract class gwf implements i13, SdpObserver {
    public static final x3a a = new x3a(28, "CRASH_REPORT");
    public static final l77[] b = new l77[0];

    public static final String A(List list, final boolean z, final boolean z2) {
        return !z ? String.valueOf(list.size()) : o23.c0(list, ",", "[", "]", new u16() { // from class: zn7
            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                return gwf.R(obj, z, z2);
            }
        }, 24);
    }

    public static final String B(Map map, boolean z, boolean z2) {
        if (!z) {
            return String.valueOf(map.size());
        }
        StringBuilder sb = new StringBuilder("{");
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            sb.append(String.valueOf(key));
            sb.append('=');
            sb.append(R(value, z, z2));
            sb.append(',');
        }
        sb.append('}');
        return sb.toString();
    }

    public static sr8 C(ws8 ws8Var) {
        String strM;
        String strM2;
        int iK = jjd.K(ws8Var);
        rr8 rr8Var = null;
        int iIntValue = 0;
        for (int i = 0; i < iK; i++) {
            try {
                strM = jjd.M(ws8Var);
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
                strM = null;
            }
            if (hhd.f(strM, "reaction")) {
                wr8 wr8Var = wr8.c;
                try {
                    strM2 = jjd.M(ws8Var);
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
                }
                if (strM2 == null) {
                    strM2 = "";
                }
                rr8Var = new rr8(wr8Var, strM2);
            } else if (hhd.f(strM, NewHtcHomeBadger.COUNT)) {
                Integer numValueOf = 0;
                try {
                    numValueOf = Integer.valueOf(jjd.I(ws8Var));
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
                iIntValue = numValueOf.intValue();
            } else {
                try {
                    ws8Var.z();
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
            }
        }
        if (rr8Var != null) {
            return new sr8(rr8Var, iIntValue);
        }
        throw new IllegalArgumentException("reaction is null");
    }

    public static JSONObject D(m67 m67Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            m67Var.s();
            while (m67Var.peek() != 125) {
                jSONObject.put(m67Var.T(), E(m67Var, JSONObject.NULL));
            }
            m67Var.q();
            return jSONObject;
        } catch (JSONException e) {
            throw new AssertionError(e);
        }
    }

    public static Object E(m67 m67Var, Object obj) throws NumberFormatException {
        try {
            int iPeek = m67Var.peek();
            if (iPeek == 34) {
                return m67Var.H();
            }
            if (iPeek == 49) {
                String strV = m67Var.V();
                if (strV.indexOf(46) >= 0 || strV.indexOf(HttpStatus.SC_SWITCHING_PROTOCOLS) >= 0 || strV.indexOf(69) >= 0) {
                    return Double.valueOf(Double.parseDouble(strV));
                }
                long j = Long.parseLong(strV);
                return (j < -2147483648L || j > 2147483647L) ? Long.valueOf(j) : Integer.valueOf((int) j);
            }
            if (iPeek == 91) {
                JSONArray jSONArray = new JSONArray();
                m67Var.u();
                while (m67Var.peek() != 93) {
                    jSONArray.put(E(m67Var, null));
                }
                m67Var.t();
                return jSONArray;
            }
            if (iPeek == 98) {
                return Boolean.valueOf(m67Var.a0());
            }
            if (iPeek == 110) {
                m67Var.z();
                return obj;
            }
            if (iPeek == 123) {
                return D(m67Var);
            }
            throw JsonStateException.d(iPeek);
        } catch (JsonTypeMismatchException e) {
            throw new AssertionError(e);
        }
    }

    public static PorterDuff.Mode F(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return PorterDuff.Mode.MULTIPLY;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static zse I(zse zseVar, String[] strArr, Map map) {
        int i = 0;
        if (zseVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (zse) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                zse zseVar2 = new zse();
                int length = strArr.length;
                while (i < length) {
                    zseVar2.a((zse) map.get(strArr[i]));
                    i++;
                }
                return zseVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                zseVar.a((zse) map.get(strArr[0]));
                return zseVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    zseVar.a((zse) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return zseVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.bl1 J(defpackage.ws8 r18) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwf.J(ws8):bl1");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0033, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List K(java.util.List r3, int r4, int r5) {
        /*
        L0:
            hw4 r0 = defpackage.hw4.a
            if (r4 < 0) goto L33
            int r1 = defpackage.p23.A(r3)
            if (r4 <= r1) goto Lb
            goto L33
        Lb:
            if (r5 != 0) goto L18
            java.lang.Object r3 = defpackage.o23.Y(r4, r3)
            if (r3 == 0) goto L17
            java.util.List r0 = java.util.Collections.singletonList(r3)
        L17:
            return r0
        L18:
            if (r5 <= 0) goto L2b
            int r5 = r5 + r4
            int r1 = r3.size()
            if (r5 <= r1) goto L25
            int r5 = r3.size()
        L25:
            java.util.List r3 = r3.subList(r4, r5)     // Catch: java.lang.Throwable -> L2a
            return r3
        L2a:
            return r0
        L2b:
            int r5 = r5 + r4
            if (r5 >= 0) goto L2f
            r5 = 0
        L2f:
            r2 = r5
            r5 = r4
            r4 = r2
            goto L0
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwf.K(java.util.List, int, int):java.util.List");
    }

    public static int L(int i, int i2, int i3, int i4, int i5, Range range) {
        Rational rational = new Rational(i2, i3);
        int iDoubleValue = (int) (new Rational(i4, i5).doubleValue() * rational.doubleValue() * i);
        if (hwf.l(3, "AudioConfigUtil")) {
            String.format("Base Bitrate(%dbps) * Channel Count Ratio(%d / %d) * Sample Rate Ratio(%d / %d) = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(iDoubleValue));
        }
        if (!n80.f.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            iDoubleValue = num.intValue();
            if (hwf.l(3, "AudioConfigUtil")) {
                String.format("\nClamped to range %s -> %dbps", range, num);
            }
        }
        return iDoubleValue;
    }

    public static int M(Range range, int i, int i2, int i3) {
        ArrayList arrayList = null;
        int i4 = i3;
        int i5 = 0;
        while (true) {
            if (range.contains((Range) Integer.valueOf(i4))) {
                int i6 = g60.n;
                if (i4 > 0 && i > 0) {
                    if (AudioRecord.getMinBufferSize(i4, i == 1 ? 16 : 12, i2) > 0) {
                        return i4;
                    }
                }
            } else {
                range.toString();
            }
            if (arrayList == null) {
                arrayList = new ArrayList(m80.e);
                Collections.sort(arrayList, new b30(i3, 0));
            }
            if (i5 >= arrayList.size()) {
                return 44100;
            }
            int i7 = i5 + 1;
            int iIntValue = ((Integer) arrayList.get(i5)).intValue();
            i5 = i7;
            i4 = iIntValue;
        }
    }

    public static void N(List list, u1b u1bVar, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (u1bVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static b0d O(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size() / 2);
        ArrayList arrayList4 = new ArrayList(list.size() / 2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eod eodVar = (eod) it.next();
            int i = eodVar.a;
            int i2 = eodVar.b;
            if (i == 1) {
                if (i2 == 1) {
                    arrayList.add((ynd) eodVar);
                } else {
                    if (i2 != 2) {
                        throw new AssertionError("unreachable: " + eodVar);
                    }
                    arrayList2.add((znd) eodVar);
                }
            } else {
                if (i != 2) {
                    throw new AssertionError("unreachable: " + eodVar);
                }
                if (i2 == 1) {
                    arrayList3.add((cod) eodVar);
                } else {
                    if (i2 != 2) {
                        throw new AssertionError("unreachable: " + eodVar);
                    }
                    arrayList4.add((dod) eodVar);
                }
            }
        }
        return new b0d(arrayList, arrayList3, arrayList2, arrayList4, 14);
    }

    public static ArrayList P(List list, iw1 iw1Var) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eod eodVar = (eod) it.next();
            if (iw1Var.j.equals(eodVar.d)) {
                arrayList.add(eodVar);
            }
        }
        return arrayList;
    }

    public static dz6 Q(dz6 dz6Var, int i) {
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (z) {
            if (dz6Var.c <= 0) {
                i = -i;
            }
            return new dz6(dz6Var.a, dz6Var.b, i);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static final String R(Object obj, boolean z, boolean z2) {
        return obj == null ? "null" : obj instanceof bo7 ? ((bo7) obj).getClass().getName().concat(".NULL") : obj instanceof co7 ? ((co7) obj).a(z, z2) : obj.toString();
    }

    public static fz6 S(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new fz6(i, i2 - 1, 1);
        }
        fz6 fz6Var = fz6.o;
        return fz6.o;
    }

    public static final void T(bve bveVar) {
        bveVar.e(ezd.class, new z93(15));
        bveVar.e(wt6.class, new z93(16));
        bveVar.e(vp.class, new z93(17));
        bveVar.e(nh4.class, new ef4(15));
        bveVar.e(ua6.class, new cl(23));
        bveVar.e(wa6.class, new cl(24));
        bveVar.e(wkd.class, new cl(25));
    }

    public static void U(File file, gf5 gf5Var) {
        gf5Var.l(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    U(file2, gf5Var);
                } else {
                    gf5Var.h(file2);
                }
            }
        }
        gf5Var.n(file);
    }

    public static Object V(Task task) throws ExecutionException {
        if (task.h()) {
            return task.f();
        }
        if (((n6g) task).d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.e());
    }

    public static Object a(Task task) throws InterruptedException {
        a24.n("Must not be called on the main application thread");
        a24.m();
        a24.p(task, "Task must not be null");
        if (task.g()) {
            return V(task);
        }
        fte fteVar = new fte();
        Executor executor = cee.b;
        task.d(executor, fteVar);
        task.c(executor, fteVar);
        task.a(executor, fteVar);
        ((CountDownLatch) fteVar.a).await();
        return V(task);
    }

    public static Object b(Task task, long j, TimeUnit timeUnit) throws TimeoutException {
        a24.n("Must not be called on the main application thread");
        a24.m();
        a24.p(task, "Task must not be null");
        a24.p(timeUnit, "TimeUnit must not be null");
        if (task.g()) {
            return V(task);
        }
        fte fteVar = new fte();
        Executor executor = cee.b;
        task.d(executor, fteVar);
        task.c(executor, fteVar);
        task.a(executor, fteVar);
        if (((CountDownLatch) fteVar.a).await(j, timeUnit)) {
            return V(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static n6g c(Callable callable, Executor executor) {
        a24.p(executor, "Executor must not be null");
        n6g n6gVar = new n6g();
        executor.execute(new c4g(n6gVar, 3, callable));
        return n6gVar;
    }

    public static float g(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static long h(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static float i(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int j(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long k(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException(m4b.i(hr1.k(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum "), j2, '.'));
    }

    public static boolean l(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                l(file2);
            }
        }
        return file.delete();
    }

    public static float m(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static n6g n(Exception exc) {
        n6g n6gVar = new n6g();
        n6gVar.m(exc);
        return n6gVar;
    }

    public static n6g o(Object obj) {
        n6g n6gVar = new n6g();
        n6gVar.n(obj);
        return n6gVar;
    }

    public static ViewGroup p(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static vbe r(View view) {
        ViewGroup viewGroupP = p(view);
        if (viewGroupP == null) {
            return null;
        }
        vbe vbeVar = new vbe();
        vbeVar.a = viewGroupP.getOverlay();
        return vbeVar;
    }

    public static Object s(Iterable iterable, Object obj) {
        Iterator it = iterable.iterator();
        return it.hasNext() ? it.next() : obj;
    }

    public static Object t(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object u(ArrayList arrayList) {
        Object next = null;
        if (arrayList instanceof Collection) {
            if (arrayList.isEmpty()) {
                return null;
            }
            if (arrayList instanceof List) {
                return rf0.e(arrayList, 1);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            do {
                next = it.next();
            } while (it.hasNext());
        }
        return next;
    }

    public static Object v(e8c e8cVar) {
        po5 po5VarListIterator = e8cVar.listIterator(0);
        Object next = po5VarListIterator.next();
        if (!po5VarListIterator.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && po5VarListIterator.hasNext(); i++) {
            sb.append(", ");
            sb.append(po5VarListIterator.next());
        }
        if (po5VarListIterator.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static final Size w(Context context) {
        Size size = new Size(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels);
        return size.getHeight() > size.getWidth() ? size : new Size(size.getHeight(), size.getWidth());
    }

    public static final void x(hu3 hu3Var, Throwable th) {
        try {
            ku3 ku3Var = (ku3) hu3Var.get(zl3.b);
            if (ku3Var != null) {
                ku3Var.g(hu3Var, th);
            } else {
                CoroutineExceptionHandlerImpl_commonKt.handleUncaughtCoroutineException(hu3Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                jjd.d(runtimeException, th);
                th = runtimeException;
            }
            CoroutineExceptionHandlerImpl_commonKt.handleUncaughtCoroutineException(hu3Var, th);
        }
    }

    public static ArrayList y(List list) {
        ArrayList arrayList = new ArrayList(list.size() / 2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eod eodVar = (eod) it.next();
            if (eodVar.b == 1 && eodVar.a == 2) {
                arrayList.add((cod) eodVar);
            }
        }
        return arrayList;
    }

    public static boolean z(View view) {
        WeakHashMap weakHashMap = eaf.a;
        return view.getLayoutDirection() == 1;
    }

    public abstract void G(m3 m3Var, m3 m3Var2);

    public abstract void H(m3 m3Var, Thread thread);

    public abstract boolean d(n3 n3Var, j3 j3Var, j3 j3Var2);

    public abstract boolean e(n3 n3Var, Object obj, Object obj2);

    public abstract boolean f(n3 n3Var, m3 m3Var, m3 m3Var2);

    @Override // org.webrtc.SdpObserver
    public void onCreateFailure(String str) {
        throw new RuntimeException(str);
    }

    @Override // org.webrtc.SdpObserver
    public void onCreateSuccess(SessionDescription sessionDescription) {
    }

    @Override // org.webrtc.SdpObserver
    public void onSetFailure(String str) {
        throw new RuntimeException(str);
    }

    @Override // org.webrtc.SdpObserver
    public void onSetSuccess() {
    }
}
