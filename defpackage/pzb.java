package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.net.Uri;
import android.os.Looper;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.media3.transformer.ExportException;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.sdk.gallery.selectalbum.SelectAlbumWidget;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.record.internal.RecordManagerImpl;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.workmanager.SdkCoroutineWorker;

/* loaded from: classes2.dex */
public final /* synthetic */ class pzb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pzb(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        List listS0;
        switch (this.a) {
            case 0:
                ((rzb) this.b).d.Y();
                return;
            case 1:
                RecordManagerImpl.onRecordStarted$lambda$5((RecordManagerImpl) this.b);
                return;
            case 2:
                hx4 hx4Var = (hx4) this.b;
                if (xf4.a.j(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class) != null) {
                    y5c.r(hx4Var);
                    return;
                }
                return;
            case 3:
                ug4 ug4Var = (ug4) ((v2b) this.b).c;
                if (ug4Var.b) {
                    return;
                }
                y5c y5cVar = (y5c) ug4Var.g;
                Objects.toString(y5cVar.F);
                vj4 vj4Var = y5cVar.a0;
                vj4Var.e();
                ct0.A((ch7) vj4Var.k).c(new px4(ug4Var, (y4e) ug4Var.d, (kje) ug4Var.e, 25), y5cVar.e);
                return;
            case 4:
                ((pfc) this.b).a.release();
                return;
            case 5:
                ((sgc) this.b).A();
                return;
            case 6:
                ((pnc) this.b).c();
                return;
            case 7:
                ((cs1) this.b).a();
                return;
            case 8:
                SdkCoroutineWorker.b((SdkCoroutineWorker) this.b);
                return;
            case 9:
                k77[] k77VarArr = SelectAlbumWidget.Y;
                ((SelectAlbumWidget) this.b).m0().k();
                return;
            case 10:
                eyc eycVar = (eyc) this.b;
                eycVar.getClass();
                try {
                    if (eycVar.f.u) {
                        return;
                    }
                    eycVar.f.h();
                    eycVar.c += eycVar.f.w;
                    eycVar.f.o.release();
                    fyc fycVar = eycVar.f;
                    fycVar.m = false;
                    int i = fycVar.n + 1;
                    fycVar.n = i;
                    if (i == fycVar.a.size()) {
                        fyc fycVar2 = eycVar.f;
                        fycVar2.n = 0;
                        fycVar2.s++;
                    }
                    fyc fycVar3 = eycVar.f;
                    gs4 gs4Var = (gs4) fycVar3.a.get(fycVar3.n);
                    fyc fycVar4 = eycVar.f;
                    ys ysVar = fycVar4.d;
                    Looper looperMyLooper = Looper.myLooper();
                    looperMyLooper.getClass();
                    fyc fycVar5 = eycVar.f;
                    fycVar4.o = ysVar.l(gs4Var, looperMyLooper, fycVar5, fycVar5.e);
                    eycVar.f.o.start();
                    return;
                } catch (RuntimeException e) {
                    eycVar.f.d(ExportException.a(e, 1000));
                    return;
                }
            case 11:
                ((k96) this.b).j();
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                bd4 bd4Var = (bd4) this.b;
                synchronized (((ArrayDeque) bd4Var.X)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) bd4Var.b).edit();
                    String str = (String) bd4Var.c;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) bd4Var.X).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append((String) bd4Var.o);
                    }
                    editorEdit.putString(str, sb.toString()).commit();
                }
                return;
            case 13:
                bq0 bq0Var = (bq0) this.b;
                bq0Var.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) bq0Var.e;
                iaf iafVar = sideSheetBehavior.i;
                if (iafVar != null && iafVar.f()) {
                    bq0Var.b(bq0Var.b);
                    return;
                } else {
                    if (sideSheetBehavior.h == 2) {
                        sideSheetBehavior.y(bq0Var.b);
                        return;
                    }
                    return;
                }
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ((mfd) this.b).g();
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                d60 d60Var = (d60) ((nfc) this.b).b;
                d60Var.q = true;
                if (d60Var.g == 2) {
                    d60Var.a();
                    return;
                }
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                v2b v2bVar = (v2b) this.b;
                v2bVar.getClass();
                try {
                    Map mapW = ju7.W((Map) ((AtomicReference) ((r7e) v2bVar.c).getValue()).get());
                    DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream((File) ((s16) v2bVar.b).invoke())));
                    try {
                        dataOutputStream.writeInt(1);
                        dataOutputStream.writeInt(mapW.size());
                        for (Map.Entry entry : mapW.entrySet()) {
                            dataOutputStream.writeUTF((String) entry.getKey());
                            Object value = entry.getValue();
                            if (value instanceof Boolean) {
                                dataOutputStream.writeInt(2);
                                dataOutputStream.writeBoolean(((Boolean) value).booleanValue());
                            } else if (value instanceof Integer) {
                                dataOutputStream.writeInt(3);
                                dataOutputStream.writeInt(((Number) value).intValue());
                            } else if (value instanceof Long) {
                                dataOutputStream.writeInt(4);
                                dataOutputStream.writeLong(((Number) value).longValue());
                            } else if (value instanceof Float) {
                                dataOutputStream.writeInt(5);
                                dataOutputStream.writeFloat(((Number) value).floatValue());
                            } else if (value instanceof Double) {
                                dataOutputStream.writeInt(6);
                                dataOutputStream.writeDouble(((Number) value).doubleValue());
                            } else {
                                if (!(value instanceof String)) {
                                    throw new IllegalArgumentException("Write unknown type of value " + value);
                                }
                                dataOutputStream.writeInt(1);
                                dataOutputStream.writeUTF((String) value);
                            }
                        }
                        urd.l(dataOutputStream, null);
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            urd.l(dataOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception unused) {
                    return;
                }
            case LangUtils.HASH_SEED /* 17 */:
                xw2 xw2Var = (xw2) this.b;
                ((vhd) xw2Var.c).o.i(xw2Var.b);
                return;
            case 18:
                nmd nmdVar = (nmd) this.b;
                Surface surface = nmdVar.z0;
                if (surface != null) {
                    Iterator it2 = nmdVar.a.iterator();
                    while (it2.hasNext()) {
                        ((g45) it2.next()).a.m2(null);
                    }
                }
                SurfaceTexture surfaceTexture = nmdVar.y0;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                nmdVar.y0 = null;
                nmdVar.z0 = null;
                return;
            case 19:
                ((qzd) this.b).b();
                return;
            case 20:
                ((CountDownLatch) this.b).countDown();
                return;
            case 21:
                rp4 rp4Var = (rp4) ((ydc) this.b).o;
                if (rp4Var != null) {
                    Iterator it3 = rp4Var.values().iterator();
                    while (it3.hasNext()) {
                        ((o4e) it3.next()).c();
                    }
                    return;
                }
                return;
            case 22:
                ((xz) this.b).h();
                return;
            case 23:
                p7e p7eVar = (p7e) this.b;
                p7eVar.g(p7eVar);
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                q7e q7eVar = (q7e) this.b;
                e07.o(q7eVar.f, "Need to call openCaptureSession before using this API.");
                s30 s30Var = q7eVar.b;
                synchronized (s30Var.b) {
                    ((LinkedHashSet) s30Var.o).add(q7eVar);
                }
                ((CameraCaptureSession) ((b2b) q7eVar.f.b).b).close();
                q7eVar.c.execute(new pzb(23, q7eVar));
                return;
            case 25:
                u9e u9eVar = (u9e) this.b;
                u9eVar.a(2);
                try {
                    Context context = u9eVar.a;
                    String strB = xs7.B();
                    File file = new File(context.getCacheDir(), strB.equals(context.getPackageName()) ? "tracer" : "tracer-" + Uri.encode(strB.replace(':', '-')));
                    h2g.t(file);
                    File fileN = ng5.N(file, "tags");
                    synchronized (u9eVar.e) {
                        listS0 = o23.s0(u9eVar.e);
                    }
                    jjd.c(fileN, listS0);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 26:
                ((y0c) this.b).d();
                return;
            case 27:
                ybe ybeVar = (ybe) this.b;
                ybeVar.getClass();
                udd.n(ybe.F0, "handleIntent: close and re-create session");
                ((dce) ybeVar.B0.getValue()).i();
                return;
            case 28:
                ((zy9) ((bce) this.b).l.getValue()).g(true);
                return;
            default:
                ((xce) this.b).b(true);
                return;
        }
    }
}
