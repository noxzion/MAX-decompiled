package defpackage;

import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.os.Handler;
import android.view.Surface;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ProcessingException;
import androidx.media3.common.VideoFrameProcessingException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.sessionroom.SessionRoomsManager;
import ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantsDataProviderImpl;
import ru.ok.tamtam.android.widgets.quickcamera.CameraxCameraApiView;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class sbc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sbc(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        aec aecVar;
        switch (this.a) {
            case 0:
                ((vx3) this.b).E((Typeface) this.c);
                return;
            case 1:
                uq7 uq7Var = (uq7) this.b;
                int iH = uq7Var.h();
                for (int i = 0; i < iH; i++) {
                    long jE = uq7Var.e(i);
                    l2b l2bVar = (l2b) uq7Var.i(i);
                    if (jE > 0) {
                        do3 do3VarX = ((ydc) this.c).x();
                        int i2 = l2bVar.b;
                        aec aecVar2 = do3VarX.a;
                        aecVar2.b();
                        th thVar = do3VarX.d;
                        yz5 yz5VarF = thVar.f();
                        yz5VarF.j(1, i2);
                        yz5VarF.j(2, l2bVar.a);
                        yz5VarF.j(3, jE);
                        try {
                            aecVar2.c();
                            try {
                                yz5VarF.n();
                                aecVar2.r();
                                aecVar2.l();
                            } catch (Throwable th) {
                                aecVar2.l();
                                throw th;
                            }
                        } finally {
                            thVar.u(yz5VarF);
                        }
                    }
                }
                return;
            case 2:
                for (Map.Entry entry : ((Map) this.b).entrySet()) {
                    long jLongValue = ((Number) entry.getKey()).longValue();
                    yr8 yr8Var = (yr8) entry.getValue();
                    cw8 cw8VarD = ((nec) this.c).d();
                    aec aecVar3 = cw8VarD.a;
                    aecVar3.b();
                    yv8 yv8Var = cw8VarD.m;
                    yz5 yz5VarF2 = yv8Var.f();
                    cw8VarD.a().getClass();
                    byte[] bArrD = p29.d(yr8Var);
                    if (bArrD == null) {
                        yz5VarF2.W(1);
                    } else {
                        yz5VarF2.k(1, bArrD);
                    }
                    yz5VarF2.j(2, jLongValue);
                    try {
                        aecVar3.c();
                        try {
                            yz5VarF2.n();
                            aecVar3.r();
                            aecVar3.l();
                        } catch (Throwable th2) {
                            aecVar3.l();
                            throw th2;
                        }
                    } finally {
                        yv8Var.u(yz5VarF2);
                    }
                }
                return;
            case 3:
                for (ioa ioaVar : (List) this.b) {
                    oec oecVar = (oec) this.c;
                    dpa dpaVarC = oecVar.c();
                    joa joaVarB = oec.b(oecVar, ioaVar);
                    aecVar = dpaVarC.a;
                    aecVar.b();
                    aecVar.c();
                    try {
                        dpaVarC.b.C(joaVarB);
                        aecVar.r();
                    } finally {
                        aecVar.l();
                    }
                }
                return;
            case 4:
                for (Map.Entry entry2 : ((Map) this.b).entrySet()) {
                    String str = (String) entry2.getKey();
                    long jLongValue2 = ((Number) entry2.getValue()).longValue();
                    dpa dpaVarC2 = ((oec) this.c).c();
                    aecVar = dpaVarC2.a;
                    aecVar.b();
                    yv8 yv8Var2 = dpaVarC2.d;
                    yz5 yz5VarF3 = yv8Var2.f();
                    yz5VarF3.j(1, jLongValue2);
                    yz5VarF3.j(2, 1);
                    if (str == null) {
                        yz5VarF3.W(3);
                    } else {
                        yz5VarF3.f(3, str);
                    }
                    try {
                        aecVar.c();
                        try {
                            yz5VarF3.n();
                            aecVar.r();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    } finally {
                        yv8Var2.u(yz5VarF3);
                    }
                }
                return;
            case 5:
                dhc dhcVar = (dhc) this.b;
                if (dhcVar.j.get()) {
                    return;
                }
                long j = dhcVar.k + 1;
                dhcVar.k = j;
                bhc bhcVar = (bhc) this.c;
                dhcVar.l.put(j, new nwf(j, bhcVar, dhcVar.o));
                jj7 jj7Var = dhcVar.n;
                jj7Var.getClass();
                ((Handler) jj7Var.c).post(new zwf(jj7Var, bhcVar.b, 0));
                dhcVar.f.post(new chc(dhcVar, j, 0));
                return;
            case 6:
                dhc dhcVar2 = (dhc) this.b;
                AtomicBoolean atomicBoolean = dhcVar2.j;
                if (atomicBoolean.get()) {
                    return;
                }
                AtomicReference atomicReference = dhcVar2.b;
                az3 az3Var = (az3) atomicReference.get();
                az3 az3Var2 = (az3) this.c;
                if (az3Var == az3Var2) {
                    return;
                }
                atomicReference.set(az3Var2);
                owf owfVar = dhcVar2.d;
                hxf hxfVar = dhcVar2.c;
                if (az3Var != null) {
                    if (hxfVar == null) {
                        throw new IllegalArgumentException("Illegal 'listener' value: null");
                    }
                    az3Var.c.remove(hxfVar);
                    az3Var.c(owfVar);
                }
                dhcVar2.a();
                if (az3Var2 != null) {
                    az3Var2.a(owfVar);
                    if (hxfVar == null) {
                        throw new IllegalArgumentException("Illegal 'listener' value: null");
                    }
                    az3Var2.c.add(hxfVar);
                    boolean zB = az3Var2.b();
                    az3 az3Var3 = (az3) atomicReference.get();
                    if (atomicBoolean.get() || az3Var3 != az3Var2) {
                        return;
                    }
                    if (zB) {
                        dhcVar2.b();
                        return;
                    } else {
                        dhcVar2.a();
                        return;
                    }
                }
                return;
            case 7:
                km4 km4Var = (km4) this.b;
                if (((AtomicBoolean) km4Var.Z).get()) {
                    return;
                }
                AtomicReference atomicReference2 = (AtomicReference) km4Var.w0;
                az3 az3Var4 = (az3) atomicReference2.get();
                az3 az3Var5 = (az3) this.c;
                if (az3Var4 != az3Var5) {
                    atomicReference2.set(az3Var5);
                    owf owfVar2 = (owf) km4Var.x0;
                    if (az3Var4 != null) {
                        az3Var4.c(owfVar2);
                    }
                    if (az3Var5 != null) {
                        az3Var5.a(owfVar2);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                Throwable th4 = (Throwable) this.c;
                km4 km4Var2 = (km4) this.b;
                Iterator it = ((CopyOnWriteArrayList) km4Var2.a).iterator();
                while (it.hasNext()) {
                    try {
                        ((ihc) it.next()).c(th4);
                    } catch (Throwable th5) {
                        ((xwb) km4Var2.c).reportException("RtcNotificationReceiver", "rtc.notification.handle.notificationerror", th5);
                    }
                }
                return;
            case 9:
                hhc hhcVar = (hhc) this.c;
                km4 km4Var3 = (km4) this.b;
                Iterator it2 = ((CopyOnWriteArrayList) km4Var3.a).iterator();
                while (it2.hasNext()) {
                    try {
                        ((ihc) it2.next()).b(hhcVar);
                    } catch (Throwable th6) {
                        ((xwb) km4Var3.c).reportException("RtcNotificationReceiver", "rtc.notification.handle.notificationreceived", th6);
                    }
                }
                return;
            case 10:
                noc nocVar = (noc) this.b;
                az3 az3Var6 = (az3) this.c;
                nocVar.Y.d(az3Var6);
                if (!nocVar.Z || az3Var6 == null) {
                    return;
                }
                nocVar.Y.e();
                return;
            case 11:
                SessionRoomListenerManagerImpl.sendActualState$lambda$12((SessionRoomListenerManagerImpl) this.b, (SessionRoomsManager.OwnRoomsListener) this.c);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                SessionRoomListenerManagerImpl.onRoomUpdated$lambda$5((SessionRoomListenerManagerImpl) this.b, (mj1) this.c);
                return;
            case 13:
                SessionRoomListenerManagerImpl.onCurrentParticipantActiveRoomChanged$lambda$9((SessionRoomListenerManagerImpl) this.b, (jj1) this.c);
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                SessionRoomListenerManagerImpl.onRoomRemoved$lambda$3((SessionRoomListenerManagerImpl) this.b, (lj1) this.c);
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                SessionRoomListenerManagerImpl.onCurrentParticipantInvitedToRoom$lambda$7((SessionRoomListenerManagerImpl) this.b, (kj1) this.c);
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                SessionRoomParticipantsDataProviderImpl.resolveInternalIdByExternal$lambda$1((u16) this.b, (ParticipantId) this.c);
                return;
            case LangUtils.HASH_SEED /* 17 */:
                ocd ocdVar = (ocd) this.b;
                d dVar = (d) this.c;
                ocdVar.getClass();
                jl7 jl7Var = dVar.D0;
                if (jl7Var != null) {
                    jl7Var.j(false);
                }
                ocdVar.g.stopDeviceAudioShare();
                return;
            case 18:
                e3 e3Var = ((ocd) this.b).f;
                if (e3Var != null) {
                    ((CopyOnWriteArraySet) e3Var.a).remove(new mwf(0L, (u39) this.c));
                    return;
                }
                return;
            case 19:
                mfd mfdVar = (mfd) this.b;
                boolean z = mfdVar.p;
                JSONObject jSONObject = (JSONObject) this.c;
                xwb xwbVar = mfdVar.b;
                if (!z) {
                    xwbVar.log("OKSignaling", "<!> ignoring " + jSONObject.toString());
                    return;
                }
                try {
                    Iterator it3 = mfdVar.k.iterator();
                    while (it3.hasNext()) {
                        ((lfd) it3.next()).k(jSONObject);
                    }
                    return;
                } catch (JSONException e) {
                    xwbVar.reportException("OKSignaling", "signaling.listener.response.notification", e);
                    return;
                }
            case 20:
                ((vhd) ((xw2) this.b).c).o.c((VideoFrameProcessingException) this.c);
                return;
            case 21:
                ((ViewPropertyAnimator) this.b).translationY(0.0f).setDuration(200L).setInterpolator((AccelerateDecelerateInterpolator) ((vkd) this.c).b.getValue()).start();
                return;
            case 22:
                nmd nmdVar = (nmd) this.b;
                SurfaceTexture surfaceTexture = nmdVar.y0;
                Surface surface = nmdVar.z0;
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) this.c;
                Surface surface2 = new Surface(surfaceTexture2);
                nmdVar.y0 = surfaceTexture2;
                nmdVar.z0 = surface2;
                Iterator it4 = nmdVar.a.iterator();
                while (it4.hasNext()) {
                    ((g45) it4.next()).a.m2(surface2);
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 23:
                q4e q4eVar = (q4e) this.b;
                q4eVar.getClass();
                ((rf3) ((AtomicReference) this.c).get()).accept(new za0(q4eVar));
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                y4e y4eVar = (y4e) this.c;
                s4e s4eVar = (s4e) this.b;
                s4eVar.getClass();
                try {
                    s4eVar.a.a(y4eVar);
                    return;
                } catch (ProcessingException e2) {
                    s4eVar.c.accept(e2);
                    return;
                }
            case 25:
                q4e q4eVar2 = (q4e) this.c;
                s4e s4eVar2 = (s4e) this.b;
                s4eVar2.getClass();
                try {
                    s4eVar2.a.c(q4eVar2);
                    return;
                } catch (ProcessingException e3) {
                    s4eVar2.c.accept(e3);
                    return;
                }
            case 26:
                ((z9e) this.b).X.remove((xac) this.c);
                return;
            case 27:
                lv1 lv1Var = ((fb0) this.b).c;
                if (lv1Var == null) {
                    throw new IllegalStateException("One and only one callback is allowed.");
                }
                lv1Var.y((ImageCaptureException) this.c);
                return;
            case 28:
                lv1 lv1Var2 = ((fb0) this.b).c;
                Objects.requireNonNull(lv1Var2);
                lr6 lr6Var = (lr6) this.c;
                Objects.requireNonNull(lr6Var);
                udd.q(lv1.class.getName(), "capture image with success");
                CameraxCameraApiView cameraxCameraApiView = (CameraxCameraApiView) lv1Var2.b;
                try {
                    ByteBuffer byteBufferE = lr6Var.v()[0].E();
                    byte[] bArr = new byte[byteBufferE.capacity()];
                    byteBufferE.rewind();
                    byteBufferE.get(bArr);
                    ju1 ju1Var = cameraxCameraApiView.w0;
                    if (ju1Var != null) {
                        ykb ykbVar = ((vkb) ((gvf) ju1Var).b).o;
                        if (ykbVar == null) {
                            ykbVar = null;
                        }
                        taf.n(ykbVar, ((n3a) ykbVar.w0).b(), null, new wkb(ykbVar, bArr, null), 2);
                    }
                    d8.f(lr6Var, null);
                    return;
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        d8.f(lr6Var, th7);
                        throw th8;
                    }
                }
            default:
                ((qce) this.b).c((lbe) this.c);
                return;
        }
    }
}
