package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Binder;
import androidx.camera.core.CameraControl$OperationCanceledException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import one.me.chats.search.ChatsListSearchScreen;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes.dex */
public final /* synthetic */ class vr2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ vr2(t4b t4bVar, btf btfVar) {
        this.a = 2;
        this.c = t4bVar;
        this.o = btfVar;
        this.b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [ap5, yq1] */
    @Override // java.lang.Runnable
    public final void run() {
        i4f i4fVar;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatsListSearchScreen.N0;
                boolean z = this.b;
                ChatsListSearchScreen chatsListSearchScreen = (ChatsListSearchScreen) this.c;
                if (z) {
                    chatsListSearchScreen.p0();
                }
                chatsListSearchScreen.H0.E((List) ((xf0) chatsListSearchScreen.w0.getValue()).w0.a.getValue());
                dp6 dp6Var = (dp6) this.o;
                List list = dp6Var.b;
                chatsListSearchScreen.A0.E(true ^ list.isEmpty() ? Collections.singletonList(p2c.a) : hw4.a);
                chatsListSearchScreen.B0.E(list);
                chatsListSearchScreen.C0.E(dp6Var.c);
                return;
            case 1:
                final bp5 bp5Var = (bp5) this.c;
                boolean z2 = this.b;
                final sn1 sn1Var = (sn1) this.o;
                ((HashSet) bp5Var.a.b.b).remove(bp5Var.w);
                bp5Var.v = z2;
                if (!bp5Var.d) {
                    if (sn1Var != null) {
                        sn1Var.d(new CameraControl$OperationCanceledException("Camera is not active."));
                        return;
                    }
                    return;
                } else {
                    final long jA = bp5Var.a.A();
                    ?? r3 = new yq1() { // from class: ap5
                        @Override // defpackage.yq1
                        public final boolean a(TotalCaptureResult totalCaptureResult) {
                            bp5 bp5Var2 = bp5Var;
                            bp5Var2.getClass();
                            if ((((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5) != bp5Var2.v || !zq1.x(totalCaptureResult, jA)) {
                                return false;
                            }
                            sn1 sn1Var2 = sn1Var;
                            if (sn1Var2 != null) {
                                sn1Var2.b(null);
                            }
                            return true;
                        }
                    };
                    bp5Var.w = r3;
                    bp5Var.a.p(r3);
                    return;
                }
            case 2:
                ((t4b) this.c).b((btf) this.o, this.b);
                return;
            case 3:
                Context context = (Context) this.c;
                vde vdeVar = (vde) this.o;
                try {
                    if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                        SharedPreferences.Editor editorEdit = udd.B(context).edit();
                        editorEdit.putBoolean("proxy_notification_initialized", true);
                        editorEdit.apply();
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                        if (this.b) {
                            notificationManager.setNotificationDelegate("com.google.android.gms");
                        } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                            notificationManager.setNotificationDelegate(null);
                        }
                    } else {
                        context.getPackageName();
                    }
                    return;
                } finally {
                    vdeVar.d(null);
                }
            case 4:
                Collection collection = (Collection) this.o;
                boolean z3 = this.b;
                nae naeVar = (nae) this.c;
                naeVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    naeVar.g(collection, z3);
                } catch (Exception e) {
                    udd.s("nae", "sync exception", e);
                    ((r4a) naeVar.j).c(new HandledException(e), true);
                }
                udd.p("nae", "syncWorker: sync %d ids done for %d", Integer.valueOf(collection.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            case 5:
                ((ene) this.c).a((sn1) this.o, this.b);
                return;
            case 6:
                ew0 ew0Var = (ew0) this.c;
                boolean z4 = this.b;
                i4f i4fVar2 = (i4f) this.o;
                ew0Var.getClass();
                try {
                    synchronized (ew0Var.Z) {
                        try {
                            if (!ew0Var.Y || z4) {
                                while (true) {
                                    synchronized (ew0Var.Z) {
                                        i4fVar = (i4f) ((ArrayDeque) ew0Var.w0).poll();
                                    }
                                    if (i4fVar == null) {
                                        i4fVar2.run();
                                    } else {
                                        i4fVar.run();
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Exception e2) {
                    ew0Var.e(e2);
                    return;
                }
            default:
                dhc dhcVar = ((hxf) this.c).a;
                az3 az3Var = (az3) dhcVar.b.get();
                if (dhcVar.j.get() || az3Var != ((az3) this.o)) {
                    return;
                }
                if (this.b) {
                    dhcVar.b();
                    return;
                } else {
                    dhcVar.a();
                    return;
                }
        }
    }

    public /* synthetic */ vr2(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.b = z;
    }

    public /* synthetic */ vr2(Object obj, boolean z, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
        this.o = obj2;
    }

    public /* synthetic */ vr2(boolean z, ChatsListSearchScreen chatsListSearchScreen, dp6 dp6Var) {
        this.a = 0;
        this.b = z;
        this.c = chatsListSearchScreen;
        this.o = dp6Var;
    }
}
