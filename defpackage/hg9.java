package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Process;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.camera.core.ImageCaptureException;
import androidx.profileinstaller.ProfileInstallerInitializer;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import one.me.android.media.service.OneMeDownloadService;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.rlottie.RLottieDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.AudioTrack;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.record.internal.RecordManagerImpl;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final /* synthetic */ class hg9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hg9(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        int i;
        int i2 = 1;
        z = false;
        boolean z = false;
        z = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ig9 ig9Var = (ig9) this.b;
                jg9 jg9Var = (jg9) this.c;
                try {
                    Future future = ig9Var.g;
                    ig9Var.b(future != null ? (mg9) future.get() : null, jg9Var);
                    return;
                } catch (Throwable th) {
                    if (th instanceof ExecutionException) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            jg9Var.onFailed(cause);
                        }
                    } else {
                        jg9Var.onFailed(th);
                    }
                    if (ig9Var.e) {
                        ig9Var.a(jg9Var);
                        ig9Var.d();
                        return;
                    }
                    return;
                }
            case 1:
                ci9 ci9Var = (ci9) this.b;
                synchronized (ci9Var.c) {
                    i = ci9Var.b;
                }
                ((d54) this.c).a(i);
                return;
            case 2:
                ((e54) this.c).a(((di9) this.b).i());
                return;
            case 3:
                i4a i4aVar = (i4a) this.b;
                pl4 pl4Var = (pl4) this.c;
                try {
                    Context context = i4aVar.a;
                    HashMap map = rl4.x0;
                    context.startService(new Intent(context, (Class<?>) OneMeDownloadService.class).setAction("androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD").putExtra("foreground", false).putExtra("download_request", pl4Var).putExtra("stop_reason", 0));
                    return;
                } catch (Throwable th2) {
                    udd.s("OneMeDownloadController", "fail to sendAddDownload", th2);
                    return;
                }
            case 4:
                ((InputMethodManager) ((y7a) this.b).getContext().getSystemService("input_method")).showSoftInput((EditText) this.c, 1);
                return;
            case 5:
                k40 k40Var = (k40) this.b;
                ViewGroup viewGroup = (ViewGroup) ((WeakReference) k40Var.c).get();
                if (viewGroup != null) {
                    viewGroup.removeView((b7e) k40Var.X);
                }
                k40Var.X = null;
                k40Var.Y = null;
                afa afaVar = (afa) ((l7c) this.c).a;
                if (afaVar != null) {
                    afaVar.b();
                    return;
                }
                return;
            case 6:
                zla zlaVar = (zla) this.b;
                PeerConnection.SignalingState signalingState = (PeerConnection.SignalingState) this.c;
                zlaVar.getClass();
                zlaVar.p1 = signalingState == PeerConnection.SignalingState.HAVE_REMOTE_OFFER || signalingState == PeerConnection.SignalingState.HAVE_REMOTE_PRANSWER || signalingState == PeerConnection.SignalingState.STABLE;
                z = signalingState == PeerConnection.SignalingState.STABLE;
                zlaVar.q1 = z;
                if (z) {
                    zlaVar.i("maybeUpdateSenders", new uyf(zlaVar, i2));
                }
                yla ylaVar = zlaVar.d1;
                if (ylaVar != null) {
                    ylaVar.l(zlaVar, signalingState);
                    return;
                }
                return;
            case 7:
                zla zlaVar2 = (zla) this.b;
                zlaVar2.getClass();
                PeerConnection.IceConnectionState iceConnectionState = PeerConnection.IceConnectionState.CONNECTED;
                PeerConnection.IceConnectionState iceConnectionState2 = (PeerConnection.IceConnectionState) this.c;
                if (iceConnectionState2 == iceConnectionState) {
                    zlaVar2.i("maybeUpdateSenders", new uyf(zlaVar2, z ? 1 : 0));
                }
                yla ylaVar2 = zlaVar2.d1;
                if (ylaVar2 != null) {
                    ylaVar2.o(zlaVar2, iceConnectionState2);
                    return;
                }
                return;
            case 8:
                zla zlaVar3 = (zla) this.b;
                if (zlaVar3.d1 != null) {
                    Iterator<AudioTrack> it = ((MediaStream[]) this.c)[0].audioTracks.iterator();
                    while (it.hasNext()) {
                        zlaVar3.d1.f(it.next().id());
                    }
                    return;
                }
                return;
            case 9:
                zla zlaVar4 = (zla) this.b;
                yla ylaVar3 = zlaVar4.d1;
                if (ylaVar3 != null) {
                    ylaVar3.m(zlaVar4, (IceCandidate) this.c);
                    return;
                }
                return;
            case 10:
                zla zlaVar5 = (zla) this.b;
                yla ylaVar4 = zlaVar5.d1;
                if (ylaVar4 != null) {
                    ylaVar4.i(zlaVar5, (IceCandidate[]) this.c);
                    return;
                }
                return;
            case 11:
                zla zlaVar6 = (zla) this.b;
                List list = (List) this.c;
                zlaVar6.getClass();
                try {
                    if (zlaVar6.Z0 == null) {
                        zlaVar6.h1 = list;
                        zlaVar6.t();
                        zlaVar6.z();
                        zlaVar6.G0.post(new ola(zlaVar6, 0));
                        return;
                    }
                    zlaVar6.O0.log("PCRTCClient", zlaVar6.toString() + ": peer connection is already created");
                    return;
                } catch (Exception e) {
                    zlaVar6.a1 = true;
                    zlaVar6.O0.reportException("PCRTCClient", "pc.create", e);
                    throw e;
                }
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k7e k7eVar = (k7e) this.c;
                xoa xoaVar = (xoa) this.b;
                xoaVar.getClass();
                try {
                    xoaVar.b(k7eVar.b, k7eVar.c, k7eVar.o);
                    return;
                } catch (Exception e2) {
                    udd.s("xoa", "onSyncSuccess: exception", e2);
                    ((r4a) xoaVar.h).c(new HandledException(e2), true);
                    return;
                }
            case 13:
                ((d2b) this.b).b((RecyclerView) this.c, 0, 0);
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                try {
                    ((o2b) this.b).g((zb9) this.c);
                    return;
                } catch (Throwable th3) {
                    udd.s("o2b", "updatePresence failure!", th3);
                    return;
                }
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                b3b b3bVar = (b3b) this.b;
                o4e o4eVar = b3bVar.t;
                gt0.i();
                if (((hu1) this.c) == b3bVar.c()) {
                    o4eVar.e();
                    return;
                }
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((a3b) this.b).d((y4e) this.c);
                return;
            case LangUtils.HASH_SEED /* 17 */:
                ((k3b) ((ea6) this.b).b).G0.d((y4e) this.c);
                return;
            case 18:
                try {
                    ((zf9) this.b).getClass();
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
                ((Runnable) this.c).run();
                return;
            case 19:
                xac xacVar = ((s4b) this.b).f;
                xacVar.getClass();
                gt0.i();
                boolean z3 = xacVar.g;
                lr6 lr6Var = (lr6) this.c;
                if (z3) {
                    lr6Var.close();
                    return;
                }
                e07.p("onImageCaptured() must be called before onFinalResult()", xacVar.c.b.isDone());
                xacVar.a();
                fb0 fb0Var = xacVar.a;
                fb0Var.getClass();
                fb0Var.b.execute(new sbc(fb0Var, 28, lr6Var));
                return;
            case 20:
                xac xacVar2 = ((s4b) this.b).f;
                xacVar2.getClass();
                gt0.i();
                if (xacVar2.g) {
                    return;
                }
                fb0 fb0Var2 = xacVar2.a;
                fb0Var2.getClass();
                fb0Var2.b.execute(new aae(fb0Var2, (Bitmap) this.c));
                return;
            case 21:
                xac xacVar3 = ((s4b) this.b).f;
                xacVar3.getClass();
                gt0.i();
                if (xacVar3.g) {
                    return;
                }
                e07.p("onImageCaptured() must be called before onFinalResult()", xacVar3.c.b.isDone());
                xacVar3.a();
                gt0.i();
                fb0 fb0Var3 = xacVar3.a;
                fb0Var3.getClass();
                fb0Var3.b.execute(new sbc(fb0Var3, 27, (ImageCaptureException) this.c));
                return;
            case 22:
                ((ProfileInstallerInitializer) this.b).getClass();
                vab.a(Looper.getMainLooper()).postDelayed(new nm((Context) this.c, 4), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 23:
                xgb xgbVar = (xgb) this.b;
                oo6 oo6Var = xgbVar.G0;
                utc utcVar = (utc) this.c;
                xgbVar.N0 = oo6Var == null ? utcVar : new si5(-9223372036854775807L);
                xgbVar.O0 = utcVar.f();
                if (xgbVar.U0 == -1 && utcVar.f() == -9223372036854775807L) {
                    z2 = true;
                }
                xgbVar.P0 = z2;
                xgbVar.Q0 = z2 ? 7 : 1;
                xgbVar.Z.q(xgbVar.O0, utcVar.c(), xgbVar.P0);
                if (xgbVar.K0) {
                    return;
                }
                xgbVar.l();
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                ygb ygbVar = (ygb) this.b;
                po6 po6Var = ygbVar.H0;
                vtc vtcVar = (vtc) this.c;
                ygbVar.P0 = po6Var == null ? vtcVar : new wc0(-9223372036854775807L);
                ygbVar.Q0 = vtcVar.f();
                if (!ygbVar.W0 && vtcVar.f() == -9223372036854775807L) {
                    z = true;
                }
                ygbVar.R0 = z;
                ygbVar.S0 = z ? 7 : 1;
                if (ygbVar.L0) {
                    ygbVar.Z.v(ygbVar.Q0, vtcVar.c(), ygbVar.R0);
                    return;
                } else {
                    ygbVar.q();
                    return;
                }
            case 25:
                Gson gson = RLottieDrawable.gson;
                RLottieDrawable rLottieDrawable = (RLottieDrawable) this.b;
                rLottieDrawable.getClass();
                Iterator it2 = new ArrayList(rLottieDrawable.I1).iterator();
                while (it2.hasNext()) {
                    ((RLottieDrawable.DrawableLoadListener) it2.next()).onError((Throwable) this.c);
                }
                return;
            case 26:
                n2c n2cVar = (n2c) this.b;
                n2cVar.getClass();
                new yt9(ms9.j((List) this.c), new l2c(n2cVar, z ? 1 : 0)).a();
                return;
            case 27:
                ((RecordManagerImpl) this.b).applyRecordStarted((tf1) this.c);
                return;
            case 28:
                ((Executor) this.b).execute((Runnable) this.c);
                return;
            default:
                ((na0) this.b).y0.accept((f8f) this.c);
                return;
        }
    }
}
