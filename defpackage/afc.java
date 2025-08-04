package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import androidx.cardview.widget.CardView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.BufferUnderflowException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.CameraVideoCapturer;

/* loaded from: classes2.dex */
public final class afc implements of3, ws1, CameraVideoCapturer.CameraSwitchHandler, gf5, af1, wx7, Provider, nn1 {
    public static final Object c = new Object();
    public static tsf o;
    public Object a;
    public Object b;

    public /* synthetic */ afc(Object obj) {
        this.b = obj;
    }

    public static afc i(Context context) throws IOException {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
            } catch (IOException | Error | OverlappingFileLockException unused) {
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException unused2) {
            channel = null;
            fileLockLock = null;
        }
        try {
            return new afc(channel, fileLockLock);
        } catch (IOException | Error | OverlappingFileLockException unused3) {
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (IOException unused4) {
                }
            }
            if (channel != null) {
                try {
                    channel.close();
                } catch (IOException unused5) {
                }
            }
            return null;
        }
    }

    public static n6g k(Context context, Intent intent, boolean z) {
        tsf tsfVar;
        synchronized (c) {
            try {
                if (o == null) {
                    o = new tsf(context);
                }
                tsfVar = o;
            } finally {
            }
        }
        if (!z) {
            return tsfVar.b(intent).j(new gr(2), new g95(27));
        }
        if (b0d.t().w(context)) {
            synchronized (kef.b) {
                try {
                    kef.a(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        kef.c.a(kef.a);
                    }
                    tsfVar.b(intent).i(new xle(14, intent));
                } finally {
                }
            }
        } else {
            tsfVar.b(intent);
        }
        return gwf.o(-1);
    }

    public void A(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.a).getContext().obtainStyledAttributes(attributeSet, nwb.AppCompatTextView, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(nwb.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(nwb.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            H(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void B(Throwable th) {
        ((rh9) this.b).getClass();
        zb5 zb5Var = (zb5) this.a;
        c5b c5bVarA = zb5Var.a();
        z4b z4bVar = zb5Var.b;
        c5bVarA.d(z4bVar, "NetworkFetchProducer", th, null);
        zb5Var.a().e(z4bVar, "NetworkFetchProducer", false);
        ((ji0) z4bVar).h("network", "default");
        zb5Var.a.e(th);
    }

    public void C(InputStream inputStream, int i) throws IOException {
        kl8 kl8Var;
        n06.s();
        rh9 rh9Var = (rh9) this.b;
        qe4 qe4Var = (qe4) rh9Var.b;
        if (i > 0) {
            qe4Var.getClass();
            kl8Var = new kl8((il8) qe4Var.b, i);
        } else {
            qe4Var.getClass();
            kl8Var = new kl8((il8) qe4Var.b);
        }
        w66 w66Var = (w66) rh9Var.c;
        byte[] bArr = (byte[]) w66Var.get(16384);
        while (true) {
            try {
                int i2 = inputStream.read(bArr);
                zb5 zb5Var = (zb5) this.a;
                if (i2 < 0) {
                    ((bm3) rh9Var.d).y(zb5Var);
                    rh9Var.c(kl8Var, zb5Var);
                    w66Var.g(bArr);
                    kl8Var.close();
                    n06.s();
                    return;
                }
                if (i2 > 0) {
                    kl8Var.write(bArr, 0, i2);
                    rh9Var.d(kl8Var, zb5Var);
                    zb5Var.a.i(i > 0 ? kl8Var.c / i : 1.0f - ((float) Math.exp((-r4) / 50000.0d)));
                }
            } catch (Throwable th) {
                w66Var.g(bArr);
                kl8Var.close();
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0223, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D(android.content.Context r12, android.content.res.XmlResourceParser r13) throws org.xmlpull.v1.XmlPullParserException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.afc.D(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    public n6g E(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.a;
        boolean z = context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & 268435456) != 0;
        if (z && !z2) {
            return k(context, intent, z2);
        }
        rz3 rz3Var = new rz3(context, 4, intent);
        gr grVar = (gr) this.b;
        return gwf.c(rz3Var, grVar).k(grVar, new qa5(context, intent, z2, 0));
    }

    public void F() throws IOException {
        try {
            ((FileLock) this.b).release();
            ((FileChannel) this.a).close();
        } catch (IOException unused) {
        }
    }

    public void G(lhd lhdVar, av3 av3Var, h87 h87Var) throws JSONException {
        String str;
        mfd mfdVar = (mfd) ((s16) this.b).invoke();
        if (mfdVar == null) {
            h87Var.invoke(new IllegalStateException("Signaling is not ready or released"));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "get-participant-list-chunk");
        jSONObject.put(NewHtcHomeBadger.COUNT, 0);
        int i = t86.$EnumSwitchMapping$0[hr1.t(1)];
        if (i == 1) {
            str = "GRID";
        } else if (i == 2) {
            str = "SIDE";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "ADMIN";
        }
        jSONObject.put("listType", str);
        w2d w2dVar = (w2d) lhdVar.b;
        if (w2dVar instanceof v2d) {
            jSONObject.put("roomId", ((v2d) w2dVar).a);
        }
        mfdVar.j(jSONObject, new uw0(this, lhdVar, h87Var, av3Var), new qs(this, h87Var, 5));
    }

    public void H(boolean z) {
        kv4 kv4Var = (kv4) ((vt4) this.b).a.b;
        if (kv4Var.Y != z) {
            if (kv4Var.c != null) {
                pt4 pt4VarA = pt4.a();
                iv4 iv4Var = kv4Var.c;
                pt4VarA.getClass();
                e07.o(iv4Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = pt4VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    pt4VarA.b.remove(iv4Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            kv4Var.Y = z;
            if (z) {
                kv4.a(kv4Var.a, pt4.a().b());
            }
        }
    }

    public void I(int i, int i2, int i3, int i4) {
        CardView cardView = (CardView) this.b;
        cardView.o.set(i, i2, i3, i4);
        Rect rect = cardView.c;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    @Override // defpackage.wx7
    public void a(Object obj) {
        ((wx7) this.a).a(obj);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Iterator it = ((r10) this.a).g.iterator();
        while (it.hasNext()) {
            mn8 mn8Var = (mn8) ((vz) it.next());
            jj7 jj7Var = mn8Var.A0;
            if (jj7Var != null && jj7Var.v() == 1) {
                o10 o10VarU = mn8Var.A0.u(0);
                j10 j10Var = o10VarU.a;
                j10 j10Var2 = j10.o;
                if (j10Var == j10Var2 || ete.L(o10VarU)) {
                    if (TextUtils.equals(o10VarU.q, ((o10) this.b).q) && mn8Var.A0.v() == 1) {
                        o10 o10VarU2 = mn8Var.A0.u(0);
                        if (o10VarU2.a == j10Var2 || ete.L(o10VarU2)) {
                            mn4 mn4VarC = mn8Var.o.c(0);
                            if (mn4VarC != null) {
                                ywa ywaVarA = a06.a.get();
                                ywaVarA.e = tr6.a(mn8Var.Q0.a(o10VarU2));
                                ywaVarA.l = mn4VarC.X;
                                mn4VarC.i(ywaVarA.a());
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.wx7
    public void b() {
        ((wx7) this.a).b();
    }

    @Override // defpackage.ws1
    public void c(m25 m25Var) {
        CaptureResult captureResult = (CaptureResult) this.b;
        super.c(m25Var);
        try {
            Integer num = (Integer) captureResult.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                m25Var.d(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
        }
        Long l = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        ArrayList arrayList = m25Var.a;
        if (l != null) {
            m25Var.c("ExposureTime", String.valueOf(l.longValue() / TimeUnit.SECONDS.toNanos(1L)), arrayList);
        }
        Float f = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            m25Var.c("FNumber", String.valueOf(f.floatValue()), arrayList);
        }
        Integer numValueOf = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (((Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (r2.intValue() / 100.0f)));
            }
            int iIntValue = numValueOf.intValue();
            m25Var.c("SensitivityType", String.valueOf(3), arrayList);
            m25Var.c("PhotographicSensitivity", String.valueOf(Math.min(65535, iIntValue)), arrayList);
        }
        Float f2 = (Float) captureResult.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f2 != null) {
            m25Var.c("FocalLength", ((long) (f2.floatValue() * 1000.0f)) + "/1000", arrayList);
        }
        Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_MODE);
        if (num2 != null) {
            int iT = hr1.t(num2.intValue() == 0 ? 2 : 1);
            m25Var.c("WhiteBalance", iT != 0 ? iT != 1 ? null : String.valueOf(1) : String.valueOf(0), arrayList);
        }
    }

    @Override // defpackage.wx7
    public void d(xi4 xi4Var) {
        bj4.e((AtomicReference) this.b, xi4Var);
    }

    @Override // defpackage.ws1
    public s9e e() {
        return (s9e) this.a;
    }

    @Override // defpackage.ws1
    public us1 f() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AWB_STATE);
        us1 us1Var = us1.a;
        if (num == null) {
            return us1Var;
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? us1Var : us1.X : us1.o : us1.c : us1.b;
    }

    @Override // defpackage.ws1
    public int g() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return 1;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return 2;
        }
        if (iIntValue != 2) {
            return (iIntValue == 3 || iIntValue == 4) ? 4 : 1;
        }
        return 3;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new b39((Context) ((Provider) this.a).get(), (ew3) ((Provider) this.b).get());
    }

    @Override // defpackage.ws1
    public long getTimestamp() {
        Long l = (Long) ((CaptureResult) this.b).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    @Override // defpackage.gf5
    public void h(File file) {
        k64 k64VarG = m64.g((m64) this.b, file);
        if (k64VarG == null || k64VarG.b != ".cnt") {
            return;
        }
        ((ArrayList) this.a).add(new j64(file, k64VarG.c));
    }

    @Override // defpackage.nn1
    public void j(y0c y0cVar, xbc xbcVar) {
        ((yv1) this.a).resumeWith(xbcVar);
    }

    @Override // defpackage.gf5
    public void l(File file) {
    }

    @Override // defpackage.ws1
    public ss1 m() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AE_STATE);
        ss1 ss1Var = ss1.a;
        if (num == null) {
            return ss1Var;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return ss1.b;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return ss1.X;
            }
            if (iIntValue == 3) {
                return ss1.Y;
            }
            if (iIntValue == 4) {
                return ss1.o;
            }
            if (iIntValue != 5) {
                return ss1Var;
            }
        }
        return ss1.c;
    }

    @Override // defpackage.gf5
    public void n(File file) {
    }

    @Override // defpackage.ws1
    public CaptureResult o() {
        return (CaptureResult) this.b;
    }

    @Override // org.webrtc.CameraVideoCapturer.CameraSwitchHandler
    public void onCameraSwitchDone(boolean z) {
        at1 at1Var = (at1) this.b;
        String str = (String) this.a;
        at1Var.e.log("CameraCapturerAdapter", "onCameraSwitchDone, new camera: " + str + ", is front: " + z);
        synchronized (at1Var.g) {
            at1Var.h = str;
            at1Var.i = z;
            at1Var.j = false;
        }
        Iterator it = at1Var.f.iterator();
        while (it.hasNext()) {
            ((jl7) it.next()).i(at1Var, true);
        }
    }

    @Override // org.webrtc.CameraVideoCapturer.CameraSwitchHandler
    public void onCameraSwitchError(String str) {
        at1 at1Var = (at1) this.b;
        at1Var.e.reportException("CameraCapturerAdapter", "Error on camera switch", new IllegalStateException(rf0.h("onCameraSwitchError, ", str)));
        synchronized (at1Var.g) {
            at1Var.j = false;
        }
        Iterator it = at1Var.f.iterator();
        while (it.hasNext()) {
            ((jl7) it.next()).i(at1Var, false);
        }
    }

    @Override // defpackage.wx7
    public void onError(Throwable th) {
        ((wx7) this.a).onError(th);
    }

    public int p() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return 1;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 2;
        }
        if (iIntValue == 1) {
            return 3;
        }
        if (iIntValue == 2) {
            return 4;
        }
        if (iIntValue == 3) {
            return 5;
        }
        if (iIntValue != 4) {
            return iIntValue != 5 ? 1 : 7;
        }
        return 6;
    }

    @Override // defpackage.af1
    public PointF q() {
        cf1 cf1Var = ((v75) this.a).g;
        ViewGroup.LayoutParams layoutParams = cf1Var != null ? cf1Var.getLayoutParams() : null;
        return (layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null) != null ? new PointF(r1.x, r1.y) : kjd.y(((cf1) this.b).getContext());
    }

    @Override // defpackage.nn1
    public void r(y0c y0cVar, IOException iOException) {
        yv1 yv1Var = (yv1) this.a;
        if (yv1Var.isCancelled()) {
            return;
        }
        IOException iOException2 = (IOException) this.b;
        if (iOException2 != null) {
            iOException2.initCause(iOException);
        }
        if (iOException2 != null) {
            iOException = iOException2;
        }
        yv1Var.resumeWith(new kcc(iOException));
    }

    @Override // defpackage.ws1
    public ts1 s() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AF_STATE);
        ts1 ts1Var = ts1.a;
        if (num == null) {
            return ts1Var;
        }
        switch (num.intValue()) {
        }
        return ts1Var;
    }

    public int t() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return 1;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return 3;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return 4;
            }
            if (iIntValue != 5) {
                return 1;
            }
        }
        return 2;
    }

    public int u() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return 1;
        }
        switch (num.intValue()) {
        }
        return 1;
    }

    public KeyListener v(KeyListener keyListener) {
        if (!(!(keyListener instanceof NumberKeyListener))) {
            return keyListener;
        }
        ((vt4) this.b).a.getClass();
        if (keyListener instanceof gu4) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new gu4(keyListener);
    }

    public Integer w(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2 != null && bigInteger != null) {
            BigInteger bigInteger3 = (BigInteger) this.a;
            BigInteger bigInteger4 = (BigInteger) this.b;
            this.a = bigInteger;
            this.b = bigInteger2;
            if (bigInteger3 != null && bigInteger4 != null) {
                if (bigInteger3.compareTo(bigInteger) <= 0 && bigInteger4.compareTo(bigInteger2) <= 0) {
                    BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger3);
                    BigInteger bigIntegerSubtract2 = bigInteger2.subtract(bigInteger4);
                    if (bigIntegerSubtract.compareTo(BigInteger.ZERO) <= 0) {
                        return null;
                    }
                    int iFloatValue = (int) ((bigIntegerSubtract2.floatValue() * 100) / bigIntegerSubtract.floatValue());
                    fz6 fz6Var = new fz6(0, 100, 1);
                    if (fz6Var.isEmpty()) {
                        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + fz6Var + '.');
                    }
                    Integer num = 0;
                    if (iFloatValue < num.intValue()) {
                        Integer num2 = 0;
                        iFloatValue = num2.intValue();
                    } else {
                        int i = fz6Var.b;
                        if (iFloatValue > Integer.valueOf(i).intValue()) {
                            iFloatValue = Integer.valueOf(i).intValue();
                        }
                    }
                    return Integer.valueOf(iFloatValue);
                }
                this.a = null;
                this.b = null;
            }
        }
        return null;
    }

    @Override // defpackage.af1
    public void x(float f, float f2) {
        Context context;
        v75 v75Var = (v75) this.a;
        cf1 cf1Var = v75Var.g;
        WindowManager windowManagerF = null;
        ViewGroup.LayoutParams layoutParams = cf1Var != null ? cf1Var.getLayoutParams() : null;
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.x = (int) f;
            layoutParams2.y = (int) f2;
        } else {
            layoutParams2 = null;
        }
        cf1 cf1Var2 = (cf1) this.b;
        udd.q("FakePipController", "update call local pip");
        if (layoutParams2 == null) {
            udd.q("FakePipController", "update call local pip was skip due to layout params are null");
            return;
        }
        try {
            cf1 cf1Var3 = v75Var.g;
            if (cf1Var3 != null && (context = cf1Var3.getContext()) != null) {
                windowManagerF = ek8.F(context);
            }
            if (windowManagerF != null) {
                windowManagerF.updateViewLayout(cf1Var2, layoutParams2);
            }
        } catch (IllegalArgumentException e) {
            udd.s("FakePipController", "can't update call local pip", e);
        }
    }

    public synchronized Map y() {
        try {
            if (((Map) this.b) == null) {
                this.b = Collections.unmodifiableMap(new HashMap((HashMap) this.a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.b;
    }

    public void z(List list) {
        zud zudVar = (zud) ((r7e) this.b).getValue();
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            osd osdVar = (osd) it.next();
            arrayList.add(new ftd(0L, osdVar.a, osdVar.b, osdVar.c, osdVar.o, osdVar.X, osdVar.Y, osdVar.Z, osdVar.w0, osdVar.x0, osdVar.y0, osdVar.z0, osdVar.A0, osdVar.B0, osdVar.C0, osdVar.D0));
        }
        aec aecVar = zudVar.a;
        aecVar.b();
        aecVar.c();
        try {
            zudVar.b.B(arrayList);
            aecVar.r();
        } finally {
            aecVar.l();
        }
    }

    public /* synthetic */ afc(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public /* synthetic */ afc(Object obj, Object obj2, boolean z) {
        this.b = obj;
        this.a = obj2;
    }

    public afc(EditText editText) {
        this.a = editText;
        this.b = new vt4(editText, false);
    }

    public afc(Context context, int i) throws Resources.NotFoundException {
        switch (i) {
            case 6:
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(bm3.F(wlb.materialCalendarStyle, context, MaterialCalendar.class.getCanonicalName()).data, xvb.MaterialCalendar);
                hk9.f(context, typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendar_dayStyle, 0));
                hk9.f(context, typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendar_dayInvalidStyle, 0));
                hk9.f(context, typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendar_daySelectedStyle, 0));
                hk9.f(context, typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendar_dayTodayStyle, 0));
                ColorStateList colorStateListI = wx3.i(context, typedArrayObtainStyledAttributes, xvb.MaterialCalendar_rangeFillColor);
                this.a = hk9.f(context, typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendar_yearStyle, 0));
                hk9.f(context, typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendar_yearSelectedStyle, 0));
                this.b = hk9.f(context, typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendar_yearTodayStyle, 0));
                new Paint().setColor(colorStateListI.getDefaultColor());
                typedArrayObtainStyledAttributes.recycle();
                break;
            default:
                this.a = context;
                this.b = new gr(2);
                break;
        }
    }

    public afc(int i) {
        switch (i) {
            case 20:
                this.a = new HashMap();
                break;
            default:
                this.a = new AtomicBoolean(false);
                break;
        }
    }
}
