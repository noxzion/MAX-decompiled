package defpackage;

import android.content.Context;
import android.media.MediaRecorder;
import android.os.Build;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class n50 implements u4c, MediaRecorder.OnInfoListener {
    public MediaRecorder X;
    public q4c Y;
    public volatile String Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;

    public n50(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        r7e r7eVarD = xuf.a.getAccessor().d(xzc.class);
        this.a = t97Var;
        this.b = r7eVarD;
        this.c = t97Var2;
        this.o = t97Var3;
    }

    @Override // defpackage.u4c
    public final int a() {
        MediaRecorder mediaRecorder = this.X;
        if (mediaRecorder == null) {
            return 0;
        }
        try {
            return mediaRecorder.getMaxAmplitude();
        } catch (RuntimeException e) {
            udd.s(n50.class.getName(), "Can't getRecorderAmplitude illegal state", e);
            return 0;
        }
    }

    @Override // defpackage.u4c
    public final boolean b() {
        return this.X != null;
    }

    public final boolean c(int i, int i2, Integer num, String str) throws IllegalStateException, IOException, IllegalArgumentException {
        try {
            MediaRecorder mediaRecorderJ = Build.VERSION.SDK_INT >= 31 ? p20.j((Context) this.a.getValue()) : new MediaRecorder();
            this.X = mediaRecorderJ;
            mediaRecorderJ.setAudioSource(1);
            mediaRecorderJ.setOutputFormat(6);
            mediaRecorderJ.setAudioEncoder(i);
            mediaRecorderJ.setOnInfoListener(this);
            vqc vqcVar = (vqc) ((xzc) this.b.getValue());
            vqcVar.getClass();
            mediaRecorderJ.setMaxDuration(((int) vqcVar.o(PmsKey.f58maxaudiolength, 3600)) * 1000);
            mediaRecorderJ.setAudioSamplingRate(i2);
            if (num != null) {
                mediaRecorderJ.setAudioEncodingBitRate(num.intValue());
            }
            mediaRecorderJ.setAudioChannels(1);
            mediaRecorderJ.setOutputFile(str);
            mediaRecorderJ.prepare();
            mediaRecorderJ.start();
            return true;
        } catch (RuntimeException e) {
            String name = n50.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var == null || !fn6Var.c()) {
                return false;
            }
            fn6Var.d(tn7.w0, name, e.getMessage() + " encoder: " + i, null);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d A[PHI: r0
  0x001d: PHI (r0v4 android.media.MediaRecorder) = (r0v3 android.media.MediaRecorder), (r0v5 android.media.MediaRecorder) binds: [B:13:0x001b, B:22:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.u4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r4 = this;
            android.media.MediaRecorder r0 = r4.X
            if (r0 == 0) goto L32
            r1 = 0
            if (r0 == 0) goto L2d
            r0.stop()     // Catch: java.lang.Throwable -> Lb java.lang.RuntimeException -> Ld
            goto L2d
        Lb:
            r0 = move-exception
            goto L23
        Ld:
            r0 = move-exception
            java.lang.Class<n50> r2 = defpackage.n50.class
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> Lb
            java.lang.String r3 = "Can't stopRecordAudio"
            defpackage.udd.s(r2, r3, r0)     // Catch: java.lang.Throwable -> Lb
            android.media.MediaRecorder r0 = r4.X
            if (r0 == 0) goto L20
        L1d:
            r0.release()
        L20:
            r4.X = r1
            goto L32
        L23:
            android.media.MediaRecorder r2 = r4.X
            if (r2 == 0) goto L2a
            r2.release()
        L2a:
            r4.X = r1
            throw r0
        L2d:
            android.media.MediaRecorder r0 = r4.X
            if (r0 == 0) goto L20
            goto L1d
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n50.d():void");
    }

    @Override // defpackage.u4c
    public final void e() throws IllegalStateException {
        MediaRecorder mediaRecorder = this.X;
        if (mediaRecorder != null) {
            mediaRecorder.resume();
        }
    }

    @Override // defpackage.u4c
    public final Object f(long j, Continuation continuation) throws IllegalStateException, IOException, IllegalArgumentException {
        String absolutePath = ((mg5) ((bf5) this.o.getValue())).d(j).getAbsolutePath();
        jue jueVar = jue.a;
        if (absolutePath == null) {
            udd.q(n50.class.getName(), "Couldn't create a file for the audio message");
            return jueVar;
        }
        this.Z = absolutePath;
        if (!c(3, 90000, new Integer(60000), absolutePath) && !c(3, 45000, new Integer(30000), absolutePath) && !c(3, 16000, null, absolutePath)) {
            c(0, 16000, null, absolutePath);
        }
        return jueVar;
    }

    @Override // defpackage.u4c
    public final Object g(t4c t4cVar, Continuation continuation) {
        String str;
        if (!(t4cVar instanceof r4c) || (str = this.Z) == null) {
            return null;
        }
        r4c r4cVar = (r4c) t4cVar;
        return new l40(str, r4cVar.a, r4cVar.b);
    }

    @Override // defpackage.u4c
    public final void h() throws IllegalStateException {
        MediaRecorder mediaRecorder = this.X;
        if (mediaRecorder != null) {
            mediaRecorder.pause();
        }
    }

    @Override // defpackage.u4c
    public final boolean i() {
        return ((qna) this.c.getValue()).b(qna.h);
    }

    @Override // defpackage.u4c
    public final void j(y3c y3cVar) {
        this.Y = y3cVar;
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public final void onInfo(MediaRecorder mediaRecorder, int i, int i2) {
        q4c q4cVar;
        if ((i == 800 || i == 801) && (q4cVar = this.Y) != null) {
            y3c y3cVar = (y3c) q4cVar;
            hge hgeVar = new hge(z9a.f);
            h3c h3cVar = y3cVar.c;
            h3cVar.getClass();
            taf.o(h3cVar.b, new e3c(hgeVar));
            y3cVar.A0.m(null, new o3c(3, false, false));
            o60 o60Var = (o60) y3cVar.z0.getValue();
            if (o60Var != null) {
                o60Var.a();
            }
            y3cVar.B();
        }
    }
}
