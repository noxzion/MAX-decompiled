package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.camera.core.ProcessingException;
import androidx.camera.video.internal.audio.AudioStream$AudioStreamException;
import androidx.fragment.app.a;
import androidx.fragment.app.b;
import androidx.fragment.app.c;
import com.facebook.soloader.NoBaseApkException;
import com.google.android.gms.tasks.Task;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.deeplink.InvalidDeeplinkNamingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public class mn implements i36, wm0, c6c, g73, lja, hx9, u97, vgd, wq6 {
    public static final int[] o = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public mn(int i) {
        this.a = i;
        switch (i) {
            case 8:
                this.b = new oa2();
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                this.b = "";
                this.c = new ArrayList();
                break;
            case 13:
                this.b = new Object();
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                AtomicReference atomicReference = new AtomicReference();
                this.b = atomicReference;
                AtomicReference atomicReference2 = new AtomicReference();
                this.c = atomicReference2;
                f89 f89Var = new f89();
                atomicReference2.lazySet(f89Var);
                break;
            case 29:
                this.b = new pq3(vhc.e, new hge(whc.j), Integer.valueOf(phc.c0), (Integer) null, 20);
                this.c = new pq3(vhc.a, new hge(whc.g), Integer.valueOf(zhc.t), (Integer) null, 20);
                break;
            default:
                this.b = new Rect();
                this.c = new Rect();
                break;
        }
    }

    public static y64 v(jjd jjdVar) {
        g84 g84Var = new g84();
        g84Var.b = null;
        jjdVar.getClass();
        jjdVar.getClass();
        e06 e06Var = new e06();
        swb.e(true);
        e06Var.b = g84Var;
        e06Var.c = null;
        e06Var.a = false;
        e06Var.o = new HashMap();
        jjdVar.getClass();
        throw null;
    }

    public void A(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.A(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void B(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.B(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void C(a aVar, boolean z) {
        c cVar = (c) this.b;
        Context context = cVar.w.B0;
        a aVar2 = cVar.y;
        if (aVar2 != null) {
            aVar2.g0().o.C(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void D(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.D(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void E(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.E(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void F(a aVar, Bundle bundle, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.F(aVar, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void G(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.G(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void H(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.H(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void I(a aVar, View view, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.I(aVar, view, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                duf dufVar = kx5Var.a;
                c cVar = (c) this.b;
                if (aVar == ((a) dufVar.a)) {
                    mn mnVar = cVar.o;
                    synchronized (((CopyOnWriteArrayList) mnVar.c)) {
                        int size = ((CopyOnWriteArrayList) mnVar.c).size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            }
                            if (((kx5) ((CopyOnWriteArrayList) mnVar.c).get(i)).a == dufVar) {
                                ((CopyOnWriteArrayList) mnVar.c).remove(i);
                                break;
                            }
                            i++;
                        }
                    }
                    o88 o88Var = (o88) dufVar.c;
                    FrameLayout frameLayout = (FrameLayout) dufVar.b;
                    o88Var.getClass();
                    o88.C(view, frameLayout);
                } else {
                    continue;
                }
            }
        }
    }

    public void J(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.J(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public byte[] K(v05 v05Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        try {
            dataOutputStream.writeBytes(v05Var.a);
            dataOutputStream.writeByte(0);
            String str = v05Var.b;
            if (str == null) {
                str = "";
            }
            dataOutputStream.writeBytes(str);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(v05Var.c);
            dataOutputStream.writeLong(v05Var.o);
            dataOutputStream.write(v05Var.X);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public mo4 L(j68 j68Var) {
        j68Var.b.getClass();
        j68Var.b.getClass();
        return mo4.a;
    }

    public b M() {
        im imVar = (im) ((WeakReference) this.c).get();
        a aVar = (a) ((WeakReference) this.b).get();
        return (imVar != null || aVar == null) ? imVar : aVar.c0();
    }

    public w38 N() {
        MediaController.PlaybackInfo playbackInfo = ((v38) this.b).a.getPlaybackInfo();
        if (playbackInfo != null) {
            return new w38(playbackInfo.getPlaybackType(), new m20(new l20(playbackInfo.getAudioAttributes())), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
        }
        return null;
    }

    public cya O() {
        v38 v38Var = (v38) this.b;
        mn6 mn6VarA = v38Var.e.a();
        if (mn6VarA != null) {
            try {
                return mn6VarA.getPlaybackState();
            } catch (RemoteException unused) {
            }
        }
        PlaybackState playbackState = v38Var.a.getPlaybackState();
        if (playbackState != null) {
            return cya.a(playbackState);
        }
        return null;
    }

    public y38 P() {
        return new y38(((v38) this.b).a.getTransportControls());
    }

    public void Q(AttributeSet attributeSet, int i) {
        ProgressBar progressBar = (ProgressBar) this.b;
        ydc ydcVarD = ydc.D(progressBar.getContext(), attributeSet, o, i, 0);
        Drawable drawableZ = ydcVarD.z(0);
        if (drawableZ != null) {
            if (drawableZ instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableZ;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableW = W(animationDrawable.getFrame(i2), true);
                    drawableW.setLevel(10000);
                    animationDrawable2.addFrame(drawableW, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                drawableZ = animationDrawable2;
            }
            progressBar.setIndeterminateDrawable(drawableZ);
        }
        Drawable drawableZ2 = ydcVarD.z(1);
        if (drawableZ2 != null) {
            progressBar.setProgressDrawable(W(drawableZ2, false));
        }
        ydcVarD.E();
    }

    public void R(vt5 vt5Var) {
        int i = vt5Var.b;
        Handler handler = (Handler) this.c;
        fte fteVar = (fte) this.b;
        if (i != 0) {
            handler.post(new ui0(i, 1, fteVar));
        } else {
            handler.post(new q36(fteVar, 2, vt5Var.a));
        }
    }

    public agd S(JSONObject jSONObject, w2d w2dVar) {
        nu7 nu7Var;
        try {
            jSONObject.optBoolean("markerFound");
            jSONObject.optInt("countBefore");
            jSONObject.optInt("countAfter");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("participants");
            if (jSONArrayOptJSONArray != null) {
                nu7Var = ((stf) this.c).G(jSONArrayOptJSONArray, w2dVar);
            } else {
                hw4 hw4Var = hw4.a;
                nu7Var = new nu7(hw4Var, hw4Var);
            }
            return new agd(nu7Var);
        } catch (JSONException e) {
            ((xwb) this.b).logException("ParticipantListChunkParser", "Can't parse participant chunk", e);
            return null;
        }
    }

    public void T(Object obj, String str) {
        ((ArrayList) this.c).add(str + "=" + obj);
    }

    public void U(c58 c58Var) {
        v38 v38Var = (v38) this.b;
        if ((v38Var.a.getFlags() & 4) == 0) {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION, wa7.a(c58Var, MediaDescriptionCompat.CREATOR));
        v38Var.a.sendCommand(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM, bundle, null);
    }

    public ay V() throws IOException {
        File file = (File) this.b;
        if (file.exists()) {
            File file2 = (File) this.c;
            if (file2.exists()) {
                file.delete();
            } else if (!file.renameTo(file2)) {
                String strValueOf = String.valueOf(file);
                String strValueOf2 = String.valueOf(file2);
                new StringBuilder(strValueOf2.length() + strValueOf.length() + 37);
            }
        }
        try {
            return new ay(file, 0);
        } catch (FileNotFoundException e) {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String strValueOf3 = String.valueOf(file);
                StringBuilder sb = new StringBuilder(strValueOf3.length() + 16);
                sb.append("Couldn't create ");
                sb.append(strValueOf3);
                throw new IOException(sb.toString(), e);
            }
            try {
                return new ay(file, 0);
            } catch (FileNotFoundException e2) {
                String strValueOf4 = String.valueOf(file);
                StringBuilder sb2 = new StringBuilder(strValueOf4.length() + 16);
                sb2.append("Couldn't create ");
                sb2.append(strValueOf4);
                throw new IOException(sb2.toString(), e2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable W(Drawable drawable, boolean z) {
        if (drawable instanceof quf) {
            ((ruf) ((quf) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = W(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                    layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                    layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                    layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                    layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                    layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                    layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                    layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                    layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.c) == null) {
                    this.c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 3:
                bx6 bx6Var = (bx6) obj;
                d60 d60Var = (d60) this.c;
                if (!d60Var.i || d60Var.l != ((tx4) this.b)) {
                    bx6Var.a();
                    return;
                }
                boolean z = d60Var.o;
                e60 e60Var = d60Var.e;
                e60 e60Var2 = d60Var.d;
                if (z) {
                    e07.p(null, d60Var.p > 0);
                    if (System.nanoTime() - d60Var.p >= d60Var.f) {
                        e07.p(null, d60Var.o);
                        try {
                            e60Var2.start();
                            e60Var.stop();
                            d60Var.o = false;
                        } catch (AudioStream$AudioStreamException unused) {
                            d60Var.p = System.nanoTime();
                        }
                    }
                }
                if (!d60Var.o) {
                    e60Var = e60Var2;
                }
                if (bx6Var.f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                ByteBuffer byteBuffer = bx6Var.c;
                p80 p80Var = e60Var.read(byteBuffer);
                int i = p80Var.a;
                if (i > 0) {
                    if (d60Var.r) {
                        byte[] bArr = d60Var.s;
                        if (bArr == null || bArr.length < i) {
                            d60Var.s = new byte[i];
                        }
                        int iPosition = byteBuffer.position();
                        byteBuffer.put(d60Var.s, 0, i);
                        byteBuffer.limit(byteBuffer.position()).position(iPosition);
                    }
                    Executor executor = d60Var.j;
                    long j = p80Var.b;
                    if (executor != null && j - d60Var.u >= 200) {
                        d60Var.u = j;
                        f2b f2bVar = d60Var.k;
                        if (d60Var.v == 2) {
                            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
                            double dMax = 0.0d;
                            while (shortBufferAsShortBuffer.hasRemaining()) {
                                dMax = Math.max(dMax, Math.abs((int) shortBufferAsShortBuffer.get()));
                            }
                            d60Var.t = dMax / 32767.0d;
                            if (f2bVar != null) {
                                executor.execute(new c(d60Var, 11, f2bVar));
                            }
                        }
                    }
                    byteBuffer.limit(byteBuffer.position() + i);
                    long micros = TimeUnit.NANOSECONDS.toMicros(j);
                    if (bx6Var.f.get()) {
                        throw new IllegalStateException("The buffer is submitted or canceled.");
                    }
                    e07.k(micros >= 0);
                    bx6Var.g = micros;
                    bx6Var.b();
                } else {
                    bx6Var.a();
                }
                d60Var.c();
                return;
            default:
                q4e q4eVar = (q4e) obj;
                q4eVar.getClass();
                try {
                    ((r4e) ((ez2) this.c).a).c(q4eVar);
                    return;
                } catch (ProcessingException unused2) {
                    return;
                }
        }
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        g73 g73Var = (g73) this.b;
        try {
            ((of3) ((w63) this.c).c).accept(null);
            g73Var.b();
        } catch (Throwable th) {
            ek8.a0(th);
            g73Var.onError(th);
        }
    }

    @Override // defpackage.wm0
    public ch7 c(Uri uri) {
        Uri uri2;
        ydc ydcVar = (ydc) this.c;
        if (ydcVar == null || (uri2 = (Uri) ydcVar.c) == null || !uri2.equals(uri)) {
            ch7 ch7VarC = ((wm0) this.b).c(uri);
            this.c = new ydc(uri, ch7VarC);
            return ch7VarC;
        }
        ch7 ch7Var = (ch7) ((ydc) this.c).o;
        oyb.l(ch7Var);
        return ch7Var;
    }

    @Override // defpackage.xgd
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public void d(xi4 xi4Var) {
        ((g73) this.b).d(xi4Var);
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        switch (this.a) {
            case 3:
                d60 d60Var = (d60) this.c;
                if (d60Var.l == ((tx4) this.b) && !(th instanceof IllegalStateException)) {
                    Executor executor = d60Var.j;
                    f2b f2bVar = d60Var.k;
                    if (executor != null && f2bVar != null) {
                        executor.execute(new c(f2bVar, 8, th));
                        break;
                    }
                }
                break;
            default:
                int i = ((o4e) this.b).f;
                if (i != 2 || !(th instanceof CancellationException)) {
                    hhd.A(i);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.wq6
    public void f() {
        ((hpa) this.b).b((vw) ((l7c) this.c).a, new Exception("onDownloadFailed"));
    }

    @Override // defpackage.u97
    public Object get() {
        Object obj = this.c;
        if (obj != null) {
            return obj;
        }
        Object obj2 = ((r3e) this.b).get();
        this.c = obj2;
        return obj2;
    }

    @Override // defpackage.c6c
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, ild[] ildVarArr) {
        String str = ((Context) this.b).getApplicationInfo().sourceDir;
        if (new File(str).exists()) {
            return false;
        }
        StringBuilder sbM = hr1.m("Base apk does not exist: ", str, ". ");
        ((og0) this.c).B(sbM);
        throw new NoBaseApkException(sbM.toString(), unsatisfiedLinkError);
    }

    @Override // defpackage.xgd
    public boolean isEmpty() {
        return ((f89) ((AtomicReference) this.c).get()) == ((f89) ((AtomicReference) this.b).get());
    }

    @Override // defpackage.lja
    public Object k(Uri uri, tz3 tz3Var) {
        qg5 qg5Var = (qg5) ((lja) this.b).k(uri, tz3Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? qg5Var : (qg5) qg5Var.a(list);
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        boolean zH = task.h();
        Continuation continuation = (Continuation) this.c;
        fb6 fb6Var = (fb6) this.b;
        if (!zH) {
            udd.s(fb6Var.b, "Fetching FCM registration token failed", task.e());
            continuation.resumeWith(null);
            return;
        }
        Object objF = task.f();
        if (objF == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        udd.q(fb6Var.b, "FCM token fetched");
        continuation.resumeWith((String) objF);
    }

    @Override // defpackage.wm0
    public ch7 n(byte[] bArr) {
        byte[] bArr2;
        ydc ydcVar = (ydc) this.c;
        if (ydcVar == null || (bArr2 = (byte[]) ydcVar.b) == null || !Arrays.equals(bArr2, bArr)) {
            ch7 ch7VarN = ((wm0) this.b).n(bArr);
            this.c = new ydc(bArr, ch7VarN);
            return ch7VarN;
        }
        ch7 ch7Var = (ch7) ((ydc) this.c).o;
        oyb.l(ch7Var);
        return ch7Var;
    }

    @Override // defpackage.xgd
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        f89 f89Var = new f89();
        f89Var.a = obj;
        ((f89) ((AtomicReference) this.b).getAndSet(f89Var)).lazySet(f89Var);
        return true;
    }

    @Override // defpackage.g73, defpackage.zhd
    public void onError(Throwable th) {
        try {
            ((of3) ((w63) this.c).c).accept(th);
        } catch (Throwable th2) {
            ek8.a0(th2);
            th = new CompositeException(th, th2);
        }
        ((g73) this.b).onError(th);
    }

    @Override // defpackage.wq6
    public void p(String str) {
        ((hpa) this.b).c((vw) ((l7c) this.c).a, new File(str));
    }

    @Override // defpackage.xgd
    public Object poll() {
        f89 f89Var;
        AtomicReference atomicReference = (AtomicReference) this.c;
        f89 f89Var2 = (f89) atomicReference.get();
        f89 f89Var3 = (f89) f89Var2.get();
        if (f89Var3 != null) {
            Object obj = f89Var3.a;
            f89Var3.a = null;
            atomicReference.lazySet(f89Var3);
            return obj;
        }
        if (f89Var2 == ((f89) ((AtomicReference) this.b).get())) {
            return null;
        }
        do {
            f89Var = (f89) f89Var2.get();
        } while (f89Var == null);
        Object obj2 = f89Var.a;
        f89Var.a = null;
        atomicReference.lazySet(f89Var);
        return obj2;
    }

    public void r(Object obj, String str) {
        ((ArrayList) this.b).add(me4.i(str, "=", String.valueOf(obj)));
    }

    public void s(lq6 lq6Var, kq6 kq6Var, iq6 iq6Var) {
        if (((ArrayList) this.c) == null) {
            this.c = new ArrayList();
        }
        ((ArrayList) this.c).add(kq6Var);
        if (((HashMap) this.b) == null) {
            this.b = new HashMap();
        }
        ((HashMap) this.b).put(lq6Var, iq6Var);
    }

    public void t(c58 c58Var, int i) {
        v38 v38Var = (v38) this.b;
        if ((v38Var.a.getFlags() & 4) == 0) {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION, wa7.a(c58Var, MediaDescriptionCompat.CREATOR));
        bundle.putInt(MediaControllerCompat.COMMAND_ARGUMENT_INDEX, i);
        v38Var.a.sendCommand(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM_AT, bundle, null);
    }

    public String toString() {
        switch (this.a) {
            case 25:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case 28:
                String string = "[ ";
                if (((nld) this.b) != null) {
                    for (int i2 = 0; i2 < 9; i2++) {
                        StringBuilder sbL = hr1.l(string);
                        sbL.append(((nld) this.b).w0[i2]);
                        sbL.append(" ");
                        string = sbL.toString();
                    }
                }
                StringBuilder sbN = me4.n(string, "] ");
                sbN.append((nld) this.b);
                return sbN.toString();
            default:
                return super.toString();
        }
    }

    public Uri u() {
        if (!p0e.Q((String) this.b, ":", false)) {
            throw new InvalidDeeplinkNamingException((String) this.b);
        }
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append('?');
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append('&');
        }
        sb.deleteCharAt(h0e.V(sb));
        return am7.d(sb.toString(), "max", null);
    }

    public void w(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.w(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void x(a aVar, boolean z) {
        c cVar = (c) this.b;
        Context context = cVar.w.B0;
        a aVar2 = cVar.y;
        if (aVar2 != null) {
            aVar2.g0().o.x(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void y(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.y(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public void z(a aVar, boolean z) {
        a aVar2 = ((c) this.b).y;
        if (aVar2 != null) {
            aVar2.g0().o.z(aVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (it.hasNext()) {
            kx5 kx5Var = (kx5) it.next();
            if (!z || kx5Var.b) {
                kx5Var.a.getClass();
            }
        }
    }

    public /* synthetic */ mn(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ mn(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ mn(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ mn(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ mn(Object obj) {
        this.a = 25;
        a24.o(obj);
        this.c = obj;
        this.b = new ArrayList();
    }

    public mn(a aVar) {
        this.a = 11;
        this.b = new WeakReference(aVar);
        this.c = new WeakReference(null);
    }

    public mn(c cVar) {
        this.a = 17;
        this.b = cVar;
        this.c = new CopyOnWriteArrayList();
    }

    public mn(im imVar) {
        this.a = 11;
        this.c = new WeakReference(imVar);
        this.b = new WeakReference(null);
    }

    public mn(v3b v3bVar) {
        this.a = 28;
        this.c = v3bVar;
    }

    public mn(File file) {
        this.a = 2;
        this.b = file;
        this.c = new File(String.valueOf(file.getPath()).concat(".bak"));
    }

    public mn(Context context, Object obj, LinkedHashSet linkedHashSet) {
        ku1 ku1Var;
        lu1 lu1Var;
        this.a = 7;
        j06 j06Var = new j06();
        this.b = new HashMap();
        this.c = j06Var;
        if (obj instanceof ku1) {
            ku1Var = (ku1) obj;
        } else {
            xs7.z();
            if (Build.VERSION.SDK_INT >= 30) {
                lu1Var = new mu1(context, null);
            } else {
                lu1Var = new lu1(context, null);
            }
            ku1Var = new ku1(lu1Var);
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((HashMap) this.b).put(str, new h4e(context, str, ku1Var, (oq1) this.c));
        }
    }

    public mn(Context context, uc8 uc8Var) {
        this.a = 22;
        if (uc8Var != null) {
            this.c = Collections.synchronizedSet(new HashSet());
            this.b = new v38(context, uc8Var);
            return;
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }
}
