package defpackage;

import android.os.Build;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Range;
import android.util.Size;
import android.view.View;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.webrtc.audio.JavaAudioDeviceModule;
import ru.ok.messages.video.fetcher.FetcherException;

/* loaded from: classes2.dex */
public final class f2b implements yx4, bw9, JavaAudioDeviceModule.AudioRecordErrorCallback, wx7, i36 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public /* synthetic */ f2b(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // defpackage.wx7
    public void a(Object obj) {
        switch (this.a) {
            case 7:
                ((wx7) this.c).a(obj);
                break;
            default:
                ((z9e) this.c).b.z();
                break;
        }
    }

    @Override // defpackage.bw9
    public void b() {
        switch (this.a) {
            case 4:
                ((a5b) ((d5b) this.b)).i(null);
                break;
            default:
                ((wx7) this.c).b();
                break;
        }
    }

    @Override // defpackage.bw9
    public void c(Object obj) {
        try {
            at7.Y((d5b) this.b, obj);
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.bw9
    public void d(xi4 xi4Var) {
        AtomicReference atomicReference;
        switch (this.a) {
            case 4:
                break;
            default:
                bj4.c((AtomicReference) this.b, xi4Var);
                return;
        }
        do {
            atomicReference = (AtomicReference) this.c;
            if (atomicReference.compareAndSet(null, xi4Var)) {
                return;
            }
        } while (atomicReference.get() == null);
        xi4Var.f();
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        qe4 qe4Var = (qe4) this.b;
        if (((xac) qe4Var.c).g) {
            return;
        }
        int iA = ((pw1) ((List) qe4Var.b).get(0)).a();
        boolean z = th instanceof ImageCaptureException;
        z9e z9eVar = (z9e) this.c;
        if (z) {
            s86 s86Var = z9eVar.c;
            eb0 eb0Var = new eb0(iA, (ImageCaptureException) th);
            s86Var.getClass();
            gt0.i();
            ((x80) s86Var.X).k.accept(eb0Var);
        } else {
            s86 s86Var2 = z9eVar.c;
            eb0 eb0Var2 = new eb0(iA, new ImageCaptureException("Failed to submit capture request", th));
            s86Var2.getClass();
            gt0.i();
            ((x80) s86Var2.X).k.accept(eb0Var2);
        }
        z9eVar.b.z();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.e2e f(long r19, java.util.ArrayList r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, defpackage.l2b r25, int r26) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2b.f(long, java.util.ArrayList, java.lang.String, java.lang.String, java.lang.String, l2b, int):e2e");
    }

    public View g(int i, int i2, int i3, int i4) {
        m9f m9fVar = (m9f) this.b;
        int i5 = m9fVar.i();
        int iL = m9fVar.l();
        int i6 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewM = m9fVar.m(i);
            int iD = m9fVar.d(viewM);
            int iN = m9fVar.n(viewM);
            ve veVar = (ve) this.c;
            veVar.b = i5;
            veVar.c = iL;
            veVar.d = iD;
            veVar.e = iN;
            if (i3 != 0) {
                veVar.a = i3;
                if (veVar.a()) {
                    return viewM;
                }
            }
            if (i4 != 0) {
                veVar.a = i4;
                if (veVar.a()) {
                    view = viewM;
                }
            }
            i += i6;
        }
        return view;
    }

    public zx4 h(int i) {
        HashMap map = (HashMap) this.c;
        return (map == null || !map.containsKey(Integer.valueOf(i))) ? ((yx4) this.b).r(i) : (zx4) map.get(Integer.valueOf(i));
    }

    public boolean i(View view) {
        m9f m9fVar = (m9f) this.b;
        int i = m9fVar.i();
        int iL = m9fVar.l();
        int iD = m9fVar.d(view);
        int iN = m9fVar.n(view);
        ve veVar = (ve) this.c;
        veVar.b = i;
        veVar.c = iL;
        veVar.d = iD;
        veVar.e = iN;
        veVar.a = 24579;
        return veVar.a();
    }

    public void j() {
        ihd ihdVar = (ihd) ((nhd) this.b);
        if (ihdVar.h()) {
            return;
        }
        ihdVar.onError(new FetcherException(4, "Failed to fetch Vimeo video"));
    }

    public nqd k(btf btfVar) {
        nqd nqdVar;
        synchronized (this.b) {
            nqdVar = (nqd) ((LinkedHashMap) this.c).remove(btfVar);
        }
        return nqdVar;
    }

    public List l(String str) {
        List listS0;
        synchronized (this.b) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (hhd.f(((btf) entry.getKey()).a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.c).remove((btf) it.next());
                }
                listS0 = o23.s0(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listS0;
    }

    public nqd m(btf btfVar) {
        nqd nqdVar;
        synchronized (this.b) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                Object nqdVar2 = linkedHashMap.get(btfVar);
                if (nqdVar2 == null) {
                    nqdVar2 = new nqd(btfVar);
                    linkedHashMap.put(btfVar, nqdVar2);
                }
                nqdVar = (nqd) nqdVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nqdVar;
    }

    @Override // defpackage.yx4
    public boolean o(int i) {
        return h(i) != null;
    }

    @Override // defpackage.bw9
    public void onError(Throwable th) {
        switch (this.a) {
            case 4:
                ((a5b) ((d5b) this.b)).i(th);
                break;
            default:
                ((wx7) this.c).onError(th);
                break;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
    public void onWebRtcAudioRecordError(String str) {
        ((m50) this.b).onWebRtcAudioRecordError(str);
        xwb xwbVar = (xwb) this.c;
        xwbVar.log("SharedPeerConnectionFac", "onWebRtcAudioRecordError: " + str);
        xwbVar.reportException("SharedPeerConnectionFac", "onWebRtcAudioRecordError", new Exception(rf0.h("onWebRtcAudioRecordError ", str)));
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
    public void onWebRtcAudioRecordInitError(String str) {
        ((m50) this.b).onWebRtcAudioRecordInitError(str);
        xwb xwbVar = (xwb) this.c;
        xwbVar.log("SharedPeerConnectionFac", "onWebRtcAudioRecordInitError: " + str);
        xwbVar.reportException("SharedPeerConnectionFac", "onWebRtcAudioRecordInitError", new Exception(rf0.h("onWebRtcAudioRecordInitError ", str)));
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
    public void onWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
        ((m50) this.b).onWebRtcAudioRecordStartError(audioRecordStartErrorCode, str);
        xwb xwbVar = (xwb) this.c;
        xwbVar.log("SharedPeerConnectionFac", "onWebRtcAudioRecordStartError: . " + str);
        xwbVar.reportException("SharedPeerConnectionFac", "onWebRtcAudioRecordStartError", new Exception(rf0.h("onWebRtcAudioRecordStartError ", str)));
    }

    @Override // defpackage.yx4
    public zx4 r(int i) {
        return h(i);
    }

    public /* synthetic */ f2b(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public f2b(IBinder iBinder) throws RemoteException {
        this.a = 18;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new m2g(iBinder);
            this.b = null;
        } else {
            "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor));
            throw new RemoteException();
        }
    }

    public f2b(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new pq3(vhc.g, new hge(whc.i), Integer.valueOf(zhc.e), (Integer) null, 20);
                this.c = new pq3(vhc.c, new hge(whc.f), Integer.valueOf(zhc.t), (Integer) null, 20);
                break;
            case 8:
                this.b = new Object();
                this.c = new LinkedHashMap();
                break;
            case 13:
                break;
            default:
                t97 t97Var = mqc.l;
                this.b = new r7e(new xq());
                this.c = t97Var;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public f2b(fu1 fu1Var, yx4 yx4Var, xe6 xe6Var) {
        Range rangeB1;
        this.a = 2;
        this.b = yx4Var;
        ArrayList arrayListK = xe6Var.k(ExtraSupportedQualityQuirk.class);
        if (arrayListK.isEmpty()) {
            return;
        }
        ?? EmptyMap = 0;
        q3f q3fVarA = null;
        EmptyMap = 0;
        EmptyMap = 0;
        e07.p(null, arrayListK.size() == 1);
        ((ExtraSupportedQualityQuirk) arrayListK.get(0)).getClass();
        if ("motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL)) {
            if ("1".equals(fu1Var.d()) && !yx4Var.o(4)) {
                zx4 zx4VarR = yx4Var.r(1);
                g90 g90Var = (zx4VarR == null || zx4VarR.d().isEmpty()) ? null : (g90) zx4VarR.d().get(0);
                if (g90Var != null) {
                    try {
                        q3fVarA = s3f.a(r3f.Z1(t2f.d(g90Var)), null);
                    } catch (InvalidConfigException unused) {
                    }
                    if (q3fVarA != null) {
                        rangeB1 = q3fVarA.b1();
                    } else {
                        rangeB1 = mb0.f;
                    }
                    Size size = hjd.d;
                    f90 f90VarE = f90.e(zx4VarR.a(), zx4VarR.b(), zx4VarR.c(), Collections.singletonList(x87.D(g90Var, size, rangeB1)));
                    EmptyMap = new HashMap();
                    EmptyMap.put(4, f90VarE);
                    Size size2 = new Size(g90Var.e, g90Var.f);
                    if (size.getHeight() * size.getWidth() > size2.getHeight() * size2.getWidth()) {
                        EmptyMap.put(1, f90VarE);
                    }
                }
            }
        } else {
            EmptyMap = Collections.emptyMap();
        }
        if (EmptyMap != 0) {
            this.c = new HashMap((Map) EmptyMap);
        }
    }

    public f2b(xne xneVar) {
        this.a = 11;
        this.b = xneVar.a;
        this.c = xneVar.b;
    }

    public f2b(m9f m9fVar) {
        this.a = 14;
        this.b = m9fVar;
        ve veVar = new ve();
        veVar.a = 0;
        this.c = veVar;
    }
}
