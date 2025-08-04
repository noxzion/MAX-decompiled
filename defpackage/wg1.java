package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.RemoteException;
import android.util.Pair;
import android.widget.Toast;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.folders.list.FoldersListScreen;
import org.webrtc.EncodedImage;
import org.webrtc.JniCommon;
import org.webrtc.Size;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class wg1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ wg1(ds5 ds5Var, int i, int i2, ArrayList arrayList) {
        this.a = 9;
        this.c = ds5Var;
        this.b = i2;
        this.o = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p2d p2dVar;
        int i = this.b;
        Object obj = this.o;
        Object obj2 = this.c;
        switch (this.a) {
            case 0:
                i7c i7cVar = (i7c) obj2;
                if (i7cVar.a) {
                    CallScreen.l0((CallScreen) obj, i, "submitList");
                    i7cVar.a = false;
                    break;
                }
                break;
            case 1:
                ((ps1) obj2).c(i, (bqc) obj);
                break;
            case 2:
                ((ps1) obj2).b(i, (ws1) obj);
                break;
            case 3:
                Object obj3 = ((gvf) obj).b;
                c83 c83Var = (c83) obj2;
                String str = (String) c83Var.a.get(Integer.valueOf(i));
                if (str != null) {
                    k8 k8Var = (k8) c83Var.e.get(str);
                    if ((k8Var != null ? k8Var.a : null) != null) {
                        i8 i8Var = k8Var.a;
                        if (c83Var.d.remove(str)) {
                            i8Var.w(obj3);
                            break;
                        }
                    } else {
                        c83Var.g.remove(str);
                        c83Var.f.put(str, obj3);
                        break;
                    }
                }
                break;
            case 4:
                ((c83) obj2).a(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 5:
                r24 r24Var = (r24) obj2;
                r24Var.y0.decrementAndGet();
                ByteBuffer byteBuffer = ((EncodedImage) obj).buffer;
                if (i > r24Var.A0.get()) {
                    r24Var.a.decode(byteBuffer);
                }
                nxf nxfVar = r24Var.D0;
                nxfVar.y.decrementAndGet();
                byteBuffer.rewind();
                nxfVar.z.addAndGet(-byteBuffer.capacity());
                JniCommon.nativeFreeByteBuffer(byteBuffer);
                break;
            case 6:
                ((tab) ((ur3) obj2).c).d(i, (Serializable) obj);
                break;
            case 7:
                fo4 fo4Var = (fo4) obj2;
                fo4Var.getClass();
                ho4 ho4Var = (ho4) obj;
                ho4Var.getClass();
                ho4Var.u(fo4Var.a, fo4Var.b, i);
                break;
            case 8:
                eo4 eo4Var = (eo4) obj2;
                eo4Var.getClass();
                go4 go4Var = (go4) obj;
                go4Var.getClass();
                go4Var.w(eo4Var.a, eo4Var.b, i);
                break;
            case 9:
                os5 os5VarL0 = ((FoldersListScreen) ((ds5) obj2).Z.a).l0();
                os5VarL0.getClass();
                ep5 ep5Var = ((xye) ((List) obj).get(i)).a;
                os5VarL0.w0 = ep5Var != null ? ep5Var.a : null;
                break;
            case 10:
                ((py5) obj2).b((Size) obj, i + 1);
                break;
            case 11:
                Iterator it = ((CopyOnWriteArraySet) obj2).iterator();
                while (it.hasNext()) {
                    oh7 oh7Var = (oh7) it.next();
                    if (i != -1) {
                        oh7Var.b.a(i);
                    }
                    oh7Var.c = true;
                    ((kh7) obj).invoke(oh7Var.a);
                }
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                Iterator it2 = ((CopyOnWriteArraySet) obj2).iterator();
                while (it2.hasNext()) {
                    ph7 ph7Var = (ph7) it2.next();
                    if (!ph7Var.d) {
                        if (i != -1) {
                            ph7Var.b.a(i);
                        }
                        ph7Var.c = true;
                        ((lh7) obj).invoke(ph7Var.a);
                    }
                }
                break;
            case 13:
                ch7 ch7Var = (ch7) obj;
                o48 o48Var = (o48) obj2;
                o48Var.getClass();
                try {
                    p2dVar = (p2d) ch7Var.get();
                    oyb.h(p2dVar, "SessionResult must not be null");
                } catch (InterruptedException | ExecutionException e) {
                    ez3.k0("Session operation failed", e);
                    p2dVar = new p2d(-1);
                } catch (CancellationException e2) {
                    ez3.k0("Session operation cancelled", e2);
                    p2dVar = new p2d(1);
                }
                nn6 nn6Var = o48Var.w;
                if (nn6Var != null) {
                    try {
                        nn6Var.a(o48Var.c, i, p2dVar.b());
                        break;
                    } catch (RemoteException unused) {
                        ez3.j0("Error in sending");
                        return;
                    }
                }
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                Pair pair = (Pair) obj;
                ((g44) ((pf8) ((otf) obj2).b).j).u(((Integer) pair.first).intValue(), (se8) pair.second, i);
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                byte[] bArr = (byte[]) obj;
                km4 km4Var = (km4) obj2;
                Iterator it3 = ((CopyOnWriteArrayList) km4Var.a).iterator();
                while (it3.hasNext()) {
                    try {
                        ((ihc) it3.next()).a(i, bArr);
                    } catch (Throwable th) {
                        ((xwb) km4Var.c).reportException("RtcNotificationReceiver", "rtc.notification.handle.datareceived", th);
                    }
                }
                break;
            default:
                try {
                    Toast.makeText((Context) obj2, (String) obj, i).show();
                    break;
                } catch (Exception e3) {
                    udd.q("a06", "onError failed: " + e3.getMessage());
                }
        }
    }

    public /* synthetic */ wg1(Object obj, int i, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
        this.o = obj2;
    }

    public /* synthetic */ wg1(Object obj, Object obj2, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.o = obj2;
        this.b = i;
    }
}
