package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.LogPrinter;
import android.util.Pair;
import android.view.Surface;
import android.view.View;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.inject.Provider;
import org.webrtc.CapturerObserver;
import org.webrtc.VideoFrame;

/* loaded from: classes.dex */
public final class w4g implements mp, yk, m96, n96, Provider, yx4, i36, CapturerObserver, i28 {
    public static w4g X;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object o;

    public /* synthetic */ w4g(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    public static Object[] c(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        LogPrinter logPrinter = dc6.A0;
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        Object[] objArr2 = (Object[]) Array.newInstance(componentType, iMax + 1);
        for (int i2 = 0; i2 < length; i2++) {
            objArr2[iArr[i2]] = objArr[i2];
        }
        return objArr2;
    }

    public static final SharedPreferences y(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    public static final void z(Context context) throws q4g {
        SharedPreferences sharedPreferencesY = y(context);
        if (sharedPreferencesY.edit().putLong("app_set_id_last_used_time", System.currentTimeMillis()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        if (strValueOf.length() != 0) {
            "Failed to store app set ID last used time for App ".concat(strValueOf);
        }
        throw new q4g("Failed to store the app set ID last used time.");
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        ((e3b) this.o).e = null;
    }

    @Override // defpackage.i28
    public void b(long j, int i, int i2, int i3) throws MediaCodec.CryptoException {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.i28
    public void d(int i, long j) {
        ((MediaCodec) this.b).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        ((e3b) this.o).e = null;
        List list = (List) this.b;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((fu1) this.c).s((ps1) it.next());
        }
        list.clear();
    }

    @Override // defpackage.i28
    public int f() {
        return ((MediaCodec) this.b).dequeueInputBuffer(0L);
    }

    @Override // defpackage.i28
    public void flush() {
        ((MediaCodec) this.b).flush();
    }

    @Override // defpackage.i28
    public int g(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            MediaCodec mediaCodec = (MediaCodec) this.b;
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && mze.a < 21) {
                this.o = mediaCodec.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new ew3((Context) ((Provider) this.b).get(), (eye) ((Provider) this.c).get(), (eye) ((Provider) this.o).get());
    }

    @Override // defpackage.yk
    public h67 getFailParser() {
        return (h67) this.o;
    }

    @Override // defpackage.i28
    public ByteBuffer getInputBuffer(int i) {
        return mze.a >= 21 ? ((MediaCodec) this.b).getInputBuffer(i) : ((ByteBuffer[]) this.c)[i];
    }

    @Override // defpackage.yk
    public h67 getOkParser() {
        return (h67) this.c;
    }

    @Override // defpackage.i28
    public ByteBuffer getOutputBuffer(int i) {
        return mze.a >= 21 ? ((MediaCodec) this.b).getOutputBuffer(i) : ((ByteBuffer[]) this.o)[i];
    }

    @Override // defpackage.i28
    public MediaFormat getOutputFormat() {
        return ((MediaCodec) this.b).getOutputFormat();
    }

    @Override // defpackage.fl
    public int getPriority() {
        return ((fl) this.b).getPriority();
    }

    @Override // defpackage.fl
    public kl getScope() {
        return ((fl) this.b).getScope();
    }

    @Override // defpackage.fl
    public Uri getUri() {
        return ((fl) this.b).getUri();
    }

    @Override // defpackage.i28
    public void h(int i) {
        ((MediaCodec) this.b).setVideoScalingMode(i);
    }

    @Override // defpackage.m96
    public synchronized void i() {
        ((ope) this.c).i();
    }

    @Override // defpackage.i28
    public void j(Surface surface) {
        ((MediaCodec) this.b).setOutputSurface(surface);
    }

    @Override // defpackage.m96
    public void k(p96 p96Var) {
        ((ew0) this.o).v(new my1(this, 0, p96Var));
    }

    @Override // defpackage.i28
    public void l(int i, nw3 nw3Var, long j) throws MediaCodec.CryptoException {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, (MediaCodec.CryptoInfo) nw3Var.i, j, 0);
    }

    @Override // defpackage.n96
    public synchronized void m() {
        ((ope) this.c).S();
    }

    @Override // defpackage.i28
    public void n(i38 i38Var, Handler handler) {
        ((MediaCodec) this.b).setOnFrameRenderedListener(new bx(this, i38Var, 2), handler);
    }

    @Override // defpackage.yx4
    public boolean o(int i) {
        return ((yx4) this.b).o(i) && t(i) != null;
    }

    @Override // org.webrtc.CapturerObserver
    public void onCapturerStarted(boolean z) {
        if (z) {
            ((gx0) ((ygd) this.c).a).Z0.log("OKRTCCall", "Screen capture has started, fast=true");
        }
    }

    @Override // org.webrtc.CapturerObserver
    public void onCapturerStopped() {
        ((ygd) this.c).e(true);
    }

    @Override // org.webrtc.CapturerObserver
    public void onFrameCaptured(VideoFrame videoFrame) {
        if (videoFrame != null) {
            ((ufc) this.b).getClass();
        } else {
            videoFrame = null;
        }
        CapturerObserver capturerObserver = (CapturerObserver) this.o;
        if (capturerObserver != null) {
            capturerObserver.onFrameCaptured(videoFrame);
        }
    }

    @Override // defpackage.m96
    public synchronized void p() {
        ((ope) this.c).p();
        ew0 ew0Var = (ew0) this.o;
        o96 o96Var = (o96) this.b;
        Objects.requireNonNull(o96Var);
        ew0Var.v(new ny1(o96Var, 0));
    }

    public void q(e8c e8cVar, p96 p96Var) throws VideoFrameProcessingException, GlUtil$GlException {
        w4g w4gVar = this;
        e8c e8cVar2 = e8cVar;
        if (((k96) w4gVar.o) == null) {
            try {
                k96 k96Var = new k96((Context) w4gVar.b, "shaders/vertex_shader_transformation_es2.glsl", "shaders/fragment_shader_alpha_scale_es2.glsl");
                w4gVar.o = k96Var;
                k96Var.n(new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f});
                ((k96) w4gVar.o).p("uTexTransformationMatrix", gt0.k());
            } catch (IOException e) {
                throw new VideoFrameProcessingException(e);
            }
        }
        int i = p96Var.b;
        int i2 = p96Var.c;
        int i3 = p96Var.d;
        gt0.t(i, i2, i3);
        gjd gjdVar = new gjd(i2, i3);
        hi2 hi2Var = (hi2) w4gVar.c;
        hi2Var.j = gjdVar;
        gt0.j();
        k96 k96Var2 = (k96) w4gVar.o;
        k96Var2.getClass();
        k96Var2.w();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        gt0.g();
        int i5 = e8cVar2.o - 1;
        while (i5 >= 0) {
            hc4 hc4Var = (hc4) e8cVar2.get(i5);
            k96 k96Var3 = (k96) w4gVar.o;
            k96Var3.getClass();
            p96 p96Var2 = hc4Var.b;
            k96Var3.u(p96Var2.a, 0, "uTexSampler");
            gjd gjdVar2 = new gjd(p96Var2.c, p96Var2.d);
            float[] fArr = (float[]) hi2Var.b;
            Matrix.setIdentityM(fArr, 0);
            float[] fArr2 = (float[]) hi2Var.a;
            Matrix.setIdentityM(fArr2, 0);
            float[] fArr3 = (float[]) hi2Var.e;
            Matrix.setIdentityM(fArr3, 0);
            float[] fArr4 = (float[]) hi2Var.c;
            Matrix.setIdentityM(fArr4, 0);
            float[] fArr5 = (float[]) hi2Var.d;
            Matrix.setIdentityM(fArr5, 0);
            Matrix.setIdentityM((float[]) hi2Var.f, 0);
            float[] fArr6 = (float[]) hi2Var.g;
            Matrix.setIdentityM(fArr6, 0);
            float[] fArr7 = (float[]) hi2Var.h;
            Matrix.setIdentityM(fArr7, 0);
            float[] fArr8 = (float[]) hi2Var.i;
            Matrix.setIdentityM(fArr8, 0);
            jj7 jj7Var = hc4Var.d;
            Pair pair = (Pair) jj7Var.a;
            int i6 = i5;
            Matrix.translateM(fArr2, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            oyb.l((gjd) hi2Var.j);
            float f = gjdVar2.a;
            gjd gjdVar3 = (gjd) hi2Var.j;
            float f2 = gjdVar2.b;
            Matrix.scaleM(fArr, 0, f / gjdVar3.a, f2 / gjdVar3.b, 1.0f);
            Pair pair2 = (Pair) jj7Var.c;
            Matrix.scaleM(fArr4, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            Matrix.invertM(fArr5, 0, fArr4, 0);
            Pair pair3 = (Pair) jj7Var.b;
            Matrix.translateM(fArr3, 0, ((Float) pair3.first).floatValue() * (-1.0f), ((Float) pair3.second).floatValue() * (-1.0f), 0.0f);
            Matrix.rotateM((float[]) hi2Var.f, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            Matrix.scaleM(fArr6, 0, f2 / f, 1.0f, 1.0f);
            Matrix.invertM(fArr7, 0, fArr6, 0);
            float[] fArr9 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr9, 0, fArr9, 0, (float[]) hi2Var.a, 0);
            float[] fArr10 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, (float[]) hi2Var.b, 0);
            float[] fArr11 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr11, 0, fArr11, 0, (float[]) hi2Var.c, 0);
            float[] fArr12 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr12, 0, fArr12, 0, (float[]) hi2Var.e, 0);
            float[] fArr13 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr13, 0, fArr13, 0, (float[]) hi2Var.d, 0);
            float[] fArr14 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr14, 0, fArr14, 0, (float[]) hi2Var.g, 0);
            float[] fArr15 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr15, 0, fArr15, 0, (float[]) hi2Var.f, 0);
            float[] fArr16 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr16, 0, fArr16, 0, (float[]) hi2Var.h, 0);
            float[] fArr17 = (float[]) hi2Var.i;
            Matrix.multiplyMM(fArr17, 0, fArr17, 0, (float[]) hi2Var.c, 0);
            k96Var3.p("uTransformationMatrix", fArr8);
            k96Var3.o("uAlphaScale", 1.0f);
            k96Var3.h();
            GLES20.glDrawArrays(5, 0, 4);
            gt0.g();
            e8cVar2 = e8cVar;
            i5 = i6 - 1;
            i4 = 3042;
            w4gVar = this;
        }
        GLES20.glDisable(i4);
        gt0.g();
    }

    @Override // defpackage.yx4
    public zx4 r(int i) {
        return t(i);
    }

    @Override // defpackage.i28
    public void release() {
        this.c = null;
        this.o = null;
        ((MediaCodec) this.b).release();
    }

    @Override // defpackage.i28
    public void releaseOutputBuffer(int i, boolean z) {
        ((MediaCodec) this.b).releaseOutputBuffer(i, z);
    }

    @Override // defpackage.n96
    public synchronized void s(p96 p96Var, long j) {
        ((ope) this.c).Q(p96Var, j);
    }

    @Override // defpackage.i28
    public void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // defpackage.fl
    public boolean shouldGzip() {
        return ((fl) this.b).shouldGzip();
    }

    @Override // defpackage.fl
    public boolean shouldPost() {
        return ((fl) this.b).shouldPost();
    }

    public zx4 t(int i) {
        HashMap map = (HashMap) this.o;
        if (map.containsKey(Integer.valueOf(i))) {
            return (zx4) map.get(Integer.valueOf(i));
        }
        yx4 yx4Var = (yx4) this.b;
        f90 f90VarE = null;
        if (yx4Var.o(i)) {
            zx4 zx4VarR = yx4Var.r(i);
            if (zx4VarR != null) {
                ArrayList arrayList = new ArrayList();
                for (g90 g90Var : zx4VarR.d()) {
                    if (cr4.a(g90Var, (zq4) this.c)) {
                        arrayList.add(g90Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    f90VarE = f90.e(zx4VarR.a(), zx4VarR.b(), zx4VarR.c(), arrayList);
                }
            }
            map.put(Integer.valueOf(i), f90VarE);
        }
        return f90VarE;
    }

    public String toString() {
        switch (this.a) {
            case 10:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                nu7 nu7Var = (nu7) ((nu7) this.c).b;
                String str = "";
                while (nu7Var != null) {
                    Object obj = nu7Var.a;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    nu7Var = (nu7) nu7Var.b;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public uaf u(xy2 xy2Var, String str) {
        boolean zIsInstance;
        uaf uafVarA;
        alc alcVar;
        pc7 pc7Var;
        bbf bbfVar = (bbf) this.b;
        uaf uafVar = (uaf) bbfVar.a.get(str);
        Map map = xy2.b;
        Class clsP = xy2Var.a;
        Integer num = (Integer) map.get(clsP);
        if (num != null) {
            zIsInstance = ete.N(num.intValue(), uafVar);
        } else {
            if (clsP.isPrimitive()) {
                clsP = mt0.p(m7c.a(clsP));
            }
            zIsInstance = clsP.isInstance(uafVar);
        }
        zaf zafVar = (zaf) this.c;
        if (!zIsInstance) {
            pb9 pb9Var = new pb9((hw3) this.o);
            pb9Var.a(dr9.X, str);
            try {
                try {
                    uafVarA = zafVar.c(xy2Var, pb9Var);
                } catch (AbstractMethodError unused) {
                    uafVarA = zafVar.b(xy2Var.a(), pb9Var);
                }
            } catch (AbstractMethodError unused2) {
                uafVarA = zafVar.a(xy2Var.a());
            }
            uaf uafVar2 = (uaf) bbfVar.a.put(str, uafVarA);
            if (uafVar2 != null) {
                uafVar2.b();
            }
            return uafVarA;
        }
        if ((zafVar instanceof alc) && (pc7Var = (alcVar = (alc) zafVar).d) != null) {
            mm mmVar = alcVar.e;
            ukc ukcVar = (ukc) uafVar.c("androidx.lifecycle.savedstate.vm.tag");
            if (ukcVar != null && !ukcVar.c) {
                ukcVar.a(mmVar, pc7Var);
                ob7 ob7Var = pc7Var.d;
                if (ob7Var == ob7.b || ob7Var.a(ob7.o)) {
                    mmVar.g();
                } else {
                    pc7Var.a(new z84(pc7Var, 3, mmVar));
                }
            }
        }
        return uafVar;
    }

    public boolean v(int i, ff3 ff3Var, ghb ghbVar) {
        int[] iArr = ff3Var.p0;
        int i2 = iArr[0];
        sj0 sj0Var = (sj0) this.c;
        sj0Var.b = i2;
        sj0Var.d = iArr[1];
        sj0Var.e = ff3Var.q();
        sj0Var.f = ff3Var.k();
        sj0Var.k = false;
        sj0Var.j = i;
        boolean z = sj0Var.b == 3;
        boolean z2 = sj0Var.d == 3;
        boolean z3 = z && ff3Var.W > 0.0f;
        boolean z4 = z2 && ff3Var.W > 0.0f;
        int[] iArr2 = ff3Var.t;
        if (z3 && iArr2[0] == 4) {
            sj0Var.b = 1;
        }
        if (z4 && iArr2[1] == 4) {
            sj0Var.d = 1;
        }
        ghbVar.c(ff3Var, sj0Var);
        ff3Var.O(sj0Var.g);
        ff3Var.L(sj0Var.h);
        ff3Var.E = sj0Var.c;
        ff3Var.I(sj0Var.i);
        sj0Var.j = 0;
        return sj0Var.k;
    }

    public void w(gf3 gf3Var, int i, int i2, int i3) {
        int i4 = gf3Var.b0;
        int i5 = gf3Var.c0;
        gf3Var.b0 = 0;
        gf3Var.c0 = 0;
        gf3Var.O(i2);
        gf3Var.L(i3);
        if (i4 < 0) {
            gf3Var.b0 = 0;
        } else {
            gf3Var.b0 = i4;
        }
        if (i5 < 0) {
            gf3Var.c0 = 0;
        } else {
            gf3Var.c0 = i5;
        }
        gf3 gf3Var2 = (gf3) this.o;
        gf3Var2.t0 = i;
        gf3Var2.U();
    }

    @Override // defpackage.fl
    public boolean willWriteParams() {
        return ((fl) this.b).willWriteParams();
    }

    @Override // defpackage.fl
    public boolean willWriteSupplyParams() {
        return ((fl) this.b).willWriteSupplyParams();
    }

    @Override // defpackage.fl
    public void writeParams(t67 t67Var) {
        ((fl) this.b).writeParams(t67Var);
    }

    @Override // defpackage.fl
    public void writeSupplyParams(t67 t67Var) {
        ((fl) this.b).writeSupplyParams(t67Var);
    }

    public void x(gf3 gf3Var) {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        int size = gf3Var.q0.size();
        for (int i = 0; i < size; i++) {
            ff3 ff3Var = (ff3) gf3Var.q0.get(i);
            int[] iArr = ff3Var.p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(ff3Var);
            }
        }
        gf3Var.s0.a = true;
    }

    public w4g(int i) {
        this.a = i;
        switch (i) {
            case 18:
                this.b = Collections.emptyList();
                this.c = Collections.emptyList();
                break;
            default:
                this.b = new afc();
                this.c = new ygd();
                this.o = new afc();
                break;
        }
    }

    public w4g(xwb xwbVar, axb axbVar) {
        this.a = 3;
        this.b = xwbVar;
        this.c = axbVar;
        this.o = new n83();
    }

    public w4g(ufc ufcVar, ygd ygdVar) {
        this.a = 13;
        this.b = ufcVar;
        this.c = ygdVar;
    }

    public w4g(Context context, int i) {
        this.a = i;
        switch (i) {
            case 6:
                this.b = context;
                this.c = new hi2();
                break;
            default:
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                this.c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                this.o = Executors.newSingleThreadExecutor();
                this.b = context;
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new lde(19, this), 0L, 86400L, TimeUnit.SECONDS);
                break;
        }
    }

    public w4g(Context context, String str) {
        this.a = 16;
        this.b = context;
        this.c = str;
        this.o = new r7e(new ke(12, this));
    }

    public w4g(ea6 ea6Var) {
        this.a = 5;
        gf6 gf6Var = a06.g;
        ns7 ns7Var = n06.d;
        this.b = ea6Var;
        this.c = gf6Var;
        this.o = ns7Var;
    }

    public w4g(fl flVar, h67 h67Var) {
        this.a = 1;
        oa2 oa2Var = oa2.a;
        this.b = flVar;
        this.c = h67Var;
        this.o = oa2Var;
    }

    public w4g(yx4 yx4Var, zq4 zq4Var) {
        this.a = 7;
        this.o = new HashMap();
        this.b = yx4Var;
        this.c = zq4Var;
    }

    public w4g(sv7 sv7Var, View view) {
        Object tv7Var;
        this.a = 9;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            tv7Var = new vv7();
        } else {
            tv7Var = i >= 33 ? new tv7() : null;
        }
        this.b = tv7Var;
        this.c = sv7Var;
        this.o = view;
    }

    public w4g(h96 h96Var, o96 o96Var, o96 o96Var2, ew0 ew0Var) {
        this.a = 4;
        this.b = o96Var;
        this.c = new ope(h96Var, o96Var2, ew0Var);
        this.o = ew0Var;
    }

    public w4g(gf3 gf3Var) {
        this.a = 2;
        this.b = new ArrayList();
        this.c = new sj0(0);
        this.o = gf3Var;
    }

    public w4g(MediaCodec mediaCodec) {
        this.a = 15;
        this.b = mediaCodec;
        if (mze.a < 21) {
            this.c = mediaCodec.getInputBuffers();
            this.o = mediaCodec.getOutputBuffers();
        }
    }

    public w4g(e3b e3bVar, ArrayList arrayList, fu1 fu1Var) {
        this.a = 12;
        this.o = e3bVar;
        this.b = arrayList;
        this.c = fu1Var;
    }

    public w4g(String str) {
        this.a = 10;
        nu7 nu7Var = new nu7();
        this.c = nu7Var;
        this.o = nu7Var;
        this.b = str;
    }

    public w4g(Object[] objArr, Object[] objArr2) {
        this.a = 8;
        int length = objArr.length;
        int[] iArr = new int[length];
        HashMap map = new HashMap();
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Integer numValueOf = (Integer) map.get(obj);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(map.size());
                map.put(obj, numValueOf);
            }
            iArr[i] = numValueOf.intValue();
        }
        this.b = iArr;
        this.c = c(objArr, iArr);
        this.o = c(objArr2, iArr);
    }
}
