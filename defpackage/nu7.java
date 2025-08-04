package defpackage;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.animation.Animation;
import com.google.android.gms.tasks.Task;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.sdk.vendor.StoreServicesInfo$ServicesException;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.DataChannel;
import org.webrtc.EncodedImage;
import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoCodecStatus;
import org.webrtc.VideoDecoder;
import org.webrtc.VideoDecoderFallback;
import ru.ok.android.webrtc.protocol.exceptions.RtcInternalHandleException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public class nu7 implements g28, s3e, oaa, g73, DataChannel.Observer, i36, kja, hx9, c39, VideoDecoder {
    public static final pv0 c = new pv0(19);
    public Object a;
    public Object b;

    public /* synthetic */ nu7(Object obj) {
        this.a = obj;
    }

    public static tn4[] h(tn4 tn4Var, tn4 tn4Var2, tn4 tn4Var3) {
        float f = tn4Var.a;
        float f2 = tn4Var2.a;
        float f3 = f - f2;
        float f4 = tn4Var.b;
        float f5 = tn4Var2.b;
        float f6 = f4 - f5;
        float f7 = tn4Var3.a;
        float f8 = f2 - f7;
        float f9 = tn4Var3.b;
        float f10 = f5 - f9;
        float f11 = (f + f2) / 2.0f;
        float f12 = (f4 + f5) / 2.0f;
        float f13 = (f2 + f7) / 2.0f;
        float f14 = (f9 + f5) / 2.0f;
        float fSqrt = (float) Math.sqrt((f6 * f6) + (f3 * f3));
        float fSqrt2 = (float) Math.sqrt((f10 * f10) + (f8 * f8));
        float f15 = f11 - f13;
        float f16 = f12 - f14;
        float f17 = fSqrt2 / (fSqrt + fSqrt2);
        if (Float.isNaN(f17)) {
            f17 = 0.0f;
        }
        float f18 = tn4Var2.a - ((f15 * f17) + f13);
        float f19 = f5 - ((f16 * f17) + f14);
        return new tn4[]{new tn4(f11 + f18, f12 + f19), new tn4(f13 + f18, f14 + f19)};
    }

    public static s2e q(SpannableString spannableString, int i, x2e x2eVar) {
        s2e s2eVar;
        int i2 = 0;
        s2e[] s2eVarArr = (s2e[]) spannableString.getSpans(0, spannableString.length(), s2e.class);
        if (s2eVarArr != null) {
            int length = s2eVarArr.length;
            while (true) {
                if (i2 >= length) {
                    s2eVar = null;
                    break;
                }
                s2eVar = s2eVarArr[i2];
                int spanStart = spannableString.getSpanStart(s2eVar);
                int spanEnd = spannableString.getSpanEnd(s2eVar);
                if (s2eVar.a.a == x2eVar.a && spanStart <= i && i <= spanEnd && spanEnd - spanStart > 0) {
                    break;
                }
                i2++;
            }
            if (s2eVar != null) {
                return s2eVar;
            }
        }
        return null;
    }

    public static boolean v(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            m75.n("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", bitmap);
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        m75.n("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", bitmap);
        return false;
    }

    public ha0 A() throws IOException {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(s());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = hr1.w(5)[iOptInt];
        if (i2 == 0) {
            throw new NullPointerException("Null registrationStatus");
        }
        Long lValueOf = Long.valueOf(jOptLong);
        Long lValueOf2 = Long.valueOf(jOptLong2);
        String str = i2 == 0 ? " registrationStatus" : "";
        if (str.isEmpty()) {
            return new ha0(i2, lValueOf2.longValue(), lValueOf.longValue(), strOptString, strOptString2, strOptString3, strOptString4);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // defpackage.oaa
    public void I(CharSequence charSequence) {
        String string;
        k77[] k77VarArr = ChatsListSearchScreen.N0;
        bt2 bt2VarM0 = ((ChatsListSearchScreen) this.a).m0();
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        grd grdVar = bt2VarM0.I0;
        if (string.equals(((js2) grdVar.getValue()).b)) {
            udd.q(bt2VarM0.N0, "Same query for search, ignore it");
            return;
        }
        String str = ((js2) grdVar.getValue()).b;
        grdVar.m(null, new js2(is2.a, string, dp6.d, (string.length() <= 0 || !h0e.t0(string, str != null ? str : "")) ? hw4.a : ((js2) grdVar.getValue()).d, true));
        if (string.length() == 0) {
            bt2VarM0.t(false);
            return;
        }
        qod qodVar = bt2VarM0.Q0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        bt2VarM0.o.d();
        qod qodVar2 = bt2VarM0.R0;
        if (qodVar2 != null) {
            qodVar2.cancel((CancellationException) null);
        }
        g37 g37Var = (g37) bt2VarM0.T0.T0(bt2VarM0, bt2.U0[0]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        bt2VarM0.K0.m(null, string);
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        ((vx4) this.b).k.n.remove((yw4) this.a);
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        ((g73) this.b).b();
    }

    @Override // defpackage.c39
    public void c(apa apaVar) {
        ((ConcurrentHashMap) this.a).put(((dt7) this.b).d(apaVar), apaVar);
    }

    @Override // org.webrtc.VideoDecoder
    public long createNative(long j) {
        return ((VideoDecoder) this.a).createNative(j);
    }

    @Override // defpackage.g73, defpackage.zhd
    public void d(xi4 xi4Var) {
        bj4.c((AtomicReference) this.a, xi4Var);
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus decode(EncodedImage encodedImage, VideoDecoder.DecodeInfo decodeInfo, long j) {
        return ((VideoDecoder) this.a).decode(encodedImage, decodeInfo, j);
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        vx4 vx4Var = (vx4) this.b;
        vx4Var.k.n.remove((yw4) this.a);
        boolean z = th instanceof MediaCodec.CodecException;
        xx4 xx4Var = vx4Var.k;
        if (!z) {
            xx4Var.b(0, th.getMessage(), th);
            return;
        }
        MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
        xx4Var.getClass();
        xx4Var.b(1, codecException.getMessage(), codecException);
    }

    @Override // defpackage.s3e
    public Object get() {
        n80 n80Var = (n80) this.a;
        int i = n80Var.c;
        if (i == -1) {
            i = 5;
        }
        int i2 = n80Var.b;
        if (i2 == -1) {
            i2 = 2;
        }
        e90 e90Var = (e90) this.b;
        int i3 = e90Var.e;
        int i4 = n80Var.e;
        if (i4 != -1) {
            i3 = i4;
        }
        int iM = gwf.M(n80Var.d, i3, i2, e90Var.d);
        List list = m80.e;
        stf stfVar = new stf();
        stfVar.a = -1;
        stfVar.b = -1;
        stfVar.c = -1;
        stfVar.o = -1;
        stfVar.a = Integer.valueOf(i);
        stfVar.o = Integer.valueOf(i2);
        stfVar.c = Integer.valueOf(i3);
        stfVar.b = Integer.valueOf(iM);
        return stfVar.b();
    }

    @Override // org.webrtc.VideoDecoder
    public String getImplementationName() {
        VideoDecoder videoDecoder = (VideoDecoder) this.a;
        return videoDecoder instanceof VideoDecoderFallback ? "VideoDecoderFallback" : videoDecoder.getImplementationName();
    }

    public void i() {
        ul7 ul7Var = (ul7) this.a;
        if (ul7Var != null) {
            ((AtomicBoolean) ul7Var.b).set(true);
            ((ScheduledFuture) ul7Var.a).cancel(true);
        }
        this.a = null;
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus initDecode(VideoDecoder.Settings settings, VideoDecoder.Callback callback) {
        ((xwb) this.b).log("VideoDecoderLifecycleLogger", "initDecode(cores=" + settings.numberOfCores + ", size=" + settings.width + "x" + settings.height + ")");
        return ((VideoDecoder) this.a).initDecode(settings, callback);
    }

    public void j(Object obj, String str) {
        HashMap map = (HashMap) this.a;
        obj.getClass();
        map.put(str, obj);
        ((ArrayList) this.b).remove(str);
    }

    @Override // defpackage.kja
    public Object k(Uri uri, tz3 tz3Var) {
        pg5 pg5Var = (pg5) ((kja) this.a).k(uri, tz3Var);
        List list = (List) this.b;
        return (list == null || list.isEmpty()) ? pg5Var : (pg5) pg5Var.a(list);
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        Exception excE = task.e();
        if (excE != null) {
            udd.s(((fb6) this.b).b, "fail deletePushToken", new StoreServicesInfo$ServicesException("failure to delete token", excE));
        }
        ((Continuation) this.a).resumeWith(jue.a);
    }

    public w9 m() {
        return new w9((rn4) this.a);
    }

    @Override // defpackage.g28
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public dx g(e28 e28Var) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        String str = e28Var.a.a;
        dx dxVar = null;
        try {
            String strValueOf = String.valueOf(str);
            xs7.e(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                dx dxVar2 = new dx(mediaCodecCreateByCodecName, (HandlerThread) ((p3e) this.a).get(), (HandlerThread) ((p3e) this.b).get(), false, true);
                try {
                    xs7.l();
                    dx.a(dxVar2, e28Var.b, e28Var.d, e28Var.e);
                    return dxVar2;
                } catch (Exception e) {
                    e = e;
                    dxVar = dxVar2;
                    if (dxVar != null) {
                        dxVar.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            mediaCodecCreateByCodecName = null;
        }
    }

    @Override // org.webrtc.DataChannel.Observer
    public void onBufferedAmountChange(long j) {
        az3 az3Var = (az3) this.b;
        Iterator it = az3Var.e.iterator();
        while (it.hasNext()) {
            hz5 hz5Var = (hz5) it.next();
            try {
                if (az3Var == hz5Var.b) {
                    hz5.b(hz5Var.g);
                }
            } catch (Throwable th) {
                az3Var.b.reportException("DataChannelRtcTransport", "rtc.datachannel.buffer.listen", new RtcInternalHandleException(th));
            }
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public void onError(Throwable th) {
        ((g73) this.b).onError(th);
    }

    @Override // org.webrtc.DataChannel.Observer
    public void onMessage(DataChannel.Buffer buffer) {
        ByteBuffer byteBuffer = buffer.data;
        byte[] bArr = new byte[byteBuffer.remaining()];
        int i = buffer.binary ? 2 : 1;
        byteBuffer.get(bArr);
        az3 az3Var = (az3) this.b;
        Iterator it = az3Var.d.iterator();
        while (it.hasNext()) {
            try {
                ((nhc) it.next()).a(az3Var, bArr, i);
            } catch (Throwable th) {
                az3Var.b.reportException("DataChannelRtcTransport", "rtc.datachannel.listen.response", new RtcInternalHandleException(th));
            }
        }
    }

    @Override // org.webrtc.DataChannel.Observer
    public void onStateChange() {
        boolean z = ((DataChannel) this.a).state() == DataChannel.State.OPEN;
        az3 az3Var = (az3) this.b;
        Iterator it = az3Var.c.iterator();
        while (it.hasNext()) {
            try {
                ((mhc) it.next()).a(az3Var, z);
            } catch (Throwable th) {
                az3Var.b.reportException("DataChannelRtcTransport", "rtc.datachannel.handle.connection", new RtcInternalHandleException(th));
            }
        }
    }

    @Override // defpackage.oaa
    public void p() {
        bm3.r((nea) this.b);
        zu2.c.P1().d();
    }

    public Bitmap r(int i) {
        Object objPollFirst;
        jj7 jj7Var = (jj7) this.b;
        synchronized (jj7Var) {
            lr0 lr0Var = (lr0) ((SparseArray) jj7Var.a).get(i);
            if (lr0Var == null) {
                objPollFirst = null;
            } else {
                objPollFirst = lr0Var.c.pollFirst();
                if (((lr0) jj7Var.b) != lr0Var) {
                    jj7Var.E(lr0Var);
                    lr0 lr0Var2 = (lr0) jj7Var.b;
                    if (lr0Var2 == null) {
                        jj7Var.b = lr0Var;
                        jj7Var.c = lr0Var;
                    } else {
                        lr0Var.d = lr0Var2;
                        lr0Var2.a = lr0Var;
                        jj7Var.b = lr0Var;
                    }
                }
            }
        }
        if (objPollFirst != null) {
            synchronized (this) {
                ((HashSet) this.a).remove(objPollFirst);
            }
        }
        Bitmap bitmap = (Bitmap) objPollFirst;
        if (bitmap == null || !v(bitmap)) {
            return null;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus release() {
        ((xwb) this.b).log("VideoDecoderLifecycleLogger", "release()");
        return ((VideoDecoder) this.a).release();
    }

    public File s() {
        if (((File) this.a) == null) {
            synchronized (this) {
                try {
                    if (((File) this.a) == null) {
                        ih5 ih5Var = (ih5) this.b;
                        ih5Var.a();
                        this.a = new File(ih5Var.a.getFilesDir(), "PersistedInstallation." + ((ih5) this.b).c() + ".json");
                    }
                } finally {
                }
            }
        }
        return (File) this.a;
    }

    public List t(CharSequence charSequence) {
        if (charSequence == null || h0e.c0(charSequence)) {
            return hw4.a;
        }
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.b;
        spannableStringBuilder.clear();
        spannableStringBuilder.clearSpans();
        spannableStringBuilder.append(charSequence);
        Object[] spans = spannableStringBuilder.getSpans(0, charSequence.length(), ip8.class);
        ArrayList arrayList = new ArrayList();
        for (Object obj : spans) {
            if (((ip8) obj).a.c == ep8.a) {
                arrayList.add(obj);
            }
        }
        return o23.s0(arrayList);
    }

    public void u(ha0 ha0Var) throws IOException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ha0Var.a);
            jSONObject.put("Status", hr1.t(ha0Var.b));
            jSONObject.put("AuthToken", ha0Var.c);
            jSONObject.put("RefreshToken", ha0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ha0Var.f);
            jSONObject.put("ExpiresInSecs", ha0Var.e);
            jSONObject.put("FisError", ha0Var.g);
            ih5 ih5Var = (ih5) this.b;
            ih5Var.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", ih5Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(s())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public void w(MotionEvent motionEvent) {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.add(new tn4(motionEvent.getX(), motionEvent.getY()));
        int size = arrayList.size();
        rn4 rn4Var = (rn4) this.a;
        if (size == 2) {
            float f = ((tn4) arrayList.get(0)).a;
            float f2 = ((tn4) arrayList.get(0)).b;
            float f3 = ((tn4) arrayList.get(1)).a;
            float f4 = ((tn4) arrayList.get(1)).b;
            rn4Var.a.add(new sn4(1, new float[]{f, f2, f3, f4}));
            Path path = rn4Var.b;
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
        }
        if (arrayList.size() > 3) {
            tn4[] tn4VarArrH = h((tn4) arrayList.get(0), (tn4) arrayList.get(1), (tn4) arrayList.get(2));
            tn4[] tn4VarArrH2 = h((tn4) arrayList.get(1), (tn4) arrayList.get(2), (tn4) arrayList.get(3));
            float f5 = ((tn4) arrayList.get(1)).a;
            float f6 = ((tn4) arrayList.get(1)).b;
            tn4 tn4Var = tn4VarArrH[1];
            float f7 = tn4Var.a;
            tn4 tn4Var2 = tn4VarArrH2[0];
            float f8 = tn4Var2.a;
            float f9 = ((tn4) arrayList.get(2)).a;
            float f10 = ((tn4) arrayList.get(2)).b;
            float f11 = tn4Var.b;
            float f12 = tn4Var2.b;
            rn4Var.a.add(new sn4(2, new float[]{f5, f6, f7, f11, f8, f12, f9, f10}));
            Path path2 = rn4Var.b;
            path2.moveTo(f5, f6);
            path2.cubicTo(f7, f11, f8, f12, f9, f10);
            arrayList.remove(0);
        }
    }

    public void x(Exception exc, boolean z) {
        this.b = null;
        HashSet hashSet = (HashSet) this.a;
        ws6 ws6VarJ = ws6.j(hashSet);
        hashSet.clear();
        po5 po5VarListIterator = ws6VarJ.listIterator(0);
        while (po5VarListIterator.hasNext()) {
            v64 v64Var = (v64) po5VarListIterator.next();
            v64Var.getClass();
            v64Var.j(exc, z ? 1 : 3);
        }
    }

    public Object y() {
        Object obj;
        jj7 jj7Var = (jj7) this.b;
        synchronized (jj7Var) {
            lr0 lr0Var = (lr0) jj7Var.c;
            if (lr0Var == null) {
                obj = null;
            } else {
                Object objPollLast = lr0Var.c.pollLast();
                if (lr0Var.c.isEmpty()) {
                    jj7Var.E(lr0Var);
                    ((SparseArray) jj7Var.a).remove(lr0Var.b);
                }
                obj = objPollLast;
            }
        }
        if (obj != null) {
            synchronized (this) {
                ((HashSet) this.a).remove(obj);
            }
        }
        return obj;
    }

    public void z(v64 v64Var) {
        ((HashSet) this.a).add(v64Var);
        if (((v64) this.b) != null) {
            return;
        }
        this.b = v64Var;
        k35 k35VarMo28b = v64Var.b.mo28b();
        v64Var.y = k35VarMo28b;
        r64 r64Var = v64Var.s;
        int i = oze.a;
        k35VarMo28b.getClass();
        r64Var.getClass();
        r64Var.obtainMessage(1, new t64(yi7.b.getAndIncrement(), true, SystemClock.elapsedRealtime(), k35VarMo28b)).sendToTarget();
    }

    public /* synthetic */ nu7(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public /* synthetic */ nu7(Object obj, Object obj2, boolean z) {
        this.b = obj;
        this.a = obj2;
    }

    public nu7(VideoDecoder videoDecoder, VideoCodecInfo videoCodecInfo, xwb xwbVar) {
        this.a = videoDecoder;
        this.b = xwbVar;
        try {
            if (videoDecoder instanceof VideoDecoderFallback) {
                xwbVar.log("VideoDecoderLifecycleLogger", "createDecoder(VideoDecoderFallback), codec: " + videoCodecInfo);
            } else {
                xwbVar.log("VideoDecoderLifecycleLogger", "createDecoder(" + videoDecoder.getImplementationName() + "), codec: " + videoCodecInfo);
            }
        } catch (Throwable th) {
            xwbVar.logException("VideoDecoderLifecycleLogger", "createDecoder failed to read implementation name from " + videoDecoder.getClass().getName() + ", codec: " + videoCodecInfo, th);
        }
    }

    public nu7(il ilVar, Object obj) {
        this.a = obj;
        this.b = ilVar.a;
    }

    public nu7(int i, boolean z) {
        switch (i) {
            case 13:
                this.a = new HashMap();
                this.b = new ArrayList();
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
            default:
                this.a = new HashSet();
                this.b = new jj7(3);
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                this.a = new HashSet();
                break;
        }
    }

    public nu7(dt7 dt7Var) {
        this.a = new ConcurrentHashMap();
        this.b = dt7Var;
    }

    public nu7(Animation animation) {
        this.a = animation;
        this.b = null;
    }

    public nu7(Bundle bundle) {
        this.a = "androidx.media3.session.MediaLibraryService";
        this.b = bundle;
    }
}
