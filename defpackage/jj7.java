package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Surface;
import androidx.startup.StartupException;
import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Provider;
import one.me.chats.list.ChatsListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class jj7 implements kj7, nl, rl, nw9, tn1, Provider, rnc, j28 {
    public static volatile jj7 Z;
    public final Object a;
    public Object b;
    public Object c;
    public static final sz0 o = new sz0(-9223372036854775807L, 0, 4, false);
    public static final sz0 X = new sz0(-9223372036854775807L, 2, 4, false);
    public static final sz0 Y = new sz0(-9223372036854775807L, 3, 4, false);
    public static final Object w0 = new Object();

    public /* synthetic */ jj7(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public static jj7 A(Context context) {
        if (Z == null) {
            synchronized (w0) {
                try {
                    if (Z == null) {
                        Z = new jj7(context);
                    }
                } finally {
                }
            }
        }
        return Z;
    }

    public static sz0 q(long j, boolean z) {
        return new sz0(j, z ? 1 : 0, 4, false);
    }

    public boolean B() {
        return ((IOException) this.c) != null;
    }

    public boolean C() {
        return ((ej7) this.b) != null;
    }

    public boolean D(int i) {
        ChatsListWidget chatsListWidget = (ChatsListWidget) this.a;
        return i == chatsListWidget.D0.j() + chatsListWidget.E0.j() && chatsListWidget.F0.j() > 0;
    }

    public synchronized void E(lr0 lr0Var) {
        try {
            lr0 lr0Var2 = lr0Var.a;
            lr0 lr0Var3 = lr0Var.d;
            if (lr0Var2 != null) {
                lr0Var2.d = lr0Var3;
            }
            if (lr0Var3 != null) {
                lr0Var3.a = lr0Var2;
            }
            lr0Var.a = null;
            lr0Var.d = null;
            if (lr0Var == ((lr0) this.b)) {
                this.b = lr0Var3;
            }
            if (lr0Var == ((lr0) this.c)) {
                this.c = lr0Var2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void F(hj7 hj7Var) {
        ej7 ej7Var = (ej7) this.b;
        if (ej7Var != null) {
            ej7Var.a(true);
        }
        ExecutorService executorService = (ExecutorService) this.a;
        if (hj7Var != null) {
            executorService.execute(new vp6(7, hj7Var));
        }
        executorService.shutdown();
    }

    public long G(fj7 fj7Var, cj7 cj7Var, int i) {
        Looper looperMyLooper = Looper.myLooper();
        swb.i(looperMyLooper);
        this.c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ej7 ej7Var = new ej7(this, looperMyLooper, fj7Var, cj7Var, i, jElapsedRealtime, 0);
        swb.h(((ej7) this.b) == null);
        this.b = ej7Var;
        ej7Var.o = null;
        ((ExecutorService) this.a).execute(ej7Var);
        return jElapsedRealtime;
    }

    public void H(TextPaint textPaint) {
        nge ngeVar = nte.q;
        EndlessRecyclerView2 endlessRecyclerView2 = (EndlessRecyclerView2) this.c;
        ngeVar.a(textPaint, endlessRecyclerView2.getResources().getDisplayMetrics(), yq4.b);
        textPaint.setColor(km4.y0.r(endlessRecyclerView2).getText().h);
    }

    public p10 I() {
        p10 p10Var = new p10();
        p10Var.a = new ArrayList((List) this.a);
        p10Var.b = (vw6) this.b;
        return p10Var;
    }

    public void a(ahc ahcVar) {
        ((Handler) this.c).post(new zwf(this, ahcVar, 1));
    }

    @Override // defpackage.j28
    public void b(long j, int i, int i2, int i3) throws MediaCodec.CryptoException {
        ((MediaCodec) this.a).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.kj7
    public void c() {
        IOException iOException;
        IOException iOException2 = (IOException) this.c;
        if (iOException2 != null) {
            throw iOException2;
        }
        ej7 ej7Var = (ej7) this.b;
        if (ej7Var != null && (iOException = ej7Var.o) != null && ej7Var.X > ej7Var.b) {
            throw iOException;
        }
    }

    @Override // defpackage.j28
    public void d(int i, long j) {
        ((MediaCodec) this.a).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.nw9
    public void e() {
        ((t55) this.a).e();
        ((te4) this.b).e = true;
    }

    @Override // defpackage.j28
    public int f() {
        return ((MediaCodec) this.a).dequeueInputBuffer(0L);
    }

    @Override // defpackage.j28, defpackage.j24
    public void flush() {
        ((MediaCodec) this.a).flush();
    }

    @Override // defpackage.j28
    public int g(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            MediaCodec mediaCodec = (MediaCodec) this.a;
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && oze.a < 21) {
                this.c = mediaCodec.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new fnc(((Integer) ((Provider) this.c).get()).intValue(), (Context) ((Provider) this.a).get(), (String) ((Provider) this.b).get());
    }

    @Override // defpackage.j28
    public ByteBuffer getInputBuffer(int i) {
        return oze.a >= 21 ? ((MediaCodec) this.a).getInputBuffer(i) : ((ByteBuffer[]) this.b)[i];
    }

    @Override // defpackage.j28
    public ByteBuffer getOutputBuffer(int i) {
        return oze.a >= 21 ? ((MediaCodec) this.a).getOutputBuffer(i) : ((ByteBuffer[]) this.c)[i];
    }

    @Override // defpackage.j28
    public MediaFormat getOutputFormat() {
        return ((MediaCodec) this.a).getOutputFormat();
    }

    @Override // defpackage.nl
    public ml getSessionInfo() {
        try {
            lqc lqcVar = (lqc) y();
            lqcVar.getClass();
            List arrayList = new ArrayList();
            String string = lqcVar.g.getString("user.callSession", null);
            if (string != null) {
                arrayList = Arrays.asList(TextUtils.split(string, ","));
            }
            if (arrayList != null && !arrayList.isEmpty() && arrayList.size() >= 3) {
                return new ml((String) arrayList.get(0), (String) arrayList.get(1), (String) arrayList.get(2));
            }
            return null;
        } catch (Throwable th) {
            udd.o("OKConfigStoreTag", "Call session info cache error: ", th);
            return null;
        }
    }

    @Override // defpackage.j28
    public void h(int i) {
        ((MediaCodec) this.a).setVideoScalingMode(i);
    }

    @Override // defpackage.j28
    public void i(int i, nw3 nw3Var, long j, int i2) throws MediaCodec.CryptoException {
        ((MediaCodec) this.a).queueSecureInputBuffer(i, 0, (MediaCodec.CryptoInfo) nw3Var.i, j, i2);
    }

    @Override // defpackage.j28
    public void j(Surface surface) {
        ((MediaCodec) this.a).setOutputSurface(surface);
    }

    @Override // defpackage.rnc
    public void l() {
        mnc mncVar = (mnc) ((s16) this.a).invoke();
        if (mncVar == null) {
            return;
        }
        ((xg9) ((t97) this.c).getValue()).f(mncVar, (eja) ((s16) this.b).invoke());
    }

    @Override // defpackage.nw9
    public void m(hl hlVar) {
        ql6 ql6Var = (ql6) this.c;
        if (ql6Var instanceof ql6) {
            ql6Var.e = hlVar;
        }
    }

    @Override // defpackage.rl
    public ql n() {
        String str = (String) xs7.M(bw4.a, new a21(this, null));
        vqc vqcVar = (vqc) ((xzc) ((t97) this.b).getValue());
        vqcVar.getClass();
        String strV = vqcVar.v(PmsKey.f13callsendpoint, null);
        if (strV == null) {
            strV = "";
        }
        return new ql(str, strV);
    }

    public void o() {
        ej7 ej7Var = (ej7) this.b;
        swb.i(ej7Var);
        ej7Var.a(false);
    }

    @Override // defpackage.j28
    public void p(i38 i38Var, Handler handler) {
        ((MediaCodec) this.a).setOnFrameRenderedListener(new bx(this, i38Var, 3), handler);
    }

    public void r(Bundle bundle) throws ClassNotFoundException {
        HashSet hashSet;
        String string = ((Context) this.c).getString(cvb.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = (HashSet) this.b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (tw6.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    s((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new StartupException(e);
            }
        }
    }

    @Override // defpackage.j28, defpackage.j24
    public void release() {
        MediaCodec mediaCodec = (MediaCodec) this.a;
        this.b = null;
        this.c = null;
        try {
            int i = oze.a;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
        } finally {
            mediaCodec.release();
        }
    }

    @Override // defpackage.j28
    public void releaseOutputBuffer(int i, boolean z) {
        ((MediaCodec) this.a).releaseOutputBuffer(i, z);
    }

    public Object s(Class cls, HashSet hashSet) {
        Object objB;
        if (kne.a()) {
            try {
                Trace.beginSection(am7.C(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap map = (HashMap) this.a;
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                tw6 tw6Var = (tw6) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = tw6Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            s(cls2, hashSet);
                        }
                    }
                }
                objB = tw6Var.b((Context) this.c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    @Override // defpackage.j28
    public void setParameters(Bundle bundle) {
        ((MediaCodec) this.a).setParameters(bundle);
    }

    @Override // defpackage.nl
    public void setSessionInfo(ml mlVar) {
        if (mlVar == null) {
            f03 f03VarY = y();
            hw4 hw4Var = hw4.a;
            lqc lqcVar = (lqc) f03VarY;
            lqcVar.getClass();
            String strJoin = TextUtils.join(",", hw4Var);
            te5 te5Var = (te5) lqcVar.g.edit();
            te5Var.putString("user.callSession", strJoin);
            te5Var.apply();
            return;
        }
        f03 f03VarY2 = y();
        List listB = p23.B(mlVar.a, mlVar.b, mlVar.c);
        lqc lqcVar2 = (lqc) f03VarY2;
        lqcVar2.getClass();
        String strJoin2 = TextUtils.join(",", listB);
        te5 te5Var2 = (te5) lqcVar2.g.edit();
        te5Var2.putString("user.callSession", strJoin2);
        te5Var2.apply();
    }

    public void t(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        Map map = (Map) this.a;
        thb thbVar = new thb(byteArrayOutputStream, map, (Map) this.b, (is9) this.c);
        is9 is9Var = (is9) map.get(obj.getClass());
        if (is9Var != null) {
            is9Var.a(obj, thbVar);
        } else {
            throw new EncodingException("No encoder for " + obj.getClass());
        }
    }

    public o10 u(int i) {
        if (i < 0) {
            return null;
        }
        List list = (List) this.a;
        if (i >= list.size()) {
            return null;
        }
        return (o10) list.get(i);
    }

    public int v() {
        List list = (List) this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public o10 w(String str) {
        for (o10 o10Var : (List) this.a) {
            if (r1g.c(str, o10Var.q)) {
                return o10Var;
            }
        }
        return null;
    }

    public o10 x(j10 j10Var) {
        for (o10 o10Var : (List) this.a) {
            if (o10Var.a == j10Var) {
                return o10Var;
            }
        }
        return null;
    }

    public f03 y() {
        return (f03) ((t97) this.a).getValue();
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        sn1Var.a(new re(29, this), pa2.j());
        ((ud6) this.c).a.set(sn1Var);
        return "HandlerScheduledFuture-" + ((Callable) this.b).toString();
    }

    public jj7(xwb xwbVar) {
        this.b = new CopyOnWriteArrayList();
        this.c = new Handler(Looper.getMainLooper());
        if (xwbVar == null) {
            throw new IllegalArgumentException("Illegal 'uncaughtExceptionHandler' value: null");
        }
        this.a = xwbVar;
    }

    public jj7(s16 s16Var, s16 s16Var2, int i) {
        s16Var2 = (i & 2) != 0 ? new opd(2) : s16Var2;
        r7e r7eVarD = wrd.a.getAccessor().d(xg9.class);
        this.a = s16Var;
        this.b = s16Var2;
        this.c = r7eVarD;
    }

    public jj7(mnc mncVar) {
        this(new u5b(26, mncVar), (s16) null, 6);
    }

    public jj7(ea6 ea6Var) {
        gk9 gk9Var = oyb.a;
        hk9 hk9Var = udd.c;
        this.a = ea6Var;
        this.b = gk9Var;
        this.c = hk9Var;
    }

    public jj7(int i) {
        switch (i) {
            case 8:
                Bitmap[] bitmapArr = new Bitmap[25];
                for (int i2 = 0; i2 < 25; i2++) {
                    bitmapArr[i2] = null;
                }
                this.a = bitmapArr;
                Integer num = 50;
                this.b = new xm0(a24.W(num.doubleValue() * 1048576), 0);
                this.c = new kr7(100);
                break;
            default:
                this.a = new SparseArray();
                break;
        }
    }

    public jj7(p10 p10Var) {
        this.a = p10Var.a;
        this.b = p10Var.b;
        this.c = p10Var.c;
    }

    public jj7(Context context) {
        this.c = context.getApplicationContext();
        this.b = new HashSet();
        this.a = new HashMap();
    }

    public jj7(int i, String str, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.a = str;
        if (arrayList == null) {
            listUnmodifiableList = Collections.emptyList();
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.b = listUnmodifiableList;
        this.c = bArr;
    }

    public jj7(MediaCodec mediaCodec) {
        this.a = mediaCodec;
        if (oze.a < 21) {
            this.b = mediaCodec.getInputBuffers();
            this.c = mediaCodec.getOutputBuffers();
        }
    }

    public jj7(i50... i50VarArr) {
        fgd fgdVar = new fgd();
        pld pldVar = new pld();
        pldVar.c = 1.0f;
        pldVar.d = 1.0f;
        g50 g50Var = g50.e;
        pldVar.e = g50Var;
        pldVar.f = g50Var;
        pldVar.g = g50Var;
        pldVar.h = g50Var;
        ByteBuffer byteBuffer = i50.a;
        pldVar.k = byteBuffer;
        pldVar.l = byteBuffer.asShortBuffer();
        pldVar.m = byteBuffer;
        pldVar.b = -1;
        i50[] i50VarArr2 = new i50[i50VarArr.length + 2];
        this.a = i50VarArr2;
        System.arraycopy(i50VarArr, 0, i50VarArr2, 0, i50VarArr.length);
        this.b = fgdVar;
        this.c = pldVar;
        i50VarArr2[i50VarArr.length] = fgdVar;
        i50VarArr2[i50VarArr.length + 1] = pldVar;
    }

    public jj7(ud6 ud6Var, Handler handler, Callable callable) {
        this.c = ud6Var;
        this.a = handler;
        this.b = callable;
    }

    public jj7(String str) {
        String strConcat = str.length() != 0 ? "ExoPlayer:Loader:".concat(str) : new String("ExoPlayer:Loader:");
        int i = mze.a;
        this.a = Executors.newSingleThreadExecutor(new v93(1, strConcat));
    }

    public jj7(u48 u48Var) {
        this.c = u48Var;
        this.a = new g18(this);
    }
}
